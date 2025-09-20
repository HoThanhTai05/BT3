package Class;

import java.util.Scanner;

public class Bao extends TaiLieu {
    // thuoc tinh
    private String ngayPhatHanh140;

    // phuong thuc
    // ham khoi tao khong doi so
    public Bao() {

    }

    // ham khoi tao co doi so
    public Bao(String maTaiLieu140, String tenNXB140, int soBanPhatHanh140, String ngayPhatHanh140) {
        super(maTaiLieu140, tenNXB140, soBanPhatHanh140);
        this.ngayPhatHanh140 = ngayPhatHanh140;
    }

    // ham nhap
    public void nhapThongTin140(Scanner sc140) {
        super.nhapThongTin(sc140);
        System.out.print("\tNhap ngay phat hanh: ");
        ngayPhatHanh140 = sc140.nextLine();
    }

    // ham hien thi
    public void hienThiThongTin140() {
        super.hienThiThongTin();
        System.out.println("\tNgay phat hanh: " + ngayPhatHanh140);
    }
}
