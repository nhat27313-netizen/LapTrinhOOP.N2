import java.util.Scanner;

public class HCN {
    private int Dai;
    private int Rong;
    public HCN(){
        this.Dai=0;
        this.Rong=0;
    }
    public HCN(int dai,int rong)
    {
        this.Dai=dai;
        this.Rong=rong;
    }
    public void nhap_hcn()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Nhap chieu dai");
        this.Dai=sc.nextInt();
        System.out.println("Nhap chieu rong");
        this.Rong=sc.nextInt();
    }
    public int Dientich()
    {
        return this.Dai*this.Rong;
    }
    public void isSquare()
    {
        if(this.Dai==this.Rong)
        {
            System.out.println("Ban vua nhap hinh vuong");
        }else
        {
            System.out.println("Ban vua nhap hinh chu nhat");
        }
    }
    public static void main(String[] args) {
        HCN p1=new HCN();
        p1.nhap_hcn();
        p1.isSquare();
        System.out.println("Dien tich: "+p1.Dientich());
    }
}