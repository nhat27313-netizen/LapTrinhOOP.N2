public class Toado {

    int x;
    int y;

    public Toado() {
        this.x = 0;
        this.y = 0;
    }

    public Toado(int a, int b) {
        this.x = a;
        this.y = b;
    }

    public void ganToado(int a,int b)
    {
        this.x=a;
        this.y=b;
    }
    public void diChuyen(int dx, int dy) {
        this.x = this.x + dx;
        this.y = this.y + dy;
    }
void hienthi()
{
    System.out.print("Toa do: ");
    System.out.print("(x,y)= "+"("+this.x+","+this.y+")");
}
public static void main(String[] args) {
    Toado p1=new Toado();
    p1.hienthi();
    p1.ganToado(3,5);
    p1.hienthi();
    p1.diChuyen(2, 5);
    p1.hienthi();
    System.out.println();
}
}