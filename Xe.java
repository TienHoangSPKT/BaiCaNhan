public class Xe {
    private String maXe;
    private String loaiXe;
    private boolean dangGui; // Dùng boolean xử lý logic dễ hơn String

    public Xe(String maXe, String loaiXe) {
        this.maXe = maXe;
        this.loaiXe = loaiXe;
        this.dangGui = false;
    }

    public String getMaXe() { return maXe; }
    public boolean isDangGui() { return dangGui; }
    public void setDangGui(boolean dangGui) { this.dangGui = dangGui; }

    @Override
    public String toString() {
        return String.format("Xe: %-10s | Loai: %-10s | Trang thai: %s", 
            maXe, loaiXe, (dangGui ? "Dang gui" : "Chua gui"));
    }
}