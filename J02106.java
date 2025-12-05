import java.util.*;

public class J02106 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] a = new int[n][n];
        int cnt = 0;

        for(int i = 0; i < n; i++){
            int ones = 0;
            for(int j = 0; j < 3; j++){
                int x = sc.nextInt();
                if(x == 1) ones++;
            }
            if(ones > 1) cnt++;
        }

        System.out.println(cnt);
    }
}
