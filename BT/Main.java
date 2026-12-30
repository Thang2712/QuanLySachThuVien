import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static final String TEN_FILE = "SACH.TXT";
    static DSSach dsSach = new DSSach();

    //Hàm đọc dữ liệu an toàn
    static int docInt(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: vui lòng nhập số nguyên!");
            }
        }
    }

    static double docDouble(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                double x = Double.parseDouble(sc.nextLine().trim());
                // Chặn NaN và Infinity (parseDouble vẫn chấp nhận 2 giá trị này)
                if (Double.isNaN(x) || Double.isInfinite(x)) throw new NumberFormatException();
                return x;
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: vui lòng nhập số!");
            }
        }
    }

    static String docChuoi(String msg) {
        String s;
        do {
            System.out.print(msg);
            s = sc.nextLine().trim();
            if (s.isEmpty()) System.out.println("Lỗi: không được để trống!");
            // Dấu ; dùng để ngăn cách các trường trong SACH.TXT
            if (s.contains(";")) System.out.println("Lỗi: không được chứa dấu ;");
        } while (s.isEmpty() || s.contains(";"));
        return s;
    }

    static double docSoKhongAm(String msg) {
        double x;
        do {
            x = docDouble(msg);
            if (x < 0) System.out.println("Lỗi: giá trị không được âm");
        } while (x < 0);
        return x;
    }

    static int docSoLuong() {
        int sl;
        do {
            sl = docInt("Nhập số lượng: ");
            if (sl < 0) System.out.println("Lỗi: số lượng không được âm");
        } while (sl < 0);
        return sl;
    }

    static NgayNhap docNgayNhap() {
        int ngay, thang, nam;
        while (true) {
            System.out.println("Nhập ngày nhập:");
            ngay = docInt("  Ngày : ");
            thang = docInt("  Tháng: ");
            nam = docInt("  Năm  : ");
            if (NgayNhap.hopLe(ngay, thang, nam)) return new NgayNhap(ngay, thang, nam);
            System.out.println("Lỗi: ngày tháng năm không hợp lệ, vui lòng nhập lại!");
        }
    }

    static boolean docTinhTrang() {
        int tt;
        do {
            tt = docInt("Nhập tình trạng (1: Mới, 0: Cũ): ");
            if (tt != 0 && tt != 1) System.out.println("Lỗi: chỉ được nhập 1 hoặc 0");
        } while (tt != 0 && tt != 1);
        return tt == 1;
    }

    // 1. Thêm sách
    static void themSach() {
        int loai;
        do {
            loai = docInt("Chọn loại sách (1: Sách giáo khoa, 2: Sách tham khảo): ");
            if (loai != 1 && loai != 2) System.out.println("Lỗi: chỉ được chọn 1 hoặc 2");
        } while (loai != 1 && loai != 2);

        String ma = docChuoi("Nhập mã sách: ");
        if (dsSach.daCo(ma)) {
            System.out.println("Lỗi: mã sách đã tồn tại!");
            return;
        }
        NgayNhap ngayNhap = docNgayNhap();
        double donGia = docSoKhongAm("Nhập đơn giá: ");
        int soLuong = docSoLuong();
        String nxb = docChuoi("Nhập nhà xuất bản: ");
        int namXB = docInt("Nhập năm xuất bản: ");

        try {
            if (loai == 1) {
                boolean moi = docTinhTrang();
                dsSach.them(new SachGiaoKhoa(ma, ngayNhap, donGia, soLuong, nxb, namXB, moi));
            } else {
                double thue = docSoKhongAm("Nhập thuế: ");
                dsSach.them(new SachThamKhao(ma, ngayNhap, donGia, soLuong, nxb, namXB, thue));
            }
            System.out.println("Đã thêm sách.");
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage() + ". Chưa thêm sách.");
        }
    }

    // 2. Hiển thị danh sách
    static void hienThiSach() {
        if (dsSach.isRong()) System.out.println("Thư viện chưa có sách nào!");
        else dsSach.hienThi();
    }

    // 3. Sửa sách (mã sách giữ nguyên)
    static void suaSach() {
        try {
            Sach s = dsSach.tim(docChuoi("Nhập mã sách cần sửa: "));
            s.hienThiThongTin();
            System.out.println("Nhập thông tin mới:");
            // Sửa năm trước: nếu năm sai thì dừng ngay, chưa đổi gì khác
            s.setNamXuatBan(docInt("Nhập năm xuất bản: "));
            s.setDonGia(docSoKhongAm("Nhập đơn giá: "));
            s.setSoLuong(docSoLuong());
            s.setNhaXuatBan(docChuoi("Nhập nhà xuất bản: "));
            System.out.println("Đã cập nhật sách.");
        } catch (KhongTimThaySachException | IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // 4. Xóa sách
    static void xoaSach() {
        try {
            dsSach.xoa(docChuoi("Nhập mã sách cần xóa: "));
            System.out.println("Đã xóa sách.");
        } catch (KhongTimThaySachException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // 5. Tìm sách
    static void timSach() {
        try {
            Sach s = dsSach.tim(docChuoi("Nhập mã sách cần tìm: "));
            s.hienThiThongTin();
        } catch (KhongTimThaySachException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // 6. Thống kê tổng tiền
    static void thongKeTongTien() {
        System.out.printf("Tổng thành tiền sách giáo khoa: %,.0f%n", dsSach.tongTienGiaoKhoa());
        System.out.printf("Tổng thành tiền sách tham khảo: %,.0f%n", dsSach.tongTienThamKhao());
        System.out.printf("Tổng thành tiền tất cả sách   : %,.0f%n", dsSach.tongTien());
    }

    // 7. Trung bình đơn giá sách tham khảo
    static void trungBinhDonGia() {
        try {
            System.out.printf("Trung bình đơn giá sách tham khảo: %,.2f%n", dsSach.trungBinhDonGiaThamKhao());
        } catch (IllegalStateException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // 8. Xuất sách giáo khoa theo nhà xuất bản
    static void xuatGiaoKhoaTheoNXB() {
        String nxb = docChuoi("Nhập tên nhà xuất bản: ");
        ArrayList<Sach> kq = dsSach.giaoKhoaTheoNXB(nxb);
        if (kq.isEmpty()) System.out.println("Không có sách giáo khoa nào của nhà xuất bản: " + nxb);
        for (Sach s : kq) System.out.println(s);
    }

    // 9. Dữ liệu mẫu để test nhanh
    static void napDuLieuMau() {
        try {
            dsSach.them(new SachGiaoKhoa("GK01", new NgayNhap(5, 9, 2026), 15000, 100, "Giáo dục", 2025, true));
            dsSach.them(new SachGiaoKhoa("GK02", new NgayNhap(10, 9, 2026), 20000, 50, "Giáo dục", 2020, false));
            dsSach.them(new SachGiaoKhoa("GK03", new NgayNhap(12, 10, 2026), 18000, 30, "Kim Đồng", 2026, true));
            dsSach.them(new SachThamKhao("TK01", new NgayNhap(1, 11, 2026), 50000, 20, "Trẻ", 2024, 10000));
            dsSach.them(new SachThamKhao("TK02", new NgayNhap(15, 11, 2026), 80000, 10, "Giáo dục", 2023, 5000));
            System.out.println("Đã nạp 5 sách mẫu.");
        } catch (IllegalArgumentException e) {
            System.out.println("Dừng nạp dữ liệu mẫu: " + e.getMessage());
        }
    }

    // 10. Ghi file
    static void ghiFile() {
        // Tránh ghi đè file cũ bằng danh sách trống
        if (dsSach.isRong()) {
            System.out.println("Danh sách trống, không ghi file.");
            return;
        }
        try {
            dsSach.ghiFile(TEN_FILE);
            System.out.println("Đã ghi " + dsSach.soSach() + " sách vào " + TEN_FILE);
        } catch (IOException e) {
            System.out.println("Lỗi ghi file: " + e.getMessage());
        }
    }

    // 11. Đọc file
    static void docFile() {
        try {
            ArrayList<String> loi = dsSach.docFile(TEN_FILE);
            System.out.println("Đã đọc " + dsSach.soSach() + " sách từ " + TEN_FILE);
            if (!loi.isEmpty()) System.out.println("Bỏ qua " + loi.size() + " dòng không hợp lệ:");
            for (String s : loi) System.out.println("  " + s);
        } catch (FileNotFoundException e) {
            System.out.println("Lỗi: không mở được file " + TEN_FILE + ", hãy ghi file trước.");
        } catch (IOException e) {
            System.out.println("Lỗi đọc file: " + e.getMessage());
        }
    }

    // Menu chính
    public static void main(String[] args) {
        int chon;
        do {
            System.out.println("\nCHƯƠNG TRÌNH QUẢN LÝ SÁCH TRONG THƯ VIỆN");
            System.out.println("1. Thêm sách");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Sửa sách");
            System.out.println("4. Xóa sách");
            System.out.println("5. Tìm sách theo mã");
            System.out.println("6. Thống kê tổng tiền");
            System.out.println("7. Trung bình đơn giá sách tham khảo");
            System.out.println("8. Xuất sách giáo khoa theo nhà xuất bản");
            System.out.println("9. Nạp dữ liệu mẫu");
            System.out.println("10. Ghi danh sách vào " + TEN_FILE);
            System.out.println("11. Đọc danh sách từ " + TEN_FILE + " (thay danh sách hiện tại)");
            System.out.println("0. Thoát chương trình");
            chon = docInt("Nhập lựa chọn: ");

            switch (chon) {
                case 1: themSach(); break;
                case 2: hienThiSach(); break;
                case 3: suaSach(); break;
                case 4: xoaSach(); break;
                case 5: timSach(); break;
                case 6: thongKeTongTien(); break;
                case 7: trungBinhDonGia(); break;
                case 8: xuatGiaoKhoaTheoNXB(); break;
                case 9: napDuLieuMau(); break;
                case 10: ghiFile(); break;
                case 11: docFile(); break;
                case 0: System.out.println("Tạm biệt!"); break;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 0);

        sc.close();
    }
}
