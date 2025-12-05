import java.io.*;
import java.util.*;

public class J07015 {
    public static boolean isPrime(int n){
        if(n < 2) return false;
        if (n == 2 || n == 3)
            return true;
        if (n % 2 == 0 || n % 3 == 0)
            return false;
        int sqr = (int) Math.sqrt(n);
        for (int i = 5; i <= sqr; i += 6)
            if (n % i == 0 || n % (i + 2) == 0)
                return false;
        return true;
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException{
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("SONGUYEN.in"));
        ArrayList<Integer> list = (ArrayList<Integer>) ois.readObject();
        ois.close();
        int[] f = new int[10005];

        for(Integer n : list){
            if(isPrime(n)){
                f[n]++;
            }
        }

        for(int i = 2; i < 10000; i++){
            if(f[i] > 0){
                System.out.println(i + " " + f[i]);
            }
        }
    }
}


// chet nao vcl