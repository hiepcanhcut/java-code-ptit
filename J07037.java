import java.util.*;
import java.io.*;

public class J07037 {
    static class DoanhNghiep implements Comparable<DoanhNghiep>{
        public String ma;
        public String ten;
        public int sv;

        public DoanhNghiep(String ma, String ten, int sv){
            this.ma = ma;
            this.ten = ten;
            this.sv = sv;
        }

        @Override
        public String toString(){
            return ma + " " + ten + " " + sv;
        }

        @Override
        public int compareTo(DoanhNghiep o){
            return this.ma.compareTo(o.ma);
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DN.in"));
        int n = Integer.parseInt(sc.nextLine());
        
        ArrayList<DoanhNghiep> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            String ma = sc.next();
            sc.nextLine();
            String ten = sc.nextLine();
            int sv = sc.nextInt();
            list.add(new DoanhNghiep(ma, ten, sv));
        }

        Collections.sort(list);
        for(DoanhNghiep dn : list){
            System.out.println(dn);
        }
        sc.close();
    }
}
