// Lớp con: Sách tham khảo
public class SachThamKhao extends Sach {

    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, NgayNhap ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, int namXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, namXuatBan);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thuế không được âm: " + thue);
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String loaiSach() {
        return "Sách tham khảo";
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.printf ("Thuế         : %,.0f%n", thue);
        System.out.printf ("Thành tiền   : %,.0f%n", tinhThanhTien());
    }

    @Override
    public String toString() {
        return "STK | " + super.toString()
                + String.format(" | Thuế: %,.0f | Thành tiền: %,.0f", thue, tinhThanhTien());
    }

    @Override
    public String thanhDongFile() {
        return "STK;" + super.thanhDongFile() + ";" + thue;
    }
}
