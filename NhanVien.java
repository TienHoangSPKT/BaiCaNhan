public class NhanVien extends Nguoi {
    private String caLam;

    public NhanVien(String maNV, String hoTen, String caLam) {
        super(maNV, hoTen);
        this.caLam = caLam;
    }

    @Override
    public String layVaiTro() {
        return "Nhan Vien";
    }

    @Override
    public String toString() {
        return super.toString() + String.format("| %-10s", caLam);
    }
}