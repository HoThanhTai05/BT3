package Testing;

import java.util.Scanner;
import Class.QuanLySach;

public class Test {

    public static void main(String[] args) {
        Scanner sc_140 = new Scanner(System.in);

        QuanLySach qls_140 = new QuanLySach();

        // Gọi hàm mới có hậu tố 140
        qls_140.nhapDanhSachTL140(sc_140);

        System.out.print("\n\nNhap vao loai tai lieu can tim: ");
        String loai_140 = sc_140.nextLine();
        qls_140.timLoaiTL140(loai_140);

        System.out.print("\n\nNhap vao ma tai lieu can tim: ");
        String maTL_140 = sc_140.nextLine();
        qls_140.timMaTL140(maTL_140);

        sc_140.close();
    }
}
