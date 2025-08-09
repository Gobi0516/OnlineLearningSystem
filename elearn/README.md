# E‑Learn (Flask + SQLite)

A minimal e‑learning app:
- User auth (email/password)
- Courses with lessons (optionally with embedded video URLs)
- Enrollments and progress tracking
- Quizzes with multiple‑choice questions and scoring
- Simple Admin to create courses, lessons, and quizzes

## Quickstart

1. Create and activate a virtualenv (recommended):

```bash
python3 -m venv .venv
source .venv/bin/activate
```

2. Install dependencies:

```bash
pip install -r requirements.txt
```

3. Run the app:

```bash
python app.py
```

The app will be available at http://localhost:5000

## Notes
- Database file: `elearn.db` (auto-created on first request)
- Default roles: users register as `student`. To make an admin, update the `users.role` column to `admin` using any SQLite tool.
- Video: for YouTube embeds, paste an embed URL like `https://www.youtube.com/embed/VIDEO_ID`.