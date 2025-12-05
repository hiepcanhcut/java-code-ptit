import java.io.*;
import java.util.*;

public class J07034 {
    static class MonHoc implements Comparable<MonHoc>{
        public String ma;
        public String ten;
        public int tinChi;

        public MonHoc(String ma, String ten, int tinChi){
            this.ma = ma;
            this.ten = ten;
            this.tinChi = tinChi;
        }

        @Override
        public String toString(){
            return ma + " " + ten + " " + tinChi;
            //in ra dung dinh dang de bai
        }

        @Override
        public int compareTo(MonHoc o){
            return this.ten.compareTo(o.ten);
            //sap xep tang dan theo ten mon
        }
    }

    public static void main(String[] args) throws FileNotFoundException{
        Scanner sc = new Scanner(new File("MONHOC.in"));
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<MonHoc> list = new ArrayList<>();
        for(int i = 0; i < n; i++){
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            int tinChi = Integer.parseInt(sc.nextLine());
            list.add(new MonHoc(ma, ten, tinChi));
        }

        Collections.sort(list);
        for(MonHoc mh : list){
            System.out.println(mh);
        }
        sc.close();
    }
}
//dm sai dau nhi

//nen dung class k ta