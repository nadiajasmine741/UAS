package com.example.myintenstgl20okt;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;

public class HasilActivity extends AppCompatActivity {

    private TextView tvHasil;
    private Button btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil);

        // Inisialisasi komponen
        tvHasil = findViewById(R.id.tvHasil);
        btnKembali = findViewById(R.id.btnKembali);

        // Ambil data dari Intent (pastikan key-nya sama dengan yang dikirim dari Register/InputActivity)
        String nama = getIntent().getStringExtra("nama");
        String alamat = getIntent().getStringExtra("alamat");
        String tanggal = getIntent().getStringExtra("tanggalLahir");
        String agama = getIntent().getStringExtra("agama");


        if (nama == null) nama = "(tidak diisi)";
        if (alamat == null) alamat = "(tidak diisi)";
        if (tanggal == null) tanggal = "(tidak diisi)";
        if (agama == null) agama = "(tidak diisi)";

        // Format hasil
        String hasil = "=== Data Pendaftaran ===\n\n"
                + "Nama: " + nama + "\n"
                + "Alamat: " + alamat + "\n"
                + "Tanggal Lahir: " + tanggal + "\n"
                + "Agama: " + agama;


        // Tampilkan hasil
        tvHasil.setText(hasil);

        // Tombol kembali ke halaman sebelumnya
        btnKembali.setOnClickListener(v -> finish());
    }
}
