import java.util.*;
import java.io.*;

public class J07021 {
    public static void main(String[] args) throws FileNotFoundException{
        Scanner sc = new Scanner(new File("DATA.in"));
        while(sc.hasNextLine()){
            String line = sc.nextLine().trim();//trim de cat khoang trang
            if(line.equals("END")) break;
            if(line.length() == 0) continue;
            String[] words = line.split("\\s+");
            //sd regex \\s+ de xu ly dau cach
            StringBuilder res = new StringBuilder();
            for(String word : words){
                res.append(Character.toUpperCase(word.charAt(0)));
                res.append(word.substring(1).toLowerCase());
                res.append(" ");
            }
            System.out.println(res.toString().trim());
        }
        sc.close();
    }
}
