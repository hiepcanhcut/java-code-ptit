import java.util.*;

public class J05004 {
    static class SinhVien{
        public String id, name, lop, ns;
        public float gpa;
        public SinhVien(){
            this.id = "";
            this.name = "";
            this.lop = "";
            this.ns = "";
            this.gpa = 0f;
        }
        public void input(Scanner sc, int n){
            this.id = "B20DCCN" + String.format("%03d", n);
            String rawName = sc.nextLine().trim();
            this.name = normalizeName(rawName);
            this.lop = sc.nextLine();

            String rawNs = sc.nextLine();
            this.ns = normalizeDate(rawNs);
            this.gpa = Float.parseFloat(sc.nextLine());;
        }
        public String normalizeName(String s){
            String[] words = s.split("\\s+");
            StringBuilder res = new StringBuilder();
            for(String word : words){
                if(word.length() > 0){
                    res.append(Character.toUpperCase(word.charAt(0)));
                    res.append(word.substring(1).toLowerCase());
                    res.append(" ");
                }
            }
            return res.toString();
        }
        public String normalizeDate(String s){
            StringBuilder sb = new StringBuilder(s);
            if(sb.charAt(1) == '/') sb.insert(0, "0");
            if(sb.charAt(4) == '/') sb.insert(3, "0");
            return sb.toString();
        }

        @Override
        public String toString(){
            return id + " " + name + " " + lop + " " + ns + " " + String.format("%.2f", gpa);
        } 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<SinhVien> ds = new ArrayList<>();
        for(int i = 1; i <= n; i++){
            SinhVien sv = new SinhVien();
            sv.input(sc, i);
            ds.add(sv);
        }
        for(SinhVien sv : ds){
            System.out.println(sv);
        }
        sc.close();
    }
}
