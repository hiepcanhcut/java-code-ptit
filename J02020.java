import java.util.*;

public class J02020 {
    static int n, k;
    static int[] a = new int[20];
    static int cnt = 0;

    static void backtrack(int i, int start){
        if(i == k){
            for(int j = 0; j < k; j++){
                if(j > 0) System.out.print(" ");
                System.out.print(a[j]);
            }
            System.out.println();
            cnt++;
            return;
        }
        for(int v = start; v <= n - (k - i) + 1; v++){
            a[i] = v;
            backtrack(i + 1, v + 1);
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        backtrack(0, 1);
        System.out.println("Tong cong co " + cnt + " to hop");
    }
}
