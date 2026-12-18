package exam;

/** Phần 1: tính phí gửi xe theo số giờ. */
public class ParkingFeeCalculator {

    public static int calculateFee(double hours) {
        if (hours > 0 && hours <= 2) {
            return 5000;
        } else if (hours > 2 && hours <= 8) {
            return 10000;
        } else if (hours > 8 && hours <= 24) {
            return 20000;
        }
        throw new IllegalArgumentException("Số giờ phải trong khoảng (0, 24]");
    }
}
