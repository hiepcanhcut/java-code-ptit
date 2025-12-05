import java.util.*;

public class J03006 {
    public static boolean isPalindrome(String s){
        int l = 0, r = s.length() - 1;
        while(l < r){
            if(s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }

    public static boolean allEvenDigits(String s){
        for(char c : s.toCharArray()){
            if(c != '0' && c != '2' && c != '4' && c != '6' && c != '8') return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String n = sc.nextLine().trim();
            if(isPalindrome(n) && allEvenDigits(n)) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
