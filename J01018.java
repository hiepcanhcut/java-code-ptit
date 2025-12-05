import java.util.Scanner;
public class J01018 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            String s = sc.next();
            int sum = 0;
            boolean ok = true;

            for(int i = 0; i < s.length(); i++){
                sum += s.charAt(i) - '0';
                if (i < s.length() - 1){
                    int d1 = s.charAt(i) - '0';
                    int d2 = s.charAt(i + 1) - '0';
                    if(Math.abs(d1 - d2) != 2){
                        ok = false;
                        break;
                    }
                }
            }

            if (ok && sum % 10 == 0) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
