package com.example.sesi4navigasirouting;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ListKelas extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_kelas);

        // Inisialisasi tombol/view
        Button btnMobileProg = findViewById(R.id.btnMobileProg);
        Button btnDataMining = findViewById(R.id.btnDataMining);

        // Navigasi ke Detail ketika tombol diklik
        btnMobileProg.setOnClickListener(v -> {
        pindahKeDetail("Mobile Programming", "dosen pak Budi", "materinya ada banyak");
        });

        // Navigasi ke Detail ketika tombol diklik
        btnDataMining.setOnClickListener(v -> {
        pindahKeDetail("Data Mining", "dosen pak Agung", "materinya ada banyak");
        });

    }

    // Helper Method agar kode lebih rapi dan reusable
    private void pindahKeDetail(String namaMatkul, String dosen, String deskripsi) {
        Intent intent = new Intent(ListKelas.this, Detail.class);
        intent.putExtra("COURSE_NAME", namaMatkul);
        intent.putExtra("LECTURER", dosen);
        intent.putExtra("DESC", deskripsi);
        startActivity(intent);
    }
}