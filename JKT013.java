import java.util.*;

public class JKT013 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            solve(n);
        }
    }

    public static void solve(int n){
        Queue<String> q = new LinkedList<>();
        ArrayList<String> res = new ArrayList<>();
        q.add("6");
        q.add("8");
        while(!q.isEmpty()){
            String s = q.poll();
            res.add(s);
            if(s.length() < n){
                q.add(s + "6");
                q.add(s + "8");
            }
        }
        System.out.println(res.size());
        for(int i = res.size() - 1; i >= 0; i--)
            System.out.print(res.get(i) + " ");
        System.out.println();
    }
}
