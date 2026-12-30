import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

// Lớp quản lý danh sách sách (không nhập từ bàn phím, việc đó của Main)
public class DSSach {

    private ArrayList<Sach> ds = new ArrayList<>();

    public int soSach() {
        return ds.size();
    }

    public boolean isRong() {
        return ds.isEmpty();
    }

    public boolean daCo(String maSach) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) return true;
        }
        return false;
    }

    // Thêm: báo lỗi nếu trùng mã
    public void them(Sach s) {
        if (daCo(s.getMaSach())) {
            throw new IllegalArgumentException("Mã sách đã tồn tại: " + s.getMaSach());
        }
        ds.add(s);
    }

    // Tìm theo mã: báo lỗi nếu không có
    public Sach tim(String maSach) throws KhongTimThaySachException {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) return s;
        }
        throw new KhongTimThaySachException(maSach);
    }

    // Xóa: dùng lại tim(), không có sách thì ngoại lệ được chuyển tiếp ra ngoài
    public void xoa(String maSach) throws KhongTimThaySachException {
        ds.remove(tim(maSach));
    }

    // Đa hình: mỗi loại sách tự chạy hienThiThongTin() của mình
    public void hienThi() {
        for (int i = 0; i < ds.size(); i++) {
            System.out.println("\nSách " + (i + 1));
            ds.get(i).hienThiThongTin();
        }
    }

    public double tongTienGiaoKhoa() {
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double tongTienThamKhao() {
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double tongTien() {
        double tong = 0;
        for (Sach s : ds) tong += s.tinhThanhTien();
        return tong;
    }

    public double trungBinhDonGiaThamKhao() {
        double tong = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) throw new IllegalStateException("Chưa có sách tham khảo nào!");
        return tong / dem;
    }

    public ArrayList<Sach> giaoKhoaTheoNXB(String nxb) {
        ArrayList<Sach> kq = new ArrayList<>();
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) kq.add(s);
        }
        return kq;
    }

    // Ghi file: mỗi cuốn sách là một dòng, các trường cách nhau bằng dấu ;
    public void ghiFile(String tenFile) throws IOException {
        // try-with-resources: tự đóng file kể cả khi có lỗi
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile, StandardCharsets.UTF_8))) {
            for (Sach s : ds) {
                bw.write(s.thanhDongFile());
                bw.newLine();
            }
        }
    }

    // Đọc file: thay danh sách hiện tại, bỏ qua dòng sai và trả về danh sách lỗi
    public ArrayList<String> docFile(String tenFile) throws IOException {
        DSSach moi = new DSSach();
        ArrayList<String> loi = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(tenFile, StandardCharsets.UTF_8))) {
            String dong;
            int soDong = 0;
            while ((dong = br.readLine()) != null) {
                soDong++;
                if (dong.isBlank()) continue;
                try {
                    moi.them(taoSachTuDong(dong));
                } catch (IllegalArgumentException e) {
                    loi.add("Dòng " + soDong + ": " + e.getMessage());
                }
            }
        }
        ds = moi.ds; // chỉ thay khi đã đọc xong file
        return loi;
    }

    // Tách một dòng thành đối tượng; constructor sẽ kiểm tra năm, số lượng, đơn giá...
    private static Sach taoSachTuDong(String dong) {
        String[] f = dong.split(";", -1);
        if (f.length != 8) {
            throw new IllegalArgumentException("phải có 8 trường, đang có " + f.length);
        }
        String ma = f[1].trim();
        String nxb = f[5].trim();
        if (ma.isEmpty() || nxb.isEmpty()) {
            throw new IllegalArgumentException("mã sách và nhà xuất bản không được trống");
        }
        String[] d = f[2].split("/");
        if (d.length != 3) {
            throw new IllegalArgumentException("ngày nhập phải có dạng dd/mm/yyyy");
        }
        NgayNhap ngay = new NgayNhap(Integer.parseInt(d[0]), Integer.parseInt(d[1]), Integer.parseInt(d[2]));
        double donGia = Double.parseDouble(f[3]);
        int soLuong = Integer.parseInt(f[4]);
        int namXB = Integer.parseInt(f[6]);

        if (f[0].equals("SGK")) {
            if (!f[7].equals("true") && !f[7].equals("false")) {
                throw new IllegalArgumentException("tình trạng phải là true hoặc false");
            }
            return new SachGiaoKhoa(ma, ngay, donGia, soLuong, nxb, namXB, Boolean.parseBoolean(f[7]));
        }
        if (f[0].equals("STK")) {
            return new SachThamKhao(ma, ngay, donGia, soLuong, nxb, namXB, Double.parseDouble(f[7]));
        }
        throw new IllegalArgumentException("loại sách không xác định: " + f[0]);
    }
}
