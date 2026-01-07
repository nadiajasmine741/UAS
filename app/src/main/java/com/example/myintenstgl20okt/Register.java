package com.example.myintenstgl20okt;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Register extends AppCompatActivity {

    private EditText etUsername, etPassword, etKonfirmasiPassword;
    private Button btnDaftar, btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Inisialisasi komponen
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        etKonfirmasiPassword = findViewById(R.id.etKonfirmasiPassword);
        btnDaftar = findViewById(R.id.btnDaftar);
        btnKembali = findViewById(R.id.btnKembali);

        // Tombol Daftar
        btnDaftar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString().trim();
                String password = etPassword.getText().toString().trim();
                String konfirmasi = etKonfirmasiPassword.getText().toString().trim();

                // Validasi input
                if (username.isEmpty() || password.isEmpty() || konfirmasi.isEmpty()) {
                    Toast.makeText(Register.this, "Semua kolom harus diisi!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!password.equals(konfirmasi)) {
                    Toast.makeText(Register.this, "Konfirmasi password tidak cocok!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Jika validasi berhasil → pindah ke halaman About
                Intent intent = new Intent(Register.this, ActivityAbout.class);
                intent.putExtra("username", username);
                startActivity(intent);
                finish();
            }
        });

        // Tombol Kembali
        btnKembali.setOnClickListener(v -> finish());
    }
}
