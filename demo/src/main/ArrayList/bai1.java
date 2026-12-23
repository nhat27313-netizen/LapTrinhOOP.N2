
import java.util.ArrayList;
import java.util.Scanner;

public class bai1 {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Integer> ds = new ArrayList<>();

    public static void nhap() {
        System.out.println("Nhap so luong phan tu:");
        int sl = sc.nextInt();

        for (int i = 1; i <= sl; i++) {
            System.out.println("So nguyen thu " + i + " la:");
            ds.add(sc.nextInt());
        }
    }

    public static void xuat() {
        System.out.println("Danh sach cac phan tu:");

        for (int i = 0; i < ds.size(); i++) {
            System.out.println(ds.get(i));
        }
    }

    public static void main(String[] args) {
        nhap();
        xuat();

        System.out.println("So luong phan tu la: " + ds.size());

        sc.close();
    }
}
