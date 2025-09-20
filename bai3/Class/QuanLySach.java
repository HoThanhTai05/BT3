package Class;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySach {
    // thuoc tinh
    private ArrayList<TaiLieu> dstl140;

    // phuong thuc
    // ham khoi tao
    public QuanLySach() {
        dstl140 = new ArrayList<TaiLieu>(10);
    }

    // them moi 1 tai lieu
    public void themTaiLieu140(TaiLieu tl140) {
        dstl140.add(tl140);
    }

    // nhap danh sach tai lieu
    public void nhapDanhSachTL140(Scanner sc140) {
        int chon140;
        String stop140;
        TaiLieu tl140;

        do {
            System.out.print("Chon loai tai lieu (1-Sach; 2-TapChi; 3-Bao): ");
            chon140 = sc140.nextInt();
            sc140.nextLine();

            switch (chon140) {
                case 1:
                    tl140 = new Sach();
                    break;
                case 2:
                    tl140 = new TapChi();
                    break;
                case 3:
                    tl140 = new Bao();
                    break;
                default:
                    tl140 = new Sach();
                    break;
            }

            tl140.nhapThongTin140(sc140);
            themTaiLieu140(tl140);

            System.out.print("\nBan co muon nhap vao nua hay khong (c/k): ");
            stop140 = sc140.nextLine();
        } while (stop140.equals("c"));
    }

    // tim kiem theo ma tai lieu
    public void timMaTL140(String maTL140) {
        for (TaiLieu tl140 : dstl140) {
            if (maTL140.equals(tl140.getMaTaiLieu140())) {
                tl140.hienThiThongTin140();
            }
        }
    }

    // tim kiem theo loai tai lieu
    public void timLoaiTL140(String loai140) {
        for (TaiLieu tl140 : dstl140) {
            if (loai140.equals("Sach") && (tl140 instanceof Sach)) {
                tl140.hienThiThongTin140();
            } else if (loai140.equals("TapChi") && (tl140 instanceof TapChi)) {
                tl140.hienThiThongTin140();
            } else if (loai140.equals("Bao") && (tl140 instanceof Bao)) {
                tl140.hienThiThongTin140();
            }
        }
    }
}
