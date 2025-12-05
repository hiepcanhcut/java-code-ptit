import java.util.*;

public class J03024 {
    public static String ktSoUuThe(String s){
        if(s.isEmpty()){
            return "INVALID";
        }
        if(s.charAt(0) == '0' && s.length() > 1){
            return "INVALID";
        }
        int oddCnt = 0;
        int evenCnt = 0;

        for(char c : s.toCharArray()){
            if(!Character.isDigit(c)){
                return "INVALID";
            }

            int digit = c - '0';

            if(digit % 2 == 0) evenCnt++;
            else oddCnt++;
            }

        int n = s.length();
        if(n % 2 == 0){
            if(evenCnt > oddCnt){
                return "YES";
            }
        }
        else{
            if(evenCnt < oddCnt){
                return "YES";
            }
        }

        return "NO";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String line = sc.nextLine();
            System.out.println(ktSoUuThe(line));
        }
    }
}
