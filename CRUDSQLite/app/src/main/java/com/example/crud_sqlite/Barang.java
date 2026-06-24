package com.example.crud_sqlite;

import androidx.annotation.NonNull;

public class Barang {
    private long id;
    private String nama_barang;
    private String merk_barang;
    private String asal_negara;

    public Barang(){

    }

    public void setId(long id){
        this.id = id;
    }

    public long getId(){
        return id;
    }

    public void setNama_barang(String nama_barang){
        this.nama_barang = nama_barang;
    }

    public String getNama_barang(){
        return nama_barang;
    }

    public void setMerk_barang(String merk_barang){
        this.merk_barang = merk_barang;
    }

    public String getMerk_barang(){
        return merk_barang;
    }

    public void setAsal_negara(String asal_negara){
        this.asal_negara = asal_negara;
    }

    public String getAsal_negara(){
        return asal_negara;
    }

    @NonNull
    @Override
    public  String toString(){
        return "Barang :"+nama_barang+", "+merk_barang+", "+asal_negara;
    }
}
