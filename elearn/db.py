import os
import sqlite3
from typing import Any, Dict, List, Optional, Tuple

DATABASE_PATH = os.path.join(os.path.dirname(__file__), 'elearn.db')
SCHEMA_PATH = os.path.join(os.path.dirname(__file__), 'schema.sql')


def get_connection() -> sqlite3.Connection:
    connection = sqlite3.connect(DATABASE_PATH)
    connection.row_factory = sqlite3.Row
    return connection


def initialize_database() -> None:
    if not os.path.exists(DATABASE_PATH):
        connection = get_connection()
        try:
            with open(SCHEMA_PATH, 'r', encoding='utf-8') as schema_file:
                connection.executescript(schema_file.read())
            connection.commit()
        finally:
            connection.close()


# User functions

def create_user(email: str, name: str, password_hash: str, role: str = 'student') -> int:
    connection = get_connection()
    try:
        cursor = connection.execute(
            'INSERT INTO users (email, name, password_hash, role) VALUES (?, ?, ?, ?)',
            (email, name, password_hash, role),
        )
        connection.commit()
        return cursor.lastrowid
    finally:
        connection.close()


def get_user_by_email(email: str) -> Optional[sqlite3.Row]:
    connection = get_connection()
    try:
        cursor = connection.execute('SELECT * FROM users WHERE email = ?', (email,))
        return cursor.fetchone()
    finally:
        connection.close()


def get_user_by_id(user_id: int) -> Optional[sqlite3.Row]:
    connection = get_connection()
    try:
        cursor = connection.execute('SELECT * FROM users WHERE id = ?', (user_id,))
        return cursor.fetchone()
    finally:
        connection.close()


# Courses

def create_course(title: str, description: str) -> int:
    connection = get_connection()
    try:
        cursor = connection.execute(
            'INSERT INTO courses (title, description) VALUES (?, ?)', (title, description)
        )
        connection.commit()
        return cursor.lastrowid
    finally:
        connection.close()


def list_courses() -> List[sqlite3.Row]:
    connection = get_connection()
    try:
        cursor = connection.execute('SELECT * FROM courses ORDER BY created_at DESC')
        return cursor.fetchall()
    finally:
        connection.close()


def get_course(course_id: int) -> Optional[sqlite3.Row]:
    connection = get_connection()
    try:
        cursor = connection.execute('SELECT * FROM courses WHERE id = ?', (course_id,))
        return cursor.fetchone()
    finally:
        connection.close()


# Lessons

def create_lesson(
    course_id: int,
    title: str,
    content: str,
    video_url: Optional[str],
    order_index: int = 0,
) -> int:
    connection = get_connection()
    try:
        cursor = connection.execute(
            'INSERT INTO lessons (course_id, title, content, video_url, order_index) VALUES (?, ?, ?, ?, ?)',
            (course_id, title, content, video_url, order_index),
        )
        connection.commit()
        return cursor.lastrowid
    finally:
        connection.close()


def list_lessons_for_course(course_id: int) -> List[sqlite3.Row]:
    connection = get_connection()
    try:
        cursor = connection.execute(
            'SELECT * FROM lessons WHERE course_id = ? ORDER BY order_index ASC, id ASC', (course_id,)
        )
        return cursor.fetchall()
    finally:
        connection.close()


def get_lesson(lesson_id: int) -> Optional[sqlite3.Row]:
    connection = get_connection()
    try:
        cursor = connection.execute('SELECT * FROM lessons WHERE id = ?', (lesson_id,))
        return cursor.fetchone()
    finally:
        connection.close()


# Enrollments

def enroll_user_in_course(user_id: int, course_id: int) -> None:
    connection = get_connection()
    try:
        connection.execute(
            'INSERT OR IGNORE INTO enrollments (user_id, course_id) VALUES (?, ?)', (user_id, course_id)
        )
        connection.commit()
    finally:
        connection.close()


def list_user_enrollments(user_id: int) -> List[sqlite3.Row]:
    connection = get_connection()
    try:
        cursor = connection.execute(
            'SELECT c.* FROM courses c JOIN enrollments e ON c.id = e.course_id WHERE e.user_id = ? ORDER BY c.created_at DESC',
            (user_id,),
        )
        return cursor.fetchall()
    finally:
        connection.close()


# Progress

def mark_lesson_completed(user_id: int, lesson_id: int) -> None:
    connection = get_connection()
    try:
        connection.execute(
            'INSERT OR IGNORE INTO progress (user_id, lesson_id) VALUES (?, ?)', (user_id, lesson_id)
        )
        connection.commit()
    finally:
        connection.close()


def get_course_progress(user_id: int, course_id: int) -> Tuple[int, int]:
    """
    Returns (completed_count, total_lessons) for the given course.
    """
    connection = get_connection()
    try:
        total_cursor = connection.execute(
            'SELECT COUNT(*) as total FROM lessons WHERE course_id = ?', (course_id,)
        )
        total_lessons = total_cursor.fetchone()['total']

        completed_cursor = connection.execute(
            'SELECT COUNT(*) as completed FROM progress p JOIN lessons l ON p.lesson_id = l.id WHERE p.user_id = ? AND l.course_id = ?',
            (user_id, course_id),
        )
        completed = completed_cursor.fetchone()['completed']
        return completed, total_lessons
    finally:
        connection.close()


# Quizzes

def create_quiz(lesson_id: int, title: str) -> int:
    connection = get_connection()
    try:
        cursor = connection.execute(
            'INSERT INTO quizzes (lesson_id, title) VALUES (?, ?)', (lesson_id, title)
        )
        connection.commit()
        return cursor.lastrowid
    finally:
        connection.close()


def add_question(
    quiz_id: int,
    question_text: str,
    choice_a: str,
    choice_b: str,
    choice_c: str,
    choice_d: str,
    correct_choice: str,
) -> int:
    connection = get_connection()
    try:
        cursor = connection.execute(
            'INSERT INTO questions (quiz_id, question_text, choice_a, choice_b, choice_c, choice_d, correct_choice) VALUES (?, ?, ?, ?, ?, ?, ?)',
            (quiz_id, question_text, choice_a, choice_b, choice_c, choice_d, correct_choice),
        )
        connection.commit()
        return cursor.lastrowid
    finally:
        connection.close()


def get_quiz_by_lesson(lesson_id: int) -> Optional[sqlite3.Row]:
    connection = get_connection()
    try:
        cursor = connection.execute('SELECT * FROM quizzes WHERE lesson_id = ?', (lesson_id,))
        return cursor.fetchone()
    finally:
        connection.close()


def get_quiz(quiz_id: int) -> Optional[sqlite3.Row]:
    connection = get_connection()
    try:
        cursor = connection.execute('SELECT * FROM quizzes WHERE id = ?', (quiz_id,))
        return cursor.fetchone()
    finally:
        connection.close()


def get_questions_for_quiz(quiz_id: int) -> List[sqlite3.Row]:
    connection = get_connection()
    try:
        cursor = connection.execute('SELECT * FROM questions WHERE quiz_id = ? ORDER BY id ASC', (quiz_id,))
        return cursor.fetchall()
    finally:
        connection.close()


def record_quiz_attempt(user_id: int, quiz_id: int, score: int, total: int) -> int:
    connection = get_connection()
    try:
        cursor = connection.execute(
            'INSERT INTO quiz_attempts (user_id, quiz_id, score, total) VALUES (?, ?, ?, ?)',
            (user_id, quiz_id, score, total),
        )
        connection.commit()
        return cursor.lastrowid
    finally:
        connection.close()


def get_latest_quiz_attempt(user_id: int, quiz_id: int) -> Optional[sqlite3.Row]:
    connection = get_connection()
    try:
        cursor = connection.execute(
            'SELECT * FROM quiz_attempts WHERE user_id = ? AND quiz_id = ? ORDER BY taken_at DESC, id DESC LIMIT 1',
            (user_id, quiz_id),
        )
        return cursor.fetchone()
    finally:
        connection.close()