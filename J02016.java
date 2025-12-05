import java.util.*;

public class J02016 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            long[] a = new long[n];
            for(int i = 0; i < n; i++){//doc mang va binh phuong gia tri
                long x = sc.nextLong();
                a[i] = x * x;
            }
            //sort
            Arrays.sort(a);
            boolean found = false;
            for(int i = n - 1; i >= 2; i--){
            //duyet nguoc vi can ptu lon nhat lam canh huyen` c^2
            //duyet tu n - 1 vi can it nhat 2 ptu phia truoc lam a va b    
                long c_binh = a[i];
                int left = 0;
                int right = i - 1;
                
                while(left < right){
                    if(a[left] + a[right] == c_binh){
                        found = true;
                        break;
                    }
                    else if(a[left] + a[right] < c_binh){
                        left++;//tong nho qua thi tang so be len
                    }
                    else right--; //lon qua thi giam so lon xuong
                }
                if(found) break;
            }
            if(found){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
        sc.close();
    }
}


//a2 + b2 = c2 3 so lien tiep
//xet trong array co ton tai 3 so pytago k
