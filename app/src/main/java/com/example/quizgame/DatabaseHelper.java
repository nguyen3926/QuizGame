package com.example.quizgame;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Tên database và bảng
    static final String DB_NAME    = "QuizGame.db";
    static final String TABLE_NAME = "scores";
    static final int    DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tạo bảng lưu điểm
        db.execSQL("CREATE TABLE " + TABLE_NAME + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "player_name TEXT," +
                "score INTEGER," +
                "date TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Lưu điểm mới vào database
    public void saveScore(String playerName, int score) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("player_name", playerName);
        values.put("score", score);
        values.put("date", java.text.DateFormat
                .getDateTimeInstance().format(new java.util.Date()));
        db.insert(TABLE_NAME, null, values);
        db.close();
    }

    // Lấy top 5 điểm cao nhất
    public ArrayList<String> getTopScores() {
        ArrayList<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT player_name, score, date FROM " + TABLE_NAME +
                        " ORDER BY score DESC LIMIT 5", null);

        int rank = 1;
        while (cursor.moveToNext()) {
            String name  = cursor.getString(0);
            int    score = cursor.getInt(1);
            String date  = cursor.getString(2);
            list.add(rank + ".  " + name + "  —  " + score + " điểm\n    " + date);
            rank++;
        }
        cursor.close();
        db.close();
        return list;
    }
}