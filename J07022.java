import java.util.*;
import java.io.*;

public class J07022 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        ArrayList<String> list = new ArrayList<>();
        while(sc.hasNextLine()){
            String s = sc.next();
            try{
                Integer.parseInt(s);
            } catch (NumberFormatException e){
                list.add(s);
            }
        }
        Collections.sort(list);
        for(String s : list){
            System.out.print(s + " ");
        }
        sc.close();
    }
}
