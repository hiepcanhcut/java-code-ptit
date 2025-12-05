import java.util.*;

public class J02026 {
    static int n, k; 
    static int[] a;
    static ArrayList<Integer> curList;
    static ArrayList<String> res;

    public static void Try(int start){
        if(curList.size() == k){
            StringBuilder sb = new StringBuilder();
            for(int num : curList){
                sb.append(num).append(" ");
            }
            res.add(sb.toString().trim());
            return;
        }

        for(int i = start; i < n; i++){
            if(curList.isEmpty() || a[i] > curList.get(curList.size() - 1)){
                curList.add(a[i]);
                Try(i + 1);
                curList.remove(curList.size() - 1);
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            n = sc.nextInt();
            k = sc.nextInt();
            a = new int[n];
            for(int i = 0; i < n; i++){
                a[i] = sc.nextInt();
            }
            curList = new ArrayList<>();
            res = new ArrayList<>();

            Arrays.sort(a);
            Try(0);

            for(String s : res){
                System.out.println(s);
            }
        }
        sc.close();
    }
}
