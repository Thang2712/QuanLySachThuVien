import java.util.ArrayList;
import java.util.List;


public class Main {
    private final List<Sach> dsSach = new ArrayList<>();

    public void themSach(Sach s) {
        dsSach.add(s);
    }

    public double tongTien() {
        double tong = 0;
        for (Sach s : dsSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public void inDanhSach() {
        for (Sach s : dsSach) System.out.println(s);
    }

    public static void main(String[] args) {
        Main tv = new Main();
        tv.themSach(new SachGiaoKhoa("GK01", "01/09/2026", 15000, 10, "Giáo Dục", true));
        tv.themSach(new SachGiaoKhoa("GK02", "05/09/2026", 20000, 4, "Giáo Dục", false));
        tv.themSach(new SachThamKhao("TK01", "10/10/2026", 50000, 3, "Trẻ", 10000));
        tv.themSach(new SachThamKhao("TK02", "12/11/2026", 80000, 2, "Kim Đồng", 5000));

        tv.inDanhSach();
        System.out.printf("Tổng tiền tất cả sách: %,.0f VNĐ%n", tv.tongTien());
    }
}