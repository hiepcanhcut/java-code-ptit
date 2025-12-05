import java.util.*;

public class J03004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String name = sc.nextLine();

            name = name.trim().replaceAll("\\s+", " ");

            String[] words = name.split(" ");
            StringBuilder sb = new StringBuilder();

            for(String word : words){
                if(word.length() > 0){
                    sb.append(Character.toUpperCase(word.charAt(0)));
                    if(word.length() > 1){
                        sb.append(word.substring(1).toLowerCase());
                    }
                    sb.append(" ");
                }
            }

            System.out.println(sb.toString().trim());
        }
        
        sc.close();
    }
}
