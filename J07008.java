import java.io.*;
import java.util.*;

public class J07008 {
    public static boolean checkTangDan(ArrayList<Integer> list){
        for(int i = 0; i < list.size() - 1; i++){
            if(list.get(i) >= list.get(i + 1)){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) throws IOException{
        Scanner sc = new Scanner(new File("DAYSO.in"));
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
        }
        int[] b = new int[n];
        ArrayList<String> res = new ArrayList<>();
        while(true){
            ArrayList<Integer> ch = new ArrayList<>();
            for(int i = 0; i < n; i++){
                if(b[i] == 1){
                    ch.add(a[i]);
                }
            }
            if(ch.size() > 1 && checkTangDan(ch)){
                StringBuilder s = new StringBuilder();
                for(int num : ch) 
                    s.append(num).append(" ");
                res.add(s.toString().trim());
            }
            int i = n - 1;
            while(i >= 0 && b[i] == 1){
                b[i] = 0;
                i--;
            }
            if(i < 0) break;
            b[i] = 1;
        }
        Collections.sort(res);
        for(String s : res){
            System.out.println(s);
        }
        sc.close();
    }
}
