package exam;

import java.util.ArrayList;
import java.util.List;

/** Phần 2: service quản lý nhân viên. */
public class NhanVienService {
    public static final int TUOI_MIN = 18;
    public static final int TUOI_MAX = 60;

    private final List<NhanVien> danhSach = new ArrayList<>();

    /** Thêm 1 nhân viên. Ném IllegalArgumentException nếu dữ liệu không hợp lệ. */
    public void them(NhanVien nv) {
        if (nv == null) {
            throw new IllegalArgumentException("Nhân viên không được null");
        }
        // Validate: các trường không được để trống
        if (isBlank(nv.getMaNV())) {
            throw new IllegalArgumentException("Mã NV không được để trống");
        }
        if (isBlank(nv.getHoTen())) {
            throw new IllegalArgumentException("Họ tên không được để trống");
        }
        if (isBlank(nv.getPhongBan())) {
            throw new IllegalArgumentException("Phòng ban không được để trống");
        }
        // Tuổi 18 - 60
        if (nv.getTuoi() < TUOI_MIN || nv.getTuoi() > TUOI_MAX) {
            throw new IllegalArgumentException("Tuổi phải từ 18 đến 60");
        }
        danhSach.add(nv);
    }

    public List<NhanVien> getDanhSach() {
        return danhSach;
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
