package com.example.myintenstgl20okt;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class InputActivity extends AppCompatActivity {

    private EditText etNama, etAlamat, etTanggalLahir, etAgama;
    private Button btnDaftar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input);

        // Inisialisasi komponen
        etNama = findViewById(R.id.etNama);
        etAlamat = findViewById(R.id.etAlamat);
        etTanggalLahir = findViewById(R.id.etTanggalLahir);
        etAgama = findViewById(R.id.etAgama);
        btnDaftar = findViewById(R.id.btnDaftar);

        // Tombol daftar mengirim data ke HasilActivity
        btnDaftar.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String alamat = etAlamat.getText().toString().trim();
            String tanggalLahir = etTanggalLahir.getText().toString().trim();
            String agama = etAgama.getText().toString().trim();

            // Kirim data ke HasilActivity
            Intent intent = new Intent(InputActivity.this, HasilActivity.class);
            intent.putExtra("nama", nama);
            intent.putExtra("alamat", alamat);
            intent.putExtra("tanggalLahir", tanggalLahir);
            intent.putExtra("agama", agama);
            startActivity(intent);
        });
    }
}
