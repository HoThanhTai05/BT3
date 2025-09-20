package Class;

import java.util.Scanner;

public class TaiLieu {
    // thuoc tinh
    private String maTaiLieu140;
    private String tenNXB140;
    private int soBanPhatHanh140;

    // phuong thuc
    // ham khoi tao khong doi so
    public TaiLieu() {

    }

    // ham khoi tao co doi so
    public TaiLieu(String maTaiLieu140, String tenNXB140, int soBanPhatHanh140) {
        this.maTaiLieu140 = maTaiLieu140;
        this.tenNXB140 = tenNXB140;
        this.soBanPhatHanh140 = soBanPhatHanh140;
    }

    // nhap
    public void nhapThongTin140(Scanner sc140) {
        System.out.print("\tNhap ma tai lieu: ");
        maTaiLieu140 = sc140.nextLine();
        System.out.print("\tNhap ten nha xuat ban: ");
        tenNXB140 = sc140.nextLine();
        System.out.print("\tNhap so ban phat hanh: ");
        soBanPhatHanh140 = sc140.nextInt();
        sc140.nextLine();
    }

    // hien thi
    public void hienThiThongTin140() {
        System.out.println("\tMa tai lieu: " + maTaiLieu140);
        System.out.println("\tTen nha xuat ban: " + tenNXB140);
        System.out.println("\tSo ban phat hanh: " + soBanPhatHanh140);
    }

    // ham lay ra ma tai lieu
    public String getMaTaiLieu140() {
        return maTaiLieu140;
    }

	public void hienThiThongTin() {
		// TODO Auto-generated method stub
		
	}

	public void nhapThongTin(Scanner sc140) {
		// TODO Auto-generated method stub
		
	}
}
