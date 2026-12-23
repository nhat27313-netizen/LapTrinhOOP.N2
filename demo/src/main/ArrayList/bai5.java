
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bai5 {

    static ArrayList<String> ds = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // 1. Nhap danh sach
    public static void nhap() {
        System.out.println("Nhap so luong sinh vien:");
        int sl = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < sl; i++) {
            System.out.println("Sinh vien thu " + (i + 1)
                    + " co ho va ten la:");
            ds.add(sc.nextLine());
        }
    }

   
    public static void xuat() {
        System.out.println("Danh sach sinh vien:");

        for (int i = 0; i < ds.size(); i++) {
            System.out.println(ds.get(i));
        }
    }

    
    public static void xuatNgauNhien() {
        Collections.shuffle(ds);
        System.out.println("Danh sach ngau nhien:");
        xuat();
    }

  
    public static void sapxepgiam() {
        Collections.sort(ds, Collections.reverseOrder());
        System.out.println("Danh sach giam dan:");
        xuat();
    }

    public static void timVaXoa() {
        sc.nextLine();

        System.out.println("Nhap ho ten sinh vien can xoa:");
        String ten = sc.nextLine();

        if (ds.remove(ten)) {
            System.out.println("Da xoa sinh vien thanh cong!");
        } else {
            System.out.println("Khong tim thay sinh vien!");
        }
    }

    public static void main(String[] args) {

        int luachon;

        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Nhap danh sach");
            System.out.println("2. Xuat danh sach vua nhap");
            System.out.println("3. Xuat danh sach ngau nhien");
            System.out.println("4. Sap xep giam dan va xuat danh sach");
            System.out.println("5. Tim va xoa ho ten");
            System.out.println("6. Ket thuc");
            System.out.println("==========================");

            System.out.println("Moi ban lua chon:");
            luachon = sc.nextInt();

            switch (luachon) {

                case 1:
                    nhap();
                    break;

                case 2:
                    xuat();
                    break;

                case 3:
                    xuatNgauNhien();
                    break;

                case 4:
                    sapxepgiam();
                    break;

                case 5:
                    timVaXoa();
                    break;

                case 6:
                    System.out.println("Ket thuc chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }

        } while (luachon != 6);

        sc.close();
    }
}
