package com.example.myintenstgl20okt;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Deklarasi variabel tombol
    private Button mBtn_login, mBtn_Register;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Inisialisasi tombol
        mBtn_login = findViewById(R.id.btn_login);
        mBtn_Register = findViewById(R.id.btn_register); // ✅ tambahkan ini

        // Atur padding agar tidak ketimpa status bar
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Fungsi tombol Login
        mBtn_login.setOnClickListener(v -> {
            Intent iLogin = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(iLogin);
        });

        // ✅ Fungsi tombol Register
        mBtn_Register.setOnClickListener(v -> {
            Intent iRegister = new Intent(MainActivity.this, Register.class);
            startActivity(iRegister);
        });
    }
}
