import java.util.*;

public class J03025 {
    public static boolean check(String s){
        int len = s.length();
        int cntDiff = 0;

        for(int i = 0; i < len/2; i++){
            if(s.charAt(i) != s.charAt(len - 1 - i)){
                cntDiff++;
            }
        }

        if(cntDiff == 1){
            return true;
        }

        if(cntDiff == 0){
            return len % 2 != 0;
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            if(check(s)){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}
