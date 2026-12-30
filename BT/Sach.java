// Lớp cha: Sách (trừu tượng vì mỗi loại sách tính thành tiền khác nhau)
public abstract class Sach implements ITinhTien {

    private String maSach;
    private NgayNhap ngayNhap;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;

    public Sach() {
        ngayNhap = new NgayNhap();
    }

    public Sach(String maSach, NgayNhap ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        setMaSach(maSach);
        setNgayNhap(ngayNhap);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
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
        if (donGia >= 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Lỗi: đơn giá " + donGia
                    + " không hợp lệ (không được âm), giữ nguyên giá trị cũ.");
        }
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong >= 0) {
            this.soLuong = soLuong;
        } else {
            System.out.println("Lỗi: số lượng " + soLuong
                    + " không hợp lệ (không được âm), giữ nguyên giá trị cũ.");
        }
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    // Lớp con bắt buộc phải cài đặt
    public abstract double tinhThanhTien();

    public abstract String loaiSach();


    public void hienThiThongTin() {
        System.out.println("Loại sách    : " + loaiSach());
        System.out.println("Mã sách      : " + maSach);
        System.out.println("Ngày nhập    : " + ngayNhap);
        System.out.printf ("Đơn giá      : %,.0f%n", donGia);
        System.out.println("Số lượng     : " + soLuong);
        System.out.println("Nhà xuất bản : " + nhaXuatBan);
    }

    @Override
    public String toString() {
        return String.format("%-6s | %s | %,10.0f | %3d | %-10s",
                maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
    }
}