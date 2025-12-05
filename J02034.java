import java.util.*;

public class J02034 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];

        for(int i = 0; i < n; i++) a[i] = sc.nextInt();

        int max = a[n - 1];
        boolean missing = false;

        for(int i = 1; i <= max; i++){
            if(Arrays.binarySearch(a, i) < 0){
                System.out.println(i);
                missing = true;
            }
        }

        if(!missing) System.out.println("Excellent!");
    }
}
