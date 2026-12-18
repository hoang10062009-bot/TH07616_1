package exam;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

/** Phần 2: test hàm "Thêm" (tuổi 18-60) + Validate trường không được để trống. */
class NhanVienServiceTest {

    private NhanVienService service;

    @BeforeEach
    void setUp() {
        service = new NhanVienService();
    }

    private NhanVien nv(int tuoi) {
        return new NhanVien("NV01", "Nguyen Van A", tuoi, 10000000f, "IT");
    }

    // ---------- Tuổi: biên + phân vùng tương đương ----------

    // Vùng hợp lệ: 18..60 (biên dưới 18, 19; giữa 35; biên trên 59, 60)
    @ParameterizedTest
    @ValueSource(ints = {18, 19, 35, 59, 60})
    void tuoiHopLe_themThanhCong(int tuoi) {
        NhanVien n = nv(tuoi);
        assertDoesNotThrow(() -> service.them(n));
        assertEquals(1, service.getDanhSach().size());
        assertTrue(service.getDanhSach().contains(n));
    }

    // Vùng không hợp lệ dưới 18 (biên 17, giữa 10, 0, âm)
    @ParameterizedTest
    @ValueSource(ints = {17, 10, 0, -1})
    void tuoiNhoHon18_nemException(int tuoi) {
        assertThrows(IllegalArgumentException.class, () -> service.them(nv(tuoi)));
        assertTrue(service.getDanhSach().isEmpty());
    }

    // Vùng không hợp lệ trên 60 (biên 61, giữa 80, 150)
    @ParameterizedTest
    @ValueSource(ints = {61, 80, 150})
    void tuoiLonHon60_nemException(int tuoi) {
        assertThrows(IllegalArgumentException.class, () -> service.them(nv(tuoi)));
        assertTrue(service.getDanhSach().isEmpty());
    }

    // ---------- Validate: các trường không được để trống ----------

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void maNVTrong_nemException(String maNV) {
        NhanVien n = new NhanVien(maNV, "Nguyen Van A", 25, 10000000f, "IT");
        assertThrows(IllegalArgumentException.class, () -> service.them(n));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void hoTenTrong_nemException(String hoTen) {
        NhanVien n = new NhanVien("NV01", hoTen, 25, 10000000f, "IT");
        assertThrows(IllegalArgumentException.class, () -> service.them(n));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void phongBanTrong_nemException(String phongBan) {
        NhanVien n = new NhanVien("NV01", "Nguyen Van A", 25, 10000000f, phongBan);
        assertThrows(IllegalArgumentException.class, () -> service.them(n));
    }

    @Test
    void nhanVienNull_nemException() {
        assertThrows(IllegalArgumentException.class, () -> service.them(null));
    }
}
