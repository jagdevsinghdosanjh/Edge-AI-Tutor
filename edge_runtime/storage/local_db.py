import sqlite3

class LocalDB:
    def __init__(self, db_path=”tutor.db”):
        self.conn = sqlite3.connect(db_path)
        self.conn.execute(“””
            CREATE TABLE IF NOT EXISTS logs (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                question TEXT,
                answer TEXT
            )
        “””)

    def log(self, question, answer):
        self.conn.execute(“INSERT INTO logs (question, answer) VALUES (?, ?)”, (question, answer))
        self.conn.commit()