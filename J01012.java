import java.util.Scanner;

public class J01012 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            long n = sc.nextLong();
            int cnt = 0;
            for (long i = 1; i * i <= n; i++) {
                if (n % i == 0) {
                    if (i % 2 == 0) cnt++;
                    long j = n / i;
                    if (j != i && j % 2 == 0) cnt++;
                }
            }
            System.out.println(cnt);
        }
        sc.close();
    }
}
