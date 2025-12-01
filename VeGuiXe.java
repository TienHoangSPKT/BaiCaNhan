import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class VeGuiXe {
    private String maVe;
    private Xe xe;
    private LocalDateTime thoiGianVao;
    private LocalDateTime thoiGianRa;
    private long giaTien;
    
    public static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public VeGuiXe(String maVe, Xe xe) {
        this.maVe = maVe;
        this.xe = xe;
        this.thoiGianVao = LocalDateTime.now();
    }

    public Xe getXe() { return xe; }
    public LocalDateTime getThoiGianRa() { return thoiGianRa; }

    // Logic tính tiền
    public long tinhTien() {
        this.thoiGianRa = LocalDateTime.now();
        Duration duration = Duration.between(thoiGianVao, thoiGianRa);
        long soGio = duration.toHours();
        if (duration.toMinutes() % 60 > 0) soGio++; // Làm tròn lên
        if (soGio == 0) soGio = 1; // Tối thiểu 1h

        this.giaTien = soGio * 3000; // 3000 VND/giờ
        return this.giaTien;
    }

    @Override
    public String toString() {
        return String.format("Ve: %s | Xe: %s | Vao: %s", 
            maVe, xe.getMaXe(), thoiGianVao.format(FORMATTER));
    }
}