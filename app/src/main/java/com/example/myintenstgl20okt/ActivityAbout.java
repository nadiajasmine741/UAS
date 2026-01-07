package com.example.myintenstgl20okt;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ActivityAbout extends AppCompatActivity {

    private Button btnLanjut;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // Hubungkan tombol dari layout
        btnLanjut = findViewById(R.id.btnLanjut);

        // Saat tombol diklik, buka halaman InputActivity
        btnLanjut.setOnClickListener(v -> {
            Intent intent = new Intent(ActivityAbout.this, InputActivity.class);
            startActivity(intent);
        });
    }
}
