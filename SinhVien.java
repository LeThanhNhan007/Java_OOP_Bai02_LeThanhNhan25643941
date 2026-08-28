package bai02;

import java.util.Scanner;

public class SinhVien {
    
    private final int maSV;
    private String hoTen;
    private float diemLT;
    private float diemTH;


    public SinhVien() {
        this.maSV = 0;
        this.hoTen = "";
        this.diemLT = 0.0f;
        this.diemTH = 0.0f;
    }


    public SinhVien(int maSV, String hoTen, float diemLT, float diemTH) {
        
        if (maSV > 0) {
            this.maSV = maSV;
        } else {
            this.maSV = 0;
        }

        setHoTen(hoTen);
        setDiemLT(diemLT);
        setDiemTH(diemTH);
    }

  
    public int getMaSV() {
        return maSV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        if (hoTen != null && !hoTen.trim().isEmpty()) {
            this.hoTen = hoTen;
        } else {
            this.hoTen = "Chưa xác định";
        }
    }

    public float getDiemLT() {
        return diemLT;
    }

    public void setDiemLT(float diemLT) {
        if (diemLT >= 0.0f && diemLT <= 10.0f) {
            this.diemLT = diemLT;
        } else {
            this.diemLT = 0.0f;
        }
    }

    public float getDiemTH() {
        return diemTH;
    }

    public void setDiemTH(float diemTH) {
        if (diemTH >= 0.0f && diemTH <= 10.0f) {
            this.diemTH = diemTH;
        } else {
            this.diemTH = 0.0f;
        }
    }

  
    public float tinhDiemTB() {
        return (diemLT + diemTH) / 2;
    }

    
    @Override
    public String toString() {
        return String.format("%-10d %-25s %10.2f %10.2f %10.2f", 
                maSV, hoTen, diemLT, diemTH, tinhDiemTB());
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        SinhVien sv1 = new SinhVien(25643041, "Lê Thành Nhân", 8.0f, 7.0f);

        
        SinhVien sv2 = new SinhVien(23452261, "Hồng Aka", 4.0f, 5.0f);

       
        System.out.println("=== NHẬP THÔNG TIN SINH VIÊN 3 BẰNG BÀN PHÍM ===");

        System.out.print("Nhập Mã SV: ");
        int ma3 = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Nhập Họ và Tên: ");
        String ten3 = sc.nextLine();

        System.out.print("Nhập Điểm Lý Thuyết: ");
        float lt3 = sc.nextFloat();

        System.out.print("Nhập Điểm Thực Hành: ");
        float th3 = sc.nextFloat();

       
        SinhVien sv3 = new SinhVien(ma3, ten3, lt3, th3);

       
        System.out.println("\n-------------------------------------------------------------------------");
        System.out.println(String.format("%-10s %-25s %10s %10s %10s", 
                "masv", "hoten", "diemlt", "diemth", "diemtb"));
        System.out.println("-------------------------------------------------------------------------");
        
        System.out.println(sv1);
        System.out.println(sv2);
        System.out.println(sv3);

        sc.close();
    }
}