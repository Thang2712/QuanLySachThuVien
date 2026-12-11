public abstract class Sach implements IThanhTien {
    protected String maSach;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach(String maSach, String ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }


    @Override
    public abstract double tinhThanhTien();

    @Override
    public String toString() {
        return String.format("%-6s | %-10s | %,10.0f | %3d | %-10s", maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
    }
}