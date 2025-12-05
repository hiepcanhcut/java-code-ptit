import java.util.*;

public class J02009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] a = new int[n][2];//luu tg den, tg checkin
        for(int i = 0; i < n; i++){
            a[i][0] = sc.nextInt();
            a[i][1] = sc.nextInt();
        }
        Arrays.sort(a, new Comparator<int[]>(){
            @Override
            public int compare(int[] nguoi1, int[] nguoi2){
                return nguoi1[0] - nguoi2[0]; //tang dan
            }
        }); // dm ngu vcl
        long curTime = 0;
        for(int i = 0; i < n; i++){
            if(curTime < a[i][0]){
                curTime = a[i][0];
            }
            curTime = curTime + a[i][1];
        }
        System.out.println(curTime);
    }
}

//tạo list ds khách hàng vs t và d
//sắp xếp input trước
//khách 1: t = 2 1-> 3
//khách 2: t = 5 7-> 12
//khách 3: t = 8 3-> 12 giờ đang làm cho khách 2-> 15