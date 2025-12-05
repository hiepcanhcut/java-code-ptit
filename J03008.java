import java.util.*;

public class J03008{
    public static boolean isPrime(String s){
        for(char c : s.toCharArray()){
            if(c != '2' && c != '3' && c != '5' && c != '7'){
                return false;
            }
        }
        return true;
    }

    public static boolean isPalindrome(String s){
        int l = 0, r = s.length() - 1;
        while(l < r){
            if(s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String n = sc.nextLine().trim();
            if(isPrime(n) && isPalindrome(n)){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }    
    }
}