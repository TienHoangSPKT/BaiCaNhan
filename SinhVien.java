public class SinhVien extends Nguoi {
    private String lop;
    private String khoa;

    public SinhVien(String maSV, String hoTen, String lop, String khoa) {
        super(maSV, hoTen); // Gọi constructor lớp cha
        this.lop = lop;
        this.khoa = khoa;
    }

    @Override
    public String layVaiTro() {
        return "Sinh Vien";
    }

    @Override
    public String toString() {
        return super.toString() + String.format("| %-10s | %-15s", lop, khoa);
    }
}