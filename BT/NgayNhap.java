import java.time.LocalDate;

// Lớp ngày nhập (ngày, tháng, năm)
public class NgayNhap {

    private int ngay;
    private int thang;
    private int nam;

    public NgayNhap() {
    }

    public NgayNhap(int ngay, int thang, int nam) {
        setNgayThangNam(ngay, thang, nam);
    }

    public static boolean laNamNhuan(int nam) {
        return (nam % 4 == 0 && nam % 100 != 0) || nam % 400 == 0;
    }

    public static int soNgayTrongThang(int thang, int nam) {
        switch (thang) {
            case 2: return laNamNhuan(nam) ? 29 : 28;
            case 4: case 6: case 9: case 11: return 30;
            default: return 31;
        }
    }

    public static boolean hopLe(int ngay, int thang, int nam) {
        if (nam <= 0) return false;
        if (thang < 1 || thang > 12) return false;
        if (ngay < 1 || ngay > soNgayTrongThang(thang, nam)) return false;
        // Ngày nhập không được sau ngày hôm nay
        return !LocalDate.of(nam, thang, ngay).isAfter(LocalDate.now());
    }

    public void setNgayThangNam(int ngay, int thang, int nam) {
        if (hopLe(ngay, thang, nam)) {
            this.ngay = ngay;
            this.thang = thang;
            this.nam = nam;
        } else {
            System.out.println("Lỗi: ngày " + ngay + "/" + thang + "/" + nam
                    + " không hợp lệ, giữ nguyên giá trị cũ.");
        }
    }

    public int getNgay() {
        return ngay;
    }

    public int getThang() {
        return thang;
    }

    public int getNam() {
        return nam;
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", ngay, thang, nam);
    }
}