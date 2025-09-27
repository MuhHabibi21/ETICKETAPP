package com.example.eticketapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "eticket.db";
    public static final int DB_VERSION = 1;

    // Tabel user
    public static final String TABLE_USER = "users";
    public static final String COL_ID_USER = "id";
    public static final String COL_USERNAME = "username";
    public static final String COL_PASSWORD = "password";

    // Tabel pesawat
    public static final String TABLE_PESAWAT = "pesawat";
    public static final String COL_ID_PESAWAT = "id";
    public static final String COL_MASKAPAI = "maskapai";
    public static final String COL_ASAL = "asal";
    public static final String COL_TUJUAN = "tujuan";
    public static final String COL_TGL = "tanggal";
    public static final String COL_JAM = "jam";
    public static final String COL_HARGA = "harga";

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUser = "CREATE TABLE " + TABLE_USER + "("
                + COL_ID_USER + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COL_USERNAME + " TEXT UNIQUE,"
                + COL_PASSWORD + " TEXT)";
        db.execSQL(createUser);

        String createPesawat = "CREATE TABLE " + TABLE_PESAWAT + "("
                + COL_ID_PESAWAT + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COL_MASKAPAI + " TEXT,"
                + COL_ASAL + " TEXT,"
                + COL_TUJUAN + " TEXT,"
                + COL_TGL + " TEXT,"
                + COL_JAM + " TEXT,"
                + COL_HARGA + " INTEGER)";
        db.execSQL(createPesawat);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PESAWAT);
        onCreate(db);
    }

    // === User
    public boolean registerUser(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_USERNAME, username);
        cv.put(COL_PASSWORD, password);
        long result = db.insert(TABLE_USER, null, cv);
        return result != -1;
    }

    public boolean loginUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USER +
                        " WHERE " + COL_USERNAME + "=? AND " + COL_PASSWORD + "=?",
                new String[]{username, password});
        boolean login = cursor.getCount() > 0;
        cursor.close();
        return login;
    }

    // === Pesawat
    public boolean insertPesawat(String maskapai, String asal, String tujuan, String tanggal, String jam, int harga) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_MASKAPAI, maskapai);
        cv.put(COL_ASAL, asal);
        cv.put(COL_TUJUAN, tujuan);
        cv.put(COL_TGL, tanggal);
        cv.put(COL_JAM, jam);
        cv.put(COL_HARGA, harga);
        long result = db.insert(TABLE_PESAWAT, null, cv);
        return result != -1;
    }

    public Cursor getAllPesawat() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_PESAWAT, null);
    }

    public boolean updatePesawat(int id, String maskapai, String asal, String tujuan, String tanggal, String jam, int harga) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_MASKAPAI, maskapai);
        cv.put(COL_ASAL, asal);
        cv.put(COL_TUJUAN, tujuan);
        cv.put(COL_TGL, tanggal);
        cv.put(COL_JAM, jam);
        cv.put(COL_HARGA, harga);
        int result = db.update(TABLE_PESAWAT, cv, COL_ID_PESAWAT + "=?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    public boolean deletePesawat(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_PESAWAT, COL_ID_PESAWAT + "=?", new String[]{String.valueOf(id)});
        return result > 0;
    }
}
