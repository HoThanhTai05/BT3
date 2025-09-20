package Class;

import java.util.Scanner;

public class TapChi extends TaiLieu {
    // thuoc tinh
    private int soPhatHanh140;
    private int thangPhatHanh140;

    // phuong thuc
    // ham khoi tao khong doi so
    public TapChi() {

    }

    // ham khoi tao co doi so
    public TapChi(String maTaiLieu140, String tenNXB140, int soBanPhatHanh140, int soPhatHanh140, int thangPhatHanh140) {
        super(maTaiLieu140, tenNXB140, soBanPhatHanh140);
        this.soPhatHanh140 = soPhatHanh140;
        this.thangPhatHanh140 = thangPhatHanh140;
    }

    // ham nhap
    public void nhapThongTin140(Scanner sc140) {
        super.nhapThongTin140(sc140);
        System.out.print("\tNhap so phat hanh: ");
        soPhatHanh140 = sc140.nextInt();
        System.out.print("\tNhap thang phat hanh: ");
        thangPhatHanh140 = sc140.nextInt();
        sc140.nextLine();
    }

    // ham hien thi
    public void hienThiThongTin140() {
        super.hienThiThongTin140();
        System.out.println("\tSo phat hanh: " + soPhatHanh140);
        System.out.println("\tThang phat hanh: " + thangPhatHanh140);
    }
}
