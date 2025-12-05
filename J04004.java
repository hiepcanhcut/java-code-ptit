import java.util.*;

public class J04004 {
    private long tu, mau;

    public J04004(long tu, long mau){
        this.tu = tu;
        this.mau = mau; 
    }

    public long gcd(long a, long b){
        while(b != 0){
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public J04004 cong(J04004 b){
        long tuMoi = this.tu * b.mau + this.mau * b.tu;
        long mauMoi = this.mau * b.mau;
        long g = gcd(tuMoi, mauMoi);
        return new J04004(tuMoi / g, mauMoi / g);
    }

    public String toString(){
        return tu + "/" + mau;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long tu1 = sc.nextLong();
        long mau1 = sc.nextLong();
        long tu2 = sc.nextLong();
        long mau2 = sc.nextLong();
        J04004 a = new J04004(tu1, mau1);
        J04004 b = new J04004(tu2, mau2);

        System.out.println(a.cong(b));
        sc.close();
    }
}
