import java.util.*;

public class J04022 {
    static class WordSet{
        public TreeSet<String> set;
        public WordSet(String s){
            set = new TreeSet<>();
            String[] words = s.split("\\s+");
            for(String word : words){
                if(!word.isEmpty()){
                    set.add(word.toLowerCase());
                }
            }
        }

        //union
        public String union(WordSet other){
            TreeSet<String> unionSet = new TreeSet<>(this.set);
            unionSet.addAll(other.set);
            return String.join(" ", unionSet);
        }

        //intersection
        public String intersection(WordSet other){
            TreeSet<String> intersectionSet = new TreeSet<>(this.set);
            intersectionSet.retainAll(other.set);
            return String.join(" ", intersectionSet);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        WordSet ws1 = new WordSet(s1);
        WordSet ws2 = new WordSet(s2);

        System.out.println(ws1.union(ws2));
        System.out.println(ws1.intersection(ws2));

        sc.close();
    }
}
