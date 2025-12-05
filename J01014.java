import java.util.Scanner;
public class J01014 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            long n = sc.nextLong();
            System.out.println(maxPrimeFactor(n));
        }    
    }
    public static long maxPrimeFactor(long n){
        long res = -1;
        while(n % 2 == 0){
            res = 2;
            n /= 2;
        }

        for(long i = 3; i * i <= n; i += 2){//-> i = 5
            while(n % i == 0){//315 % 3 -> 105 % 3 -> 35 dừng-> 35 % 5
                res = i;//res = 3 -> res = 5
                n /= i;//n = 105 -> n = 35 -> n = 7
            }
        }

        if (n > 2) res = n;
        return res;
    }
}
