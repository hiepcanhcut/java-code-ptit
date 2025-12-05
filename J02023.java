import java.util.*;

public class J02023 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int s = sc.nextInt();

        if(s == 0){
            if(n == 1){
                System.out.println("0 0");
            }
            else System.out.println("-1 -1");
            return;
        }
        //gio 20 chu so thi lam ntn/......
        if(s > 9 * n){
            System.out.println("-1 -1");
            return;
        }

        int[] beNhat = new int[n];
        int tmp = s - 1;
        for(int i = n - 1; i > 0; i--){
            if(tmp >= 9){
                beNhat[i] = 9;
                tmp -= 9;
            }
            else{
                beNhat[i] = tmp;
                tmp = 0;
            }
        }
        beNhat[0] = tmp + 1;
        for(int x : beNhat) System.out.print(x);
        System.out.print(" ");

        int[] lonNhat = new int[n];
        tmp = s;
        for(int i = 0; i < n; i++){
            if(tmp >= 9){
                lonNhat[i] = 9;
                tmp -= 9;
            }
            else{
                lonNhat[i] = tmp;
                tmp = 0;
            }
        }
        for(int x : lonNhat) System.out.print(x);
    }
}

//k ton tai so co nhieu hon 1 chu so ma tong = 0
//3 20 s = 20, output ra 299 992 la cdj v troi????