import java.util.*;

public class J01021 {

    static long power(long a, long b, long mod){
        long res = 1;
        a %= mod;

        while(b > 0){
            if ((b & 1) == 1)
                res = (res * a) % mod;
            a = (a * a) % mod;
            b >>= 1;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long mod = 1000000007L;

        while (true) {
            long a = sc.nextLong();
            long b = sc.nextLong();

            if (a == 0 && b == 0)
                break;

            System.out.println(power(a, b, mod));
        }
    }
}
