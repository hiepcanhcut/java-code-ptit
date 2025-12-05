import java.util.*;

public class J05003 {
    static class SinhVien{
        public String id,hoTen,lop,ns;
        public float gpa;
        public SinhVien(int n, String hoTen, String lop, String ns, float gpa){
            this.id = "B20DCCN" + String.format("%03d", n);
            this.hoTen = hoTen;
            this.lop = lop;
            this.ns = normalizeDate(ns);
            this.gpa = gpa;
        }

        private String normalizeDate(String s){
            StringBuilder sb = new StringBuilder(s);
            if(sb.charAt(1) == '/'){
                sb.insert(0, "0");
            }
            if(sb.charAt(4) == '/'){
                sb.insert(3, "0");
            }
            return sb.toString();
        }
        @Override//ghi de phuong thuc toString de in ra dung dinh dang
        public String toString(){
            return id + " " + hoTen + " " + lop + " " + ns + " " + String.format("%.2f", gpa);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<SinhVien> ds = new ArrayList<>();

        for(int i = 1; i <= n; i++){
            sc.nextLine();
            String hoTen = sc.nextLine();
            String lop = sc.nextLine();
            String ns = sc.nextLine();
            float gpa = sc.nextFloat();

            ds.add(new SinhVien(i, hoTen, lop, ns, gpa));
        }
        for(SinhVien sv : ds){
            System.out.println(sv);
        }
        sc.close();
    }
}
