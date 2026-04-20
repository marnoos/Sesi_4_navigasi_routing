package com.example.sesi4navigasirouting;

import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.TextView;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.sesi4navigasirouting.databinding.ActivityDetailBinding;

public class Detail extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private ActivityDetailBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        //inisiasi textview
        TextView tvCourseTitle = findViewById(R.id.tvCourseTitle);
        TextView tvLecturerName = findViewById(R.id.tvLecturerName);
        TextView tvDescription = findViewById(R.id.tvDescription);

        //tangkap data dari list kelas
        String namaMatkul = getIntent().getStringExtra("COURSE_NAME");
        String dosen = getIntent().getStringExtra("LECTURER");
        String deskripsi = getIntent().getStringExtra("DESC");

        //tampilkan data
        tvCourseTitle.setText(namaMatkul);
        tvLecturerName.setText("dosennya"+dosen);
        tvDescription.setText(deskripsi);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }




}