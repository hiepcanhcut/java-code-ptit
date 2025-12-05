import java.util.Scanner;
public class J01026 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            long n = sc.nextInt();
            if(isPerfectSquare(n)){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
    public static boolean isPerfectSquare(long n){
        if(n < 0) return false;
        long k = (long)Math.sqrt(n);
        return k * k == n;
    }
}
