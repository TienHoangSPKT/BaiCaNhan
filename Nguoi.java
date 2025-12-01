public abstract class Nguoi {
    protected String maDinhDanh; // protected để lớp con truy cập được
    protected String hoTen;

    public Nguoi(String maDinhDanh, String hoTen) {
        this.maDinhDanh = maDinhDanh;
        this.hoTen = hoTen;
    }

    public String getMaDinhDanh() {
        return maDinhDanh;
    }

    public String getHoTen() {
        return hoTen;
    }

    // Phương thức trừu tượng buộc lớp con phải viết lại
    public abstract String layVaiTro();

    @Override
    public String toString() {
        return String.format("%-10s | %-20s", maDinhDanh, hoTen);
    }
}