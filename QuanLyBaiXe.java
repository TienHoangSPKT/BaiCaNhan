import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyBaiXe {
    private ArrayList<SinhVien> dsSinhVien = new ArrayList<>();
    private ArrayList<NhanVien> dsNhanVien = new ArrayList<>();
    private ArrayList<Xe> dsXe = new ArrayList<>();
    private ArrayList<VeGuiXe> dsVe = new ArrayList<>();
    
    private int idCounter = 1;
    
    private Xe timXe(String maXe) {
        for (Xe x : dsXe) {
            if (x.getMaXe().equalsIgnoreCase(maXe)) {
                return x;
            }
        }
        return null;
    }

    private VeGuiXe timVeCuaXe(String maXe) {
        for (VeGuiXe v : dsVe) {
            if (v.getXe().getMaXe().equalsIgnoreCase(maXe) && v.getThoiGianRa() == null) {
                return v;
            }
        }
        return null;
    }

    public void nhapXe() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma xe can gui: ");
        String maXe = sc.nextLine();
        
        Xe x = timXe(maXe);
        if (x == null) {
            System.out.println("Xe nay chua dang ky trong he thong!");
            return;
        }

        if (x.isDangGui()) {
            System.out.println("Xe nay dang o trong bai roi!");
            return;
        }

        // Tạo vé
        String maVe = "VE" + String.format("%03d", idCounter++);
        VeGuiXe ve = new VeGuiXe(maVe, x);
        dsVe.add(ve);
        
        // Cập nhật trạng thái xe
        x.setDangGui(true);
        
        System.out.println("Da nhan xe vao. " + ve);
    }

    public void traXe() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma xe can lay: ");
        String maXe = sc.nextLine();

        VeGuiXe ve = timVeCuaXe(maXe);
        if (ve == null) {
            System.out.println("Khong tim thay ve xe hop le (Xe khong co trong bai).");
            return;
        }

        long tien = ve.tinhTien();
        ve.getXe().setDangGui(false);

        System.out.println("Xuat xe thanh cong!");
        System.out.println("--- HOA DON ---");
        System.out.println("Ma Xe: " + ve.getXe().getMaXe());
        System.out.println("Thoi gian ra: " + ve.getThoiGianRa().format(VeGuiXe.FORMATTER));
        System.out.println("Tong tien: " + tien + " VND");
    }

    public void themSinhVien() {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- Them Sinh Vien ---");
        try {
            System.out.print("Ma SV: "); String ma = sc.nextLine();
            System.out.print("Ho ten: "); String ten = sc.nextLine();
            System.out.print("Lop: "); String lop = sc.nextLine();
            System.out.print("Khoa: "); String khoa = sc.nextLine();
            
            dsSinhVien.add(new SinhVien(ma, ten, lop, khoa));
            System.out.println("Them thanh cong!");
        } catch (Exception e) {
            System.out.println("Loi nhap lieu!");
        }
    }

    public void themXe() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ma Xe: "); String ma = sc.nextLine();
        System.out.print("Loai Xe: "); String loai = sc.nextLine();
        
        if (timXe(ma) != null) {
            System.out.println("Ma xe da ton tai!");
            return;
        }
        dsXe.add(new Xe(ma, loai));
        System.out.println("Them xe thanh cong!");
    }
    
    public void hienThiDanhSach() {
        System.out.println("\n--- DANH SACH XE TRONG HE THONG ---");
        if (dsXe.isEmpty()) System.out.println("(Trong)");
        for (Xe x : dsXe) {
            System.out.println(x);
        }
        
        System.out.println("\n--- DANH SACH SINH VIEN ---");
        if (dsSinhVien.isEmpty()) System.out.println("(Trong)");
        for (SinhVien sv : dsSinhVien) {
            System.out.println(sv);
        }
    }

    public static void main(String[] args) {
        QuanLyBaiXe app = new QuanLyBaiXe();
        Scanner sc = new Scanner(System.in);
        int chon = 0;

        do {
            System.out.println("\n====== QUAN LY BAI XE ======");
            System.out.println("1. Nhap xe vao (Gui xe)");
            System.out.println("2. Xuat xe ra (Tra xe)");
            System.out.println("3. Them Sinh Vien");
            System.out.println("4. Them Xe");
            System.out.println("5. Xem danh sach du lieu");
            System.out.println("0. Thoat");
            System.out.print("Moi chon: ");
            
            try {
                chon = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                chon = -1;
            }

            switch (chon) {
                case 1: app.nhapXe(); break;
                case 2: app.traXe(); break;
                case 3: app.themSinhVien(); break;
                case 4: app.themXe(); break;
                case 5: app.hienThiDanhSach(); break;
                case 0: System.out.println("Tam biet!"); break;
                default: System.out.println("Chon sai, vui long chon lai!");
            }
        } while (chon != 0);
    }
}