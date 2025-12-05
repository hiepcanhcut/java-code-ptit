import java.util.*;

public class J03005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        while(n-- > 0){
            String line = sc.nextLine().trim();
            String[] words = line.split("\\s+");
            String ho = words[0].toUpperCase();
            
            StringBuilder fullName = new StringBuilder();
            for(int i = 1; i < words.length; i++){
                String word = words[i].toLowerCase();
                word = Character.toUpperCase(word.charAt(0)) + word.substring(1);
                fullName.append(word);
                if(i != words.length - 1) fullName.append(" ");
            }

            System.out.println(fullName.toString() + ", " + ho);
        }
    }
}
