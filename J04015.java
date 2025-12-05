import java.util.*;

public class J04015{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String maNgach = sc.nextLine();
        String hoTen = sc.nextLine();
        long luongcb = sc.nextLong();

        String chucVu = maNgach.substring(0, 2);
        int bacluong = Integer.parseInt(maNgach.substring(2));

        long phuCap = 0;
        switch(chucVu){
            case "HT": phuCap = 2000000; break;
            case "HP": phuCap = 900000; break;
            case "GV": phuCap = 500000; break;
        }

        long thuNhap = luongcb * bacluong + phuCap;

        System.out.printf("%s %s %d %d %d\n", maNgach, hoTen, bacluong, phuCap, thuNhap);
        sc.close();
    }
}