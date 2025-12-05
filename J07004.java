import java.io.*;
import java.util.*;

public class J07004 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int[] d = new int[1000];
        while(sc.hasNextInt()){
            int n = sc.nextInt();
            d[n]++;
        }
        for(int i = 0; i < 1000; i++){
            if(d[i] > 0){
                System.out.println(i + " " + d[i]);
            }
        }
        sc.close();
    }
}
