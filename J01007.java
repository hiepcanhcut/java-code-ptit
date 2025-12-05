import java.util.Scanner;
public class J01007 {
    public static boolean isFibo(long n){
        if (n == 0 || n == 1) return true;
        long f0 = 0, f1 = 1;
        while (f1 < n){
            long fn = f1 + f0;
            f0 = f1;
            f1 = fn;
        }
        return f1 == n;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            long n = sc.nextLong();
            if(isFibo(n)){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}
