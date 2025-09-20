package Class;

import java.util.Scanner;

public class Sach extends TaiLieu {
    // thuoc tinh
    private String tacGia140;
    private int soTrang140;

    // phuong thuc
    // ham khoi tao khong doi so
    public Sach() {

    }

    // ham khoi tao co doi so
    public Sach(String maTaiLieu140, String tenNXB140, int soBanPhatHanh140, String tacGia140, int soTrang140) {
        super(maTaiLieu140, tenNXB140, soBanPhatHanh140);
        this.tacGia140 = tacGia140;
        this.soTrang140 = soTrang140;
    }

    // ham nhap
    public void nhapThongTin140(Scanner sc140) {
        super.nhapThongTin140(sc140);
        System.out.print("\tNhap tac gia: ");
        tacGia140 = sc140.nextLine();
        System.out.print("\tNhap so trang: ");
        soTrang140 = sc140.nextInt();
        sc140.nextLine();
    }

    // ham hien thi
    public void hienThiThongTin140() {
        super.hienThiThongTin140();
        System.out.println("\tTac gia: " + tacGia140);
        System.out.println("\tSo trang: " + soTrang140);
    }
}
