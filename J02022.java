import java.util.*;

public class J02022 {
    static int n;
    static int[] perm;
    static boolean[] used;
    static StringBuilder out;

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t;
        if(!sc.hasNextInt()) return;
        t = sc.nextInt();
        out = new StringBuilder();
        for(int tc = 0; tc < t; tc++){
            n = sc.nextInt();
            perm = new int[n];
            used = new boolean[n + 1];
            dfs(0);
            out.append("\n");
        }
        System.out.print(out.toString());
    }

    static void dfs(int pos){
        if(pos == n){
            for(int i = 0; i < n; i++) out.append(perm[i]);
            out.append("\n");
            return;
        }
        for(int d = 1; d <= n; d++){
            if(!used[d]){
                if(pos > 0 && Math.abs(perm[pos - 1] - d) == 1) continue;
                used[d] = true;
                perm[pos] = d;
                dfs(pos + 1);
                used[d] = false;
            }
        }
    }
}
