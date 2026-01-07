package com.example.myintenstgl20okt;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HasilActivity extends AppCompatActivity {

    private TextView tvHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil);

        tvHasil = findViewById(R.id.tvHasil);

        // Ambil data dari Intent
        String nama = getIntent().getStringExtra("NAMA");
        String alamat = getIntent().getStringExtra("ALAMAT");
        String tanggal = getIntent().getStringExtra("TANGGAL");
        String agama = getIntent().getStringExtra("AGAMA");
        String status = getIntent().getStringExtra("STATUS");

        // Tampilkan hasil
        String hasil = "Nama: " + nama +
                "\nAlamat: " + alamat +
                "\nTanggal Lahir: " + tanggal +
                "\nAgama: " + agama +
                "\nStatus: " + status;

        tvHasil.setText(hasil);
    }
}
