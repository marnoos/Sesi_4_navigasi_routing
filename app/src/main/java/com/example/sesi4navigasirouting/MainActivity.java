package com.example.sesi4navigasirouting;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Inisialisasi tombol/view
        btnStart = findViewById(R.id.btnStart);

        // Navigasi ke ListKelas ketika tombol diklik
        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(this, ListKelas.class);
            startActivity(intent);
        });


    }
}