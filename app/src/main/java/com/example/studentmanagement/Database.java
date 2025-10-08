package com.example.studentmanagement;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import android.database.Cursor;
import androidx.annotation.Nullable;

public class Database extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 21;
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
        super(context,"QLSV", null,21);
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
        db.execSQL("INSERT INTO Lop VALUES ('74DCTT23','CNTT','TT')");
        db.execSQL("INSERT INTO Lop VALUES ('74DCUT23','KTOT','OT')");
        db.execSQL("INSERT INTO Lop VALUES ('74DCDQ23','CNDQ','DQ')");
        // Bảng Sinh viên
        db.execSQL("CREATE TABLE SinhVien (" +
                "MaSV TEXT PRIMARY KEY," +
                "HoTen TEXT NOT NULL," +
                "NgaySinh TEXT," +
                "GioiTinh TEXT," +
                "DiaChi TEXT," +
                "MaLop TEXT," +
                "FOREIGN KEY (MaLop) REFERENCES Lop(MaLop))");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22507','Nguyen Gia Huy','26-12-2005','Nam','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22506','Nguyen Quoc Hung','21-8-2005','Nam','Son La','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22505','Pham Cong Minh','2-2-2005','Nam','Ninh Binh','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22504','Pham Tung Duong','6-1-2005','Nam','Ninh Binh','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22503','Do Quang Danh','6-2-2005','Nam','Thai Binh','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22501','Nguyen Van A','01-01-2005','Nam','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22502','Tran Thi B','02-02-2005','Nu','Hai Phong','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22508','Le Thi Hoa','15-03-2005','Nu','Nam Dinh','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22509','Hoang Van Nam','10-10-2005','Nam','Ha Nam','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22510','Nguyen Thi Lan','05-05-2005','Nu','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22511','Pham Van Kien','12-12-2005','Nam','Hai Duong','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22512','Tran Van Tuan','08-08-2005','Nam','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22513','Nguyen Thi Mai','03-03-2005','Nu','Bac Giang','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22514','Le Van Hieu','07-07-2005','Nam','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22515','Nguyen Thi Hanh','09-09-2005','Nu','Ha Nam','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22516','Hoang Thi Thu','11-11-2005','Nu','Hai Phong','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22517','Pham Van Dung','04-04-2005','Nam','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22518','Nguyen Van Cuong','06-06-2005','Nam','Ninh Binh','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22519','Tran Thi Kim','13-01-2005','Nu','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22520','Le Van Son','14-02-2005','Nam','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22521','Nguyen Thi Dao','15-03-2005','Nu','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22522','Hoang Van Phuc','16-04-2005','Nam','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22523','Pham Thi Ngoc','17-05-2005','Nu','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22524','Nguyen Van Thang','18-06-2005','Nam','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22525','Tran Thi Huong','19-07-2005','Nu','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22526','Le Van Tien','20-08-2005','Nam','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22527','Nguyen Thi Tuyet','21-09-2005','Nu','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22528','Hoang Van Quang','22-10-2005','Nam','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22529','Pham Thi Minh','23-11-2005','Nu','Ha Noi','74DCTT23')");
        db.execSQL("INSERT INTO SinhVien VALUES('74DCTT22530','Nguyen Van Hung','24-12-2005','Nam','Ha Noi','74DCTT23')");
        // Bảng Môn học
        db.execSQL("CREATE TABLE MonHoc (" +
                "MaMH TEXT PRIMARY KEY," +
                "TenMH TEXT NOT NULL," +
                "SoTinChi INTEGER NOT NULL)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH001','Cơ sở dữ liệu',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH002','Lập trình Java',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH003','Cấu trúc dữ liệu',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH004','Hệ điều hành',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH005','Mạng máy tính',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH006','An toàn thông tin',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH007','Trí tuệ nhân tạo',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH008','Học máy',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH009','Phân tích dữ liệu',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH010','Lập trình Web',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH011','Cơ sở lập trình',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH012','Kỹ thuật lập trình',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH013','Toán rời rạc',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH014','Xác suất thống kê',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH015','Phân tích thiết kế hệ thống',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH016','Quản trị mạng',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH017','Thiết kế giao diện',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH018','Lập trình di động',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH019','Thương mại điện tử',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH020','Kỹ năng mềm',2)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH021','Quản lý dự án',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH022','Big Data',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH023','Blockchain cơ bản',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH024','Phát triển phần mềm',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH025','Python cơ bản',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH026','Java nâng cao',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH027','C++ nâng cao',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH028','Kỹ thuật phần mềm',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH029','Quản trị cơ sở dữ liệu',3)");
        db.execSQL("INSERT INTO MonHoc VALUES ('MH030','Đồ án tốt nghiệp',5)");
        // Bảng Giảng viên
        db.execSQL("CREATE TABLE GiangVien (" +
                "MaGV TEXT PRIMARY KEY," +
                "HoTen TEXT NOT NULL," +
                "BoMon TEXT)");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV01','Nguyen Van A','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV02','Tran Thi B','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV03','Le Van C','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV04','Pham Thi D','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV05','Hoang Van E','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV06','Nguyen Van F','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV07','Tran Thi G','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV08','Le Van H','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV09','Pham Thi I','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV10','Hoang Van J','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV11','Nguyen Van K','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV12','Tran Thi L','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV13','Le Van M','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV14','Pham Thi N','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV15','Hoang Van O','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV16','Nguyen Van P','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV17','Tran Thi Q','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV18','Le Van R','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV19','Pham Thi S','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV20','Hoang Van T','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV21','Nguyen Van U','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV22','Tran Thi V','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV23','Le Van W','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV24','Pham Thi X','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV25','Hoang Van Y','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV26','Nguyen Van Z','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV27','Tran Thi AA','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV28','Le Van BB','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV29','Pham Thi CC','CNTT')");
        db.execSQL("INSERT INTO GiangVien VALUES ('GV30','Hoang Van DD','CNTT')");

        // Bảng Lớp môn học
        db.execSQL("CREATE TABLE LopMonHoc (" +
                "MaLopMH TEXT PRIMARY KEY," +
                "MaLop TEXT," +
                "MaMH TEXT," +
                "MaGV TEXT," +
                "FOREIGN KEY (MaLop) REFERENCES Lop(MaLop)," +
                "FOREIGN KEY (MaMH) REFERENCES MonHoc(MaMH)," +
                "FOREIGN KEY (MaGV) REFERENCES GiangVien(MaGV))");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH01','74DCTT23','MH001','GV01')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH02','74DCTT23','MH002','GV02')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH03','74DCTT23','MH003','GV03')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH04','74DCTT23','MH004','GV04')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH05','74DCTT23','MH005','GV05')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH06','74DCTT23','MH006','GV06')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH07','74DCTT23','MH007','GV07')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH08','74DCTT23','MH008','GV08')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH09','74DCTT23','MH009','GV09')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH10','74DCTT23','MH010','GV10')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH11','74DCTT23','MH011','GV11')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH12','74DCTT23','MH012','GV12')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH13','74DCTT23','MH013','GV13')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH14','74DCTT23','MH014','GV14')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH15','74DCTT23','MH015','GV15')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH16','74DCTT23','MH016','GV16')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH17','74DCTT23','MH017','GV17')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH18','74DCTT23','MH018','GV18')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH19','74DCTT23','MH019','GV19')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH20','74DCTT23','MH020','GV20')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH21','74DCTT23','MH021','GV21')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH22','74DCTT23','MH022','GV22')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH23','74DCTT23','MH023','GV23')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH24','74DCTT23','MH024','GV24')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH25','74DCTT23','MH025','GV25')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH26','74DCTT23','MH026','GV26')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH27','74DCTT23','MH027','GV27')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH28','74DCTT23','MH028','GV28')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH29','74DCTT23','MH029','GV29')");
        db.execSQL("INSERT INTO LopMonHoc VALUES ('LMH30','74DCTT23','MH030','GV30')");

        // Bảng Điểm
        db.execSQL("CREATE TABLE Diem (" +
                "MaSV TEXT," +
                "MaLopMH TEXT,"+
                "DiemQT REAL," +
                "DiemGK REAL," +
                "DiemCK REAL," +
                "DiemTK REAL,"+
                "TrangThai TEXT,"+
                "PRIMARY KEY (MaSV,MaLopMH),"+
                "FOREIGN KEY (MaLopMH) REFERENCES LopMonHoc(MaLopMH),"+
                "FOREIGN KEY (MaSV) REFERENCES SinhVien(MaSV))");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22501','LMH01',8,7,9,8.2,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22502','LMH02',6,7,7,6.8,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22503','LMH03',9,8,9,8.7,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22504','LMH04',7,8,8,7.8,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22505','LMH05',5,6,6,5.8,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22506','LMH06',8,9,9,8.9,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22507','LMH07',7,7,8,7.4,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22508','LMH08',6,6,7,6.4,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22509','LMH09',9,9,10,9.4,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22510','LMH10',4,5,6,5.0,'Không đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22511','LMH11',7,8,9,8.0,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22512','LMH12',6,6,6,6.0,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22513','LMH13',8,7,8,7.6,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22514','LMH14',5,5,5,5.0,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22515','LMH15',9,9,9,9.0,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22516','LMH16',7,6,7,6.8,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22517','LMH17',6,5,6,5.6,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22518','LMH18',8,8,8,8.0,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22519','LMH19',7,7,7,7.0,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22520','LMH20',6,6,6,6.0,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22521','LMH21',9,8,9,8.6,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22522','LMH22',5,5,5,5.0,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22523','LMH23',8,9,9,8.8,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22524','LMH24',7,7,7,7.0,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22525','LMH25',6,6,6,6.0,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22526','LMH26',9,9,9,9.0,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22527','LMH27',8,8,8,8.0,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22528','LMH28',7,7,7,7.0,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22529','LMH29',6,6,6,6.0,'Đạt')");
        db.execSQL("INSERT INTO Diem VALUES ('74DCTT22530','LMH30',5,5,5,5.0,'Đạt')");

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
    // Lấy danh sách lớp
    public ArrayList<String> getAllLop() {
        ArrayList<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT MaLop FROM Lop", null);
        while (c.moveToNext()) {
            list.add(c.getString(0));
        }
        c.close();
        return list;
    }

    // Lấy sinh viên theo mã lớp
    public ArrayList<SinhVien> getSinhVienByLop(String maLop) {
        ArrayList<SinhVien> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT MaSV, HoTen, MaLop FROM SinhVien WHERE MaLop = ?", new String[]{maLop});
        while (c.moveToNext()) {
            String maSV = c.getString(c.getColumnIndexOrThrow("MaSV"));
            String hoTen = c.getString(c.getColumnIndexOrThrow("HoTen"));
            String lop = c.getString(c.getColumnIndexOrThrow("MaLop"));
            list.add(new SinhVien(maSV, hoTen, lop));
        }
        c.close();
        return list;
    }


    public SQLiteDatabase open(){
        return this.getWritableDatabase();
    }


}
