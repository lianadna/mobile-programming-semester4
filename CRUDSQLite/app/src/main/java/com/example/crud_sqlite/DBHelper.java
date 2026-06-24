package com.example.crud_sqlite;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {
    public static final String TABLE_NAME = "tbl_barang";
    public static final String COLUMN_ID  = "id";
    public static final String COLUMN_NAME  = "nama_barang";
    public static final String COLUMN_MERK  = "merk_barang";
    public static final String COLUMN_ASAL = "asal_negara";
    public static final String db_name = "barang.db";
    public static final int db_version = 1;

    private static final String db_create = "create table "+
            TABLE_NAME + "("+
            COLUMN_ID + " integer primary key autoincrement, "+
            COLUMN_NAME + " varchar(50) not null, "+
            COLUMN_MERK + " varchar(50) not null, "+
            COLUMN_ASAL + " varchar(50) not null);";

    public DBHelper(Context context){
        super(context, db_name, factory: db_version);
    }

    @Override
    public void onCreate(SQLiteDatabase db){
        db.execSQL(db_create);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion){
        db.execSQL("DROP TABLE IF EXISTS"+TABLE_NAME);
        onCreate(db);
    }
}
