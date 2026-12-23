import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bai4 {
   static  ArrayList<Integer> ds=new ArrayList<>();
   static Scanner sc=new Scanner(System.in);
    public static void nhap()
    {
        System.out.println("Nhap so luong phan tu");
        int sl=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<sl;i++)
        {
            ds.add(sc.nextInt());
        }
    }
    public static void sapxeptang()
    {
        Collections.sort(ds);
    }
    public static void sapxepgiam()
    {
        Collections.reverse(ds);
    }
    public static void xuat()
    {
        System.out.println("Danh sach phan tu: ");
        for(int i=0;i<ds.size();i++)
        {
            System.out.println(ds.get(i));
        }
    }
    public static void main(String[] args) {
        nhap();
        System.out.println("Danh sach tang: ");
        sapxeptang();
        xuat();
        System.out.println("Danh sach giam: ");
        sapxepgiam();
        xuat();
    }
}
