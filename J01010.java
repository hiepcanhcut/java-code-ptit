import java.util.Scanner;
public class J01010 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            String s = sc.next();
            boolean ok = true;
            for(int i = 0; i < s.length(); i++){
                char c = s.charAt(i);
                if(c != '0' && c != '1' && c != '8' && c != '9'){
                    ok = false;
                    break;
                }
            }
            if(!ok){
                System.out.println("INVALID");
                continue;
            }

            StringBuilder res = new StringBuilder();
            for(int i = 0; i < s.length(); i++){
                char c = s.charAt(i);
                if(c == '1') res.append('1');
                else res.append('0');
            }

            String ans = res.toString().replaceFirst("^0+", "");
            if(ans.isEmpty()) System.out.println("INVALID");
            else System.out.println(ans);
        }    
    }
}
