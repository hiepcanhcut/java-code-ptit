import java.util.*;

public class J03009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s1 = sc.nextLine().trim();
            String s2 = sc.nextLine().trim();

            String[] words1 = s1.split("\\s+");
            String[] words2 = s2.split("\\s+");

            Set<String> set2 = new HashSet<>(Arrays.asList(words2));
            Set<String> resSet = new TreeSet<>();

            for(String word : words1){
                if(!set2.contains(word)){
                    resSet.add(word);
                }
            }

            for(String word : resSet){
                System.out.print(word + " ");
            }
            System.out.println();
        }
    }
}
