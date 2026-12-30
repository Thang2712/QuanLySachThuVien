// Ngoại lệ tự định nghĩa: ném khi không tìm thấy sách theo mã
public class KhongTimThaySachException extends Exception {

    public KhongTimThaySachException(String maSach) {
        super("Không tìm thấy sách có mã: " + maSach);
    }
}
