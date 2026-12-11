public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao (String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }


    @Override
    public double tinhThanhTien() {
        return soLuong * donGia * thue;
    }

    @Override
    public String toString() {
        return "STK | " + super.toString() + String.format(" | Thuế: %,.0f", thue) + String.format(" | Thành tiền: %,.0f", tinhThanhTien());
    }
}