import java.util.*;

public class J02103 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int tc = 1;

        while(t-- > 0){
            int n = sc.nextInt();
            int m = sc.nextInt();
            int[][] a = new int[n][m];
            
            for(int i = 0; i < n; i++){
                for(int j = 0; j < m; j++){
                    a[i][j] = sc.nextInt();
                }
            }

            int[][] b = new int[n][n];

            for(int i = 0; i < n; i++){
                for(int j = 0; j < n; j++){
                    int sum = 0;
                    for(int k = 0; k < m; k++){
                        sum += a[i][k] * a[j][k];
                    }
                    b[i][j] = sum;
                }
            }

            System.out.println("Test " + tc++ + ":");
            for(int i = 0; i < n; i++){
                for(int j = 0; j < n; j++){
                    System.out.print(b[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}
