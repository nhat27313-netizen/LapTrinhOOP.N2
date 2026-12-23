import java.util.Scanner;
public class Student {
     double diemToan;
     double diemHoa;
     String Hoten;
     public Student(){
        this.diemHoa=0;
        this.diemToan=0;
        this.Hoten="";
     }
     public Student(String Hoten,double diemToan,double diemHoa)
     {
        this.diemHoa=diemHoa;
        this.diemToan=diemToan;
        this.Hoten=Hoten;
     }
     public double DiemTB()
     {
        return (this.diemHoa+this.diemToan)/2;
     }
     public void xuat()
     {
        System.out.println("Ho ten: "+this.Hoten);
        System.out.println("Diem hoa: "+this.diemHoa);
        System.out.println("Diem toan: "+this.diemToan);
        System.out.println("Diem trung binh: "+DiemTB());
     }
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String HoTen;
        double diemToan,diemHoa;
        System.out.println("Nhap ho va ten: ");
        HoTen=sc.nextLine();
        System.out.println("Nhap diem hoa");
        diemHoa=sc.nextDouble();
        System.out.println("Nhap diem toan");
        diemToan=sc.nextDouble();
        Student p1=new Student(HoTen,diemToan,diemHoa);
        p1.DiemTB();
        p1.xuat(); 
     }
}