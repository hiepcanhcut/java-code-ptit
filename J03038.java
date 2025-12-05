import java.util.*;

public class J03038 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        
        int[] mark = new int[256];
        int cnt = 0;

        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);

            if(mark[c] == 0){
                cnt++;
                mark[c] = 1;
            }
        }

        System.out.println(cnt);
    }
}
