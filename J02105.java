import java.util.*;

public class J02105 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] a = new int[n][n];
 
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                a[i][j] = sc.nextInt();
            }
        }

        for(int i = 0; i < n; i++){
            StringBuilder sb = new StringBuilder();
            sb.append("List(").append(i + 1).append(") = ");
            boolean first = true;
            for(int j = 0; j < n; j++){
                if(a[i][j] == 1){
                    if(!first) sb.append(" ");
                    sb.append(j + 1);
                    first = false;
                }
            }
            System.out.println(sb.toString());
        }
    }
}
