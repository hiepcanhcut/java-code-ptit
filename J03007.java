import java.util.*;

public class J03007 {
    public static boolean isPalindrome(String s){
        int l = 0, r = s.length() - 1;
        while(l < r){
            if(s.charAt(l) != s.charAt(r))
                return false;
            l++;
            r--;
        }
        return true;
    }

    public static boolean startAndEndWith8(String s){
        return s.charAt(0) == '8' && s.charAt(s.length() - 1) == '8';
    }

    public static boolean sumDivisibleBy10(String s){
        int sum = 0;
        for(char c : s.toCharArray()){
            sum += c - '0';
        }
        return sum % 10 == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String n = sc.nextLine().trim();
            if(isPalindrome(n) && startAndEndWith8(n) && sumDivisibleBy10(n)) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
