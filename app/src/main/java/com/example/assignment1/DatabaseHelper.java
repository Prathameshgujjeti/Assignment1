package com.example.assignment1;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "UserData.db";
    private static final String TABLE_NAME = "users";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_NAME + " (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, dob TEXT, email TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVer, int newVer) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public void insertUser(String name, String dob, String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("dob", dob);
        values.put("email", email);
        db.insert(TABLE_NAME, null, values);
    }
}

// public void insertUser(String name, String dob, String email) {
//SQLiteDatabase db  = this.getWriteableDatabase();
//ContentValues values = new ContentValues;
//values.put("name",name);
//values.put("dob", dob);
//values.put("email", email);
//db.insert(TABLE_NAME, null, values);
//}

// db.executeSQL("DROP TABLE IF EXISTS" + TABLE_NAME);
//onCreate(db);)