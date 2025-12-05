import java.io.*;
import java.util.*;

public class J07058 implements Comparable<J07058> {
    public String maMon, tenMon, hinhThucThi;

    public J07058(String maMon, String tenMon, String hinhThucThi){
        this.maMon = maMon;
        this.tenMon = tenMon;
        this.hinhThucThi = hinhThucThi;
    }

    @Override
    public int compareTo(J07058 other){
        return this.maMon.compareTo(other.maMon);
    }

    @Override
    public String toString() {
        return maMon + " " + tenMon + " " + hinhThucThi;
    }

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("MONHOC.in")); 

        int n = Integer.parseInt(sc.nextLine().trim());
        List<J07058> dsMonHoc = new ArrayList<>();

        for(int i = 0; i < n; i++){
            String maMon = sc.nextLine().trim();
            String tenMon = sc.nextLine().trim();
            String hinhThucThi = sc.nextLine().trim();
            dsMonHoc.add(new J07058(maMon, tenMon, hinhThucThi));
        }

        Collections.sort(dsMonHoc);

        for(J07058 mh : dsMonHoc){
            System.out.println(mh);
        }

        sc.close();
    }
}
