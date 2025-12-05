import java.io.*;
import java.util.*;

public class J07007 {
    public static void main(String[] args) throws IOException{
        Scanner sc = new Scanner(new File("VANBAN.in"));
        TreeSet<String> wordSet = new TreeSet<>();
        while(sc.hasNext()){
            String word = sc.next();
            wordSet.add(word.toLowerCase());
        }
        for(String s : wordSet){
            System.out.println(s);
        }
        sc.close();
    }
}
