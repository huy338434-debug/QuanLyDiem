package com.example.studentmanagement;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.*;
import android.view.View;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

public class View_scores extends AppCompatActivity {

    private EditText editMaSV;
    private Button buttonXemDiem, buttonQuayLai;
    private TextView textHoTen, textMonHoc, textDiemQT, textDiemGK, textDiemCK, textDiemTK, textTrangThai;
    private Spinner spinnerHocKy_Xem, spinnerMonHoc_Xem;
    private SQLiteDatabase database;
    private Database dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.view_scores);

        dbHelper = new Database(this);
        database = dbHelper.open();

        editMaSV = findViewById(R.id.editMaSV_Xem);
        buttonXemDiem = findViewById(R.id.buttonXemDiem);
        buttonQuayLai = findViewById(R.id.buttonQuayLai);
        textHoTen = findViewById(R.id.textHoTen_Xem);
        textMonHoc = findViewById(R.id.textMonHoc_Xem);
        textDiemQT = findViewById(R.id.textDiemQT_Xem);
        textDiemGK = findViewById(R.id.textDiemGK_Xem);
        textDiemCK = findViewById(R.id.textDiemCK_Xem);
        textDiemTK = findViewById(R.id.textDiemTK_Xem);
        textTrangThai = findViewById(R.id.textTrangThai_Xem);
        spinnerMonHoc_Xem = findViewById(R.id.spinnerMonHoc_Xem);
        spinnerHocKy_Xem = findViewById(R.id.spinnerHocKy_Xem);

        // Dữ liệu cho Spinner
        String[] hocKyList = {"Học kỳ 1", "Học kỳ 2", "Học kỳ 3"};
        String[] monHocList = {"Toán", "Lý", "Hóa", "Anh", "Tin học"};
        spinnerHocKy_Xem.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, hocKyList));
        spinnerMonHoc_Xem.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, monHocList));

        buttonXemDiem.setOnClickListener(v -> {
            String maSV = editMaSV.getText().toString().trim();

            if (maSV.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập mã sinh viên", Toast.LENGTH_SHORT).show();
                return;
            }

            Cursor cursor = database.rawQuery("SELECT * FROM " + Database.TB_Diem + " WHERE MaSV = ?", new String[]{maSV});
            if (cursor.moveToFirst()) {
                textDiemQT.setText("Điểm QT: " + cursor.getDouble(cursor.getColumnIndexOrThrow("DiemQT")));
                textDiemGK.setText("Điểm GK: " + cursor.getDouble(cursor.getColumnIndexOrThrow("DiemGK")));
                textDiemCK.setText("Điểm CK: " + cursor.getDouble(cursor.getColumnIndexOrThrow("DiemCK")));
                textDiemTK.setText("Tổng kết: " + cursor.getDouble(cursor.getColumnIndexOrThrow("DiemTK")));
                textTrangThai.setText("Trạng thái: " + cursor.getString(cursor.getColumnIndexOrThrow("TrangThai")));
            } else {
                Toast.makeText(this, "Không tìm thấy mã sinh viên!", Toast.LENGTH_SHORT).show();
            }

            cursor.close();
        });

        buttonQuayLai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Quay lại màn hình chọn vai trò hoặc main
                Intent intent = new Intent(View_scores.this, MainActivity.class);
                startActivity(intent);
                finish(); // Kết thúc activity hiện tại
            }
        });
}
}
