import java.util.Scanner;
public class J01013 {
    static int MAX = 2000000;
    static int[] spf = new int[MAX + 1];

    public static void sieve(){
        for(int i = 2; i <= MAX; i++){
            if (spf[i] == 0){
                for(int j = i; j <= MAX; j += i){
                    if (spf[j] == 0) spf[j] = i;
                }
            }
        }
    }

    public static long sum(int x){
        long sum = 0;
        while (x > 1){
            sum += spf[x];
            x /= spf[x];
        }
        return sum;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        sieve();
        
        int n = sc.nextInt();
        long ans = 0;

        for(int i = 0; i < n; i++){
            int x = sc.nextInt();
            ans += sum(x);
        }

        System.out.println(ans);
        sc.close();
    }
}
