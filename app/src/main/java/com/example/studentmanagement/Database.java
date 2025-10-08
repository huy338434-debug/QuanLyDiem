package com.example.studentmanagement;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class Database extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 13;
    private static final String DATABASE_NAME = "QuanLySV.db";
    public static String TB_Nganh ="Nganh";
    public static String TB_Lop ="Lop";
    public static String TB_Sinhvien ="SinhVien";
    public static String TB_Monhoc ="MonHoc";
    public static String TB_GiangVien ="GiangVien";
    public static String TB_Lopmonhoc ="LopMonHoc";
    public static String TB_Diem ="Diem";
    public static String TB_Nguoidung ="NguoiDung";


    public static String TB_Nganh_Manganh ="MaNganh";
    public static String TB_Nganh_Tennganh ="TenNganh";

    public static String TB_Lop_Malop ="MaLop";
    public static String TB_Lop_Tenlop ="TenLop";
    public static String TB_Lop_Manganh ="MaNganh";
    public static String TB_Sinhvien_MaSv ="MaSV";
    public static String TB_Sinhvien_Hoten ="HoTen";

    public static String TB_Sinhvien_Ngaysinh ="NgaySinh";
    public static String TB_Sinhvien_Gioitinh ="GioiTinh";
    public static String TB_Sinhvien_Diachi ="DiaChi";
    public static String TB_Sinhvien_Malop ="MaLop";

    public static String TB_Monhoc_Mamh ="MaMH";
    public static String TB_Monhoc_TenMh ="TenMH";
    public static String TB_Monhoc_Sotinchi ="SoTinChi";

    public static String TB_Giangvien_MaGv ="MaGV";
    public static String TB_Giangvien_Hoten ="HoTen";
    public static String TB_Giangvien_Bomon ="BoMon";

    public static String TB_Lopmonhoc_MalopMh ="MaLopMH";
    public static String TB_Lopmonhoc_Malop ="MaLop";
    public static String TB_Lopmonhoc_MaMh ="MaMH";
    public static String TB_Lopmonhoc_MaGv ="MaGV";

    public static String TB_Diem_MaSv  ="MaSV";
    public static String TB_Diem_DiemQT ="DiemQT";
    public static String TB_Diem_DiemGK ="DiemGK";
    public static String TB_Diem_DiemCK ="DiemCK";
    public static String TB_Diem_Diemtongket ="DiemTongKet";

    public static String TB_NguoiDung_Userid ="UserID";
    public static String TB_Nguoidung_Username ="Username";
    public static String TB_Nguoidung_Password ="Password";
    public static String TB_Nguoidung_Role ="Role";
    public static String TB_Nguoidung_MsSV ="MaSV";
    public static String TB_Nguoidung_MaGV ="MaGV";







    public Database(@Nullable Context context) {
        super(context,"QLSV", null,13);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE Nganh (" +
                "MaNganh TEXT PRIMARY KEY," +
                "TenNganh TEXT NOT NULL)");

        // Bảng Lớp
        db.execSQL("CREATE TABLE Lop (" +
                "MaLop TEXT PRIMARY KEY," +
                "TenLop TEXT NOT NULL," +
                "MaNganh TEXT," +
                "FOREIGN KEY (MaNganh) REFERENCES Nganh(MaNganh))");

        // Bảng Sinh viên
        db.execSQL("CREATE TABLE SinhVien (" +
                "MaSV TEXT PRIMARY KEY," +
                "HoTen TEXT NOT NULL," +
                "NgaySinh TEXT," +
                "GioiTinh TEXT," +
                "DiaChi TEXT," +
                "MaLop TEXT," +
                "FOREIGN KEY (MaLop) REFERENCES Lop(MaLop))");

        // Bảng Môn học
        db.execSQL("CREATE TABLE MonHoc (" +
                "MaMH TEXT PRIMARY KEY," +
                "TenMH TEXT NOT NULL," +
                "SoTinChi INTEGER NOT NULL)");

        // Bảng Giảng viên
        db.execSQL("CREATE TABLE GiangVien (" +
                "MaGV TEXT PRIMARY KEY," +
                "HoTen TEXT NOT NULL," +
                "BoMon TEXT)");

        // Bảng Lớp môn học
        db.execSQL("CREATE TABLE LopMonHoc (" +
                "MaLopMH TEXT PRIMARY KEY," +
                "MaLop TEXT," +
                "MaMH TEXT," +
                "MaGV TEXT," +
                "FOREIGN KEY (MaLop) REFERENCES Lop(MaLop)," +
                "FOREIGN KEY (MaMH) REFERENCES MonHoc(MaMH)," +
                "FOREIGN KEY (MaGV) REFERENCES GiangVien(MaGV))");

        // Bảng Điểm
        db.execSQL("CREATE TABLE Diem (" +
                "MaSV TEXT," +
                "MalopMH TEXT,"+
                "DiemQT REAL," +
                "DiemGK REAL," +
                "DiemCK REAL," +
                "DiemTK REAL,"+
                "TrangThai TEXT,"+
                "PRIMARY KEY (MaSV,MalopMH),"+
                "FOREIGN KEY (MalopMH) REFERENCES LopMonHoc(MalopMH),"+
                "FOREIGN KEY (MaSV) REFERENCES SinhVien(MaSV))");

        // Bảng Người dùng
        db.execSQL("CREATE TABLE NguoiDung (" +
                "UserID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "Username TEXT NOT NULL UNIQUE," +
                "Password TEXT NOT NULL," +
                "Role TEXT CHECK(Role IN ('Admin','SinhVien','GiangVien')) NOT NULL," +
                "MaSV TEXT," +
                "MaGV TEXT," +
                "FOREIGN KEY (MaSV) REFERENCES SinhVien(MaSV)," +
                "FOREIGN KEY (MaGV) REFERENCES GiangVien(MaGV))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Xóa bảng cũ (nếu cần nâng cấp DB)
        db.execSQL("DROP TABLE IF EXISTS Diem");
        db.execSQL("DROP TABLE IF EXISTS LopMonHoc");
        db.execSQL("DROP TABLE IF EXISTS SinhVien");
        db.execSQL("DROP TABLE IF EXISTS Lop");
        db.execSQL("DROP TABLE IF EXISTS Nganh");
        db.execSQL("DROP TABLE IF EXISTS MonHoc");
        db.execSQL("DROP TABLE IF EXISTS GiangVien");
        db.execSQL("DROP TABLE IF EXISTS NguoiDung");
        onCreate(db);
    }
    public SQLiteDatabase open(){
        return this.getWritableDatabase();
    }


}
