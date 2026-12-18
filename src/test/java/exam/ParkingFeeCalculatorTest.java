package exam;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/** Phần 1: kỹ thuật biên + phân vùng tương đương. */
class ParkingFeeCalculatorTest {

    // Vùng 1: 0 < h <= 2 -> 5000 (biên: 0.01, 1, 2)
    @ParameterizedTest
    @CsvSource({"0.01, 5000", "1, 5000", "2, 5000"})
    void vung1_tu0Den2Gio_tra5000(double hours, int expected) {
        assertEquals(expected, ParkingFeeCalculator.calculateFee(hours));
    }

    // Vùng 2: 2 < h <= 8 -> 10000 (biên: 2.01, 5, 8)
    @ParameterizedTest
    @CsvSource({"2.01, 10000", "5, 10000", "8, 10000"})
    void vung2_tren2Den8Gio_tra10000(double hours, int expected) {
        assertEquals(expected, ParkingFeeCalculator.calculateFee(hours));
    }

    // Vùng 3: 8 < h <= 24 -> 20000 (biên: 8.01, 16, 24)
    @ParameterizedTest
    @CsvSource({"8.01, 20000", "16, 20000", "24, 20000"})
    void vung3_tren8Den24Gio_tra20000(double hours, int expected) {
        assertEquals(expected, ParkingFeeCalculator.calculateFee(hours));
    }

    // Vùng không hợp lệ: h <= 0
    @ParameterizedTest
    @ValueSource(doubles = {0, -0.01, -5})
    void soGioKhongHonHoacBang0_nemException(double hours) {
        assertThrows(IllegalArgumentException.class,
                () -> ParkingFeeCalculator.calculateFee(hours));
    }

    // Vùng không hợp lệ: h > 24
    @ParameterizedTest
    @ValueSource(doubles = {24.01, 25, 100})
    void soGioLonHon24_nemException(double hours) {
        assertThrows(IllegalArgumentException.class,
                () -> ParkingFeeCalculator.calculateFee(hours));
    }

    @Test
    void thongBaoLoiDungKhiNgoaiKhoang() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> ParkingFeeCalculator.calculateFee(0));
        assertEquals("Số giờ phải trong khoảng (0, 24]", ex.getMessage());
    }
}
