package com.example.crud_sqlite;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CreateData extends AppCompatActivity {

    private EditText namanya, merknya, asalnya;
    DBDataSource dataSource;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_data);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        namanya = (EditText) findViewById(R.id.nama_barang);
        merknya = (EditText) findViewById(R.id.merk_barang);
        asalnya = (EditText) findViewById(R.id.asal_barang);

        dataSource = new DBDataSource(this);
        dataSource.open();
    }

    public void aksiKlik(View v){
        String nama = null;
        String merk = null;
        String asal = null;

        Barang barang = null;
        if(namanya.getText()!=null && merknya.getText()!=null
                && asalnya.getText()!=null){
            nama = namanya.getText().toString();
            merk = merknya.getText().toString();
            asal = asalnya.getText().toString();
            barang = dataSource.createBarang(nama, merk, asal);
            Toast.makeText(this,"Data "+barang.getNama_barang()+" tersimpan di DB",
                    Toast.LENGTH_LONG).show();
        }
        else{
            Toast.makeText(this,"Isian tidak boleh ada yang kosong",
                    Toast.LENGTH_LONG).show();
        }

        public void aksiBack(View v){
            String nama = null;

    }
        )
    }
}