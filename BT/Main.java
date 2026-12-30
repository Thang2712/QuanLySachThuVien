import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static ArrayList<Sach> danhSachSach = new ArrayList<>();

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
        } while (s.isEmpty());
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


    static int timViTri(String ma) {
        for (int i = 0; i < danhSachSach.size(); i++) {
            if (danhSachSach.get(i).getMaSach().equalsIgnoreCase(ma)) return i;
        }
        return -1;
    }

    // 1. Nhập danh sách các loại sách
    static void nhapDanhSach() {
        int n;
        do {
            n = docInt("Nhập số sách cần thêm: ");
            if (n <= 0) System.out.println("Lỗi: số sách phải lớn hơn 0");
        } while (n <= 0);

        for (int i = 1; i <= n; i++) {
            System.out.println("\nNhập sách thứ " + i);
            int loai;
            do {
                loai = docInt("Chọn loại sách (1: Sách giáo khoa, 2: Sách tham khảo): ");
                if (loai != 1 && loai != 2) System.out.println("Lỗi: chỉ được chọn 1 hoặc 2");
            } while (loai != 1 && loai != 2);

            String ma;
            do {
                ma = docChuoi("Nhập mã sách: ");
                if (timViTri(ma) != -1) System.out.println("Lỗi: mã sách đã tồn tại!");
            } while (timViTri(ma) != -1);

            NgayNhap ngayNhap = docNgayNhap();
            double donGia = docSoKhongAm("Nhập đơn giá: ");
            int soLuong = docSoLuong();
            String nxb = docChuoi("Nhập nhà xuất bản: ");
            int namXB = docInt("Nhập năm xuất bản: ");

            if (loai == 1) {
                boolean moi = docTinhTrang();
                danhSachSach.add(new SachGiaoKhoa(ma, ngayNhap, donGia, soLuong, nxb, namXB, moi));
            } else {
                double thue = docSoKhongAm("Nhập thuế: ");
                danhSachSach.add(new SachThamKhao(ma, ngayNhap, donGia, soLuong, nxb, namXB, thue));
            }
            System.out.println("Đã thêm sách.");
        }
    }

    // 2. Xuất danh sách các loại sách
    static void xuatDanhSach() {
        if (danhSachSach.isEmpty()) {
            System.out.println("Thư viện chưa có sách nào!");
            return;
        }

        System.out.println("\nDANH SÁCH SÁCH GIÁO KHOA");
        int dem = 0;
        for (Sach s : danhSachSach) {
            if (s instanceof SachGiaoKhoa) {
                System.out.println("\nSách " + (++dem));
                s.hienThiThongTin();
            }
        }
        if (dem == 0) System.out.println("(Không có)");

        System.out.println("\nDANH SÁCH SÁCH THAM KHẢO");
        dem = 0;
        for (Sach s : danhSachSach) {
            if (s instanceof SachThamKhao) {
                System.out.println("\nSách " + (++dem));
                s.hienThiThongTin();
            }
        }
        if (dem == 0) System.out.println("(Không có)");
    }

    // 3. Tính tổng thành tiền cho từng loại
    static void tongThanhTienTungLoai() {
        double tongSGK = 0, tongSTK = 0;
        for (Sach s : danhSachSach) {
            if (s instanceof SachGiaoKhoa) tongSGK += s.tinhThanhTien();
            else if (s instanceof SachThamKhao) tongSTK += s.tinhThanhTien();
        }
        System.out.printf("Tổng thành tiền sách giáo khoa: %,.0f%n", tongSGK);
        System.out.printf("Tổng thành tiền sách tham khảo: %,.0f%n", tongSTK);
    }

    // 4. Trung bình cộng đơn giá sách tham khảo
    static void trungBinhDonGiaThamKhao() {
        double tong = 0;
        int dem = 0;
        for (Sach s : danhSachSach) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) System.out.println("Chưa có sách tham khảo nào!");
        else System.out.printf("Trung bình cộng đơn giá sách tham khảo: %,.2f%n", tong / dem);
    }

    // 5. Xuất sách giáo khoa của nhà xuất bản X
    static void xuatSGKTheoNXB() {
        String x = docChuoi("Nhập tên nhà xuất bản X: ");
        int dem = 0;
        for (Sach s : danhSachSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(x)) {
                System.out.println("\nSách " + (++dem));
                s.hienThiThongTin();
            }
        }
        if (dem == 0) System.out.println("Không có sách giáo khoa nào của nhà xuất bản: " + x);
    }

    // Dữ liệu mẫu để test nhanh
    static void napDuLieuMau() {
        // Tránh nạp trùng mã sách khi chọn chức năng này nhiều lần
        if (timViTri("GK01") != -1 || timViTri("GK02") != -1 || timViTri("GK03") != -1
                || timViTri("TK01") != -1 || timViTri("TK02") != -1) {
            System.out.println("Lỗi: dữ liệu mẫu đã được nạp (hoặc trùng mã sách đã có)!");
            return;
        }
        danhSachSach.add(new SachGiaoKhoa("GK01", new NgayNhap(5, 9, 2026), 15000, 100, "Giáo dục", 2025, true));
        danhSachSach.add(new SachGiaoKhoa("GK02", new NgayNhap(10, 9, 2026), 20000, 50, "Giáo dục", 2020, false));
        danhSachSach.add(new SachGiaoKhoa("GK03", new NgayNhap(12, 10, 2026), 18000, 30, "Kim Đồng", 2026, true));
        danhSachSach.add(new SachThamKhao("TK01", new NgayNhap(1, 11, 2026), 50000, 20, "Trẻ", 2024, 10000));
        danhSachSach.add(new SachThamKhao("TK02", new NgayNhap(15, 11, 2026), 80000, 10, "Giáo dục", 2023, 5000));
        System.out.println("Đã nạp 5 sách mẫu.");
    }

    //Menu chính

    //Menu chính
    public static void main(String[] args) {
        int chon;
        do {
            System.out.println("\nCHƯƠNG TRÌNH QUẢN LÝ SÁCH TRONG THƯ VIỆN");
            System.out.println("1. Nhập danh sách sách");
            System.out.println("2. Xuất danh sách sách");
            System.out.println("3. Tính tổng thành tiền cho từng loại");
            System.out.println("4. Tính trung bình cộng đơn giá sách tham khảo");
            System.out.println("5. Xuất sách giáo khoa của nhà xuất bản X");
            System.out.println("6. Nạp dữ liệu mẫu");
            System.out.println("0. Thoát chương trình");
            chon = docInt("Nhập lựa chọn: ");

            switch (chon) {
                case 1: nhapDanhSach(); break;
                case 2: xuatDanhSach(); break;
                case 3: tongThanhTienTungLoai(); break;
                case 4: trungBinhDonGiaThamKhao(); break;
                case 5: xuatSGKTheoNXB(); break;
                case 6: napDuLieuMau(); break;
                case 0: System.out.println("Tạm biệt!"); break;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 0);

        sc.close();
    }
}