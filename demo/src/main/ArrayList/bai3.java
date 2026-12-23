import java.util.ArrayList;
import java.util.Scanner;

public class bai3 {
    static ArrayList<String> ds=new ArrayList<>();
    static Scanner sc=new Scanner(System.in);
    public static void nhap()
    {
        System.out.println("Nhap so luong sinh vien can them");
        int sl=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<sl;i++)
        {
            System.out.println("Ho ten sinh vien thu "+(i+1));
            ds.add(sc.nextLine());
        }
    }
    public static void xuat()
    {
        System.out.println("Toan bo danh sach sinh vien: ");
        for(int i=0;i<ds.size();i++)
        {
            System.out.println(ds.get(i));
        }
    }

    public static void main(String[] args) {
        nhap();
        xuat();
        System.out.println("Tong so sinh vien trong danh sach la: "+ds.size());
    }
}
