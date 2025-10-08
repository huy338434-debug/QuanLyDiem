package com.example.studentmanagement;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private SQLiteDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Màn hình chọn vai trò
        setContentView(R.layout.role);

        Button btnAdmin = findViewById(R.id.btnAdmin);
        Button btnGiangVien = findViewById(R.id.btnGiangVien);
        Button btnSinhVien = findViewById(R.id.btnSinhVien);

        // Admin → layout nhập và chỉnh sửa điểm
        btnAdmin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Enter_scores.class);
            startActivity(intent);
        });

        // Giảng viên → layout xem điểm
        btnGiangVien.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, View_scores.class);
            intent.putExtra("role", "GiangVien");
            startActivity(intent);
        });

        // Sinh viên → layout xem điểm
        btnSinhVien.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, View_scores.class);
            intent.putExtra("role", "SinhVien");
            startActivity(intent);
        });
    }
}




