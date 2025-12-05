import java.util.*;

public class J03040 {
    public static boolean tangChat(String s){
        for(int i = 0; i < 4; i++){
            if(s.charAt(i) >= s.charAt(i + 1)){
                return false;
            }
        }
        return true;
    }

    public static boolean bangNhau(String s){
        for(int i = 0; i < 4; i++){
            if(s.charAt(i) != s.charAt(i + 1)){
                return false;
            }
        }
        return true;
    }

    public static boolean baDauHaiCuoi(String s){
        boolean baDau = (s.charAt(0) == s.charAt(1)) && (s.charAt(1) == s.charAt(2));
        boolean haiCuoi = (s.charAt(3) == s.charAt(4));
        return baDau && haiCuoi;
    }

    public static boolean soLocPhat(String s){
        for(int i = 0; i < 4; i++){
            if(s.charAt(i) != '6' && s.charAt(i) != '8'){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- >0){
            String line = sc.nextLine();
            String suffix = line.substring(line.length() - 6);
            String s = suffix.replace(".", "");

            if(tangChat(s) || bangNhau(s) || baDauHaiCuoi(s) || soLocPhat(s)){
                System.out.println("YES");
            }
            else System.out.println("NO");
        }
    }
}
