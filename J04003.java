import java.util.*;

public class J04003 {
    public static long UCLN(long a, long b){
        a = Math.abs(a);
        b = Math.abs(b);

        while(b != 0){
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    public static void toiGian(long tu, long mau){
        long ucln = UCLN(tu, mau);

        long newTu = tu / ucln;
        long newMau = mau / ucln;

        if(newMau < 0){
            newTu = -newTu;
            newMau = -newMau;
        }

        System.out.println(newTu + "/" + newMau);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long tu = sc.nextLong();
        long mau = sc.nextLong();

        toiGian(tu, mau);
    }
}
