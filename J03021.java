import java.util.*;

public class J03021 {
    static boolean isPalindrome(String s){
        int l = 0, r = s.length() - 1;
        while(l < r){
            if(s.charAt(l) != s.charAt(r))
                return false;
            l++;
            r--;
        }
        return true;
    }

    static char abc(char c){
        if("ABC".indexOf(c) >= 0) return '2';
        if("DEF".indexOf(c) >= 0) return '3';
        if ("GHI".indexOf(c) >= 0) return '4';
        if ("JKL".indexOf(c) >= 0) return '5';
        if ("MNO".indexOf(c) >= 0) return '6';
        if ("PQRS".indexOf(c) >= 0) return '7';
        if ("TUV".indexOf(c) >= 0) return '8';
        if ("WXYZ".indexOf(c) >= 0) return '9';
        return '0';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String line = sc.nextLine();
            String upperLine = line.toUpperCase();
            StringBuilder digitString = new StringBuilder();
            for(int i = 0; i < upperLine.length(); i++){
                digitString.append(abc(upperLine.charAt(i)));
            }
            if(isPalindrome(digitString.toString())){
                System.out.println("YES");
            }
            else System.out.println("NO");
        }
    }
}
