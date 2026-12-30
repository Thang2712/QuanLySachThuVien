// Lớp con: Sách giáo khoa
public class SachGiaoKhoa extends Sach {

    private boolean moi; // true: mới, false: cũ

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, NgayNhap ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, int namXuatBan, boolean moi) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, namXuatBan);
        setMoi(moi);
    }

    public boolean isMoi() {
        return moi;
    }

    public void setMoi(boolean moi) {
        this.moi = moi;
    }

    @Override
    public double tinhThanhTien() {
        if (moi) return getSoLuong() * getDonGia();
        else return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String loaiSach() {
        return "Sách giáo khoa";
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Tình trạng   : " + (moi ? "Mới" : "Cũ"));
        System.out.printf ("Thành tiền   : %,.0f%n", tinhThanhTien());
    }

    @Override
    public String toString() {
        return "SGK | " + super.toString() + " | " + (moi ? "Mới" : "Cũ")
                + String.format(" | Thành tiền: %,.0f", tinhThanhTien());
    }

    @Override
    public String thanhDongFile() {
        return "SGK;" + super.thanhDongFile() + ";" + moi;
    }
}
