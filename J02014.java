import java.util.*;

public class J02014 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            long[] a = new long[n];
            long total = 0;

            for(int i = 0; i < n; i++){
                a[i] = sc.nextInt();
                total += a[i];//-7 1 5 2 -4 3 0 = 0
            }

            long leftSum = 0;
            int b = -1;

            for(int i = 0; i < n; i++){//i=0,i0=-7,i1=-6,i2=-1,i3=1
                if(leftSum == total - leftSum - a[i]){//ls=0-0--7=7
                    b = i + 1;//ls=0--7-1=6
                    break;//ls=0--6-5=1
                }//ls=0--1-2=-1-> balance point is 2
                leftSum += a[i];
            }

            System.out.println(b);
        }
    }
}

//-7 1 5 = -1 , -4 3 = -1 -> balance point is 2 -> 4th