package exam;

/** Phần 2: class NhanVien. */
public class NhanVien {
    private String maNV;
    private String hoTen;
    private int tuoi;
    private float luong;
    private String phongBan;

    public NhanVien() {
    }

    public NhanVien(String maNV, String hoTen, int tuoi, float luong, String phongBan) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.luong = luong;
        this.phongBan = phongBan;
    }

    public String getMaNV() { return maNV; }
    public void setMaNV(String maNV) { this.maNV = maNV; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public int getTuoi() { return tuoi; }
    public void setTuoi(int tuoi) { this.tuoi = tuoi; }

    public float getLuong() { return luong; }
    public void setLuong(float luong) { this.luong = luong; }

    public String getPhongBan() { return phongBan; }
    public void setPhongBan(String phongBan) { this.phongBan = phongBan; }
}
