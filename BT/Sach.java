import java.time.Year;

// Lớp cha: Sách (trừu tượng vì mỗi loại sách tính thành tiền khác nhau)
public abstract class Sach implements ITinhTien {

    private String maSach;
    private NgayNhap ngayNhap;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;
    private int namXuatBan;

    public Sach() {
        ngayNhap = new NgayNhap();
    }

    public Sach(String maSach, NgayNhap ngayNhap, double donGia, int soLuong,
                String nhaXuatBan, int namXuatBan) {
        setMaSach(maSach);
        setNgayNhap(ngayNhap);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
        setNamXuatBan(namXuatBan);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public NgayNhap getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(NgayNhap ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia < 0) {
            throw new IllegalArgumentException("Đơn giá không được âm: " + donGia);
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("Số lượng không được âm: " + soLuong);
        }
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Year.now().getValue();
        if (namXuatBan <= 0 || namXuatBan > namHienTai) {
            throw new IllegalArgumentException("Năm xuất bản phải từ 1 đến " + namHienTai);
        }
        this.namXuatBan = namXuatBan;
    }

    // Lớp con bắt buộc phải cài đặt
    @Override
    public abstract double tinhThanhTien();

    public abstract String loaiSach();

    public void hienThiThongTin() {
        System.out.println("Loại sách    : " + loaiSach());
        System.out.println("Mã sách      : " + maSach);
        System.out.println("Ngày nhập    : " + ngayNhap);
        System.out.printf ("Đơn giá      : %,.0f%n", donGia);
        System.out.println("Số lượng     : " + soLuong);
        System.out.println("Nhà xuất bản : " + nhaXuatBan);
        System.out.println("Năm xuất bản : " + namXuatBan);
    }

    @Override
    public String toString() {
        return String.format("%-6s | %s | %,10.0f | %3d | %-10s | %d",
                maSach, ngayNhap, donGia, soLuong, nhaXuatBan, namXuatBan);
    }

    // Chuyển thành một dòng để ghi file, lớp con nối thêm phần riêng của mình
    public String thanhDongFile() {
        return maSach + ";" + ngayNhap + ";" + donGia + ";" + soLuong + ";" + nhaXuatBan + ";" + namXuatBan;
    }
}
