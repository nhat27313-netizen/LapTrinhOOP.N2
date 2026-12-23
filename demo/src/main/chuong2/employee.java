import java.util.Scanner;

public class employee {
    String hoten;
    int cccd;
    public employee(){
        this.hoten="null";
        this.cccd=0;
    }
    public employee(String hoten,int cccd)
    {
        this.hoten=hoten;
        this.cccd=cccd;
    }
    public void nhap()
{
    System.out.println("Nhap ho ten");
    Scanner sc=new Scanner(System.in);
    this.hoten=sc.nextLine();
    System.out.println("Nhap so can cuoc cong dan");
    this.cccd=sc.nextInt();
}
    public void xuat()
    {
        System.out.println("Ho ten: "+this.hoten+" cccd: "+this.cccd);
    }
    public static void main(String[] args) {
        employee p1=new employee();
        p1.xuat();
        employee p2=new  employee("Nguyen Van Nhat",221);
        p2.xuat();
        employee p3=new employee();
        p3.nhap();;
        p3.xuat();
    }
}