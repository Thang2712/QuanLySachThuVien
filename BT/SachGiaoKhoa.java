public class SachGiaoKhoa extends Sach {
    private boolean moi;

    public SachGiaoKhoa(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan, boolean moi) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.moi = moi;
    }

    @Override
    public double tinhThanhTien() {
        return moi ? soLuong * donGia : soLuong * donGia * 0.5;
    }

    @Override
    public String toString() {
        return "SGK | " + super.toString() + " | " + (moi ? "Mới" : "Cũ") + String.format(" | Thành tiền: %,.0f", tinhThanhTien());
    }
}