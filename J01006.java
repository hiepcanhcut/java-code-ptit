import java.util.Scanner;
public class J01006 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();

            long f0 = 0, f1 = 1, fn = 0;
            if (n == 0) fn = 0;
            else if (n == 1) fn = 1;
            else{
                for (int i = 2; i <= n; i++){
                    fn = f0 + f1;
                    f0 = f1;
                    f1 = fn;
                }
            }
            System.out.println(fn);
        }
    }
}
