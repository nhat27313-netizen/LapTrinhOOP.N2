import java.util.ArrayList;
import java.util.Scanner;

public class bai2 {
    static ArrayList<Double> ds=new ArrayList<>();
    static Scanner sc=new Scanner(System.in);
    public static void nhap()
    {
        System.out.println("Nhap so luong phan tu ");
        int sl=sc.nextInt();
        for(int i=0;i<sl;i++)
        {
            ds.add(sc.nextDouble());
        }
    }
    public static void xuat()
    {
        System.out.println("Danh sach phan tu: ");
        for(int i=0;i<ds.size();i++)
        {
            System.out.println(ds.get(i));
        }
    }
    public static double Tong()
    {
        double sum=0;
        for(int i=0;i<ds.size();i++)
        {
            sum=sum+ds.get(i);
        }
        return sum;
    }
    public static double Trungbinh()
    {
        return Tong()/ds.size();
    }
    public static void main(String[] args) {
        nhap();
        xuat();
        System.out.println("Tong cua danh sach la; "+Tong());
        System.out.println("Gia tri trung binh cua danh sach la: "+Trungbinh());
    }
}
