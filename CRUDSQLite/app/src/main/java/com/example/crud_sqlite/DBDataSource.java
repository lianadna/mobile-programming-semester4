package com.example.crud_sqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

public class DBDataSource {
    private SQLiteDatabase database;
    private DBHelper dbHelper;

    private String[] allColumns ={DBHelper.COLUMN_ID, DBHelper.COLUMN_NAME,
            DBHelper.COLUMN_MERK, DBHelper.COLUMN_ASAL};

    public DBDataSource(Context context){
        dbHelper = new DBHelper(context);
    }

    public void open() throws SQLException {
        database = dbHelper.getWritableDatabase();
    }

    public void close(){
        dbHelper.close();
    }

    public Barang createBarang(String nama, String merk, String asal){
        ContentValues values = new ContentValues();
        values.put(DBHelper.COLUMN_NAME, nama);
        values.put(DBHelper.COLUMN_MERK, merk);
        values.put(DBHelper.COLUMN_ASAL, asal);
        long insertId = database.insert(DBHelper.TABLE_NAME, null,values);

        Cursor cursor = database.query(DBHelper.TABLE_NAME, allColumns,
                DBHelper.COLUMN_ID + " = "+ insertId,
                null,null,null,null);

        cursor.moveToFirst();
        Barang newBarang = cursorToBarang(cursor);
        cursor.close();
        return newBarang;
    }

    private Barang cursorToBarang(Cursor cursor){
        Barang barang = new Barang();
        barang.setId(cursor.getLong(0));
        barang.setNama_barang(cursor.getString(1));
        barang.setMerk_barang(cursor.getString(2));
        barang.setAsal_negara(cursor.getString(3));
        return barang;
    }

    public ArrayList<Barang> getAllBarang(){
        ArrayList<Barang> daftarBarang = new ArrayList<Barang>();
        Cursor cursor = database.query(DBHelper.TABLE_NAME, allColumns,
                null, null, null, null, null);
        cursor.moveToFirst();
        while(! cursor.isAfterLast()){
            Barang brng = cursorToBarang(cursor);
            daftarBarang.add(brng);
            cursor.moveToNext();
        }
        cursor.close();
        return daftarBarang;
    }

    public Barang getBarang(long id){
        Barang barang = new Barang();
        Cursor cursor = database.query(DBHelper.TABLE_NAME, allColumns, " _id = "+id,
                null,null,null,null);
        cursor.moveToFirst();
        barang = cursorToBarang(cursor);
        cursor.close();
        return barang;
    }

    public void deleteBarang(long id){
        String s = " _id = "+id;
        database.delete(DBHelper.TABLE_NAME,s,null);
    }

    public void updateBarang(Barang b){
        String s = " _id = "+ b.getId();
        ContentValues v = new ContentValues();
        v.put(DBHelper.COLUMN_NAME, b.getNama_barang());
        v.put(DBHelper.COLUMN_MERK, b.getMerk_barang());
        v.put(DBHelper.COLUMN_ASAL, b.getAsal_negara());
        database.update(DBHelper.TABLE_NAME, v,s,null);
    }
}
