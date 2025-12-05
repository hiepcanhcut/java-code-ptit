import java.util.*;

public class J04005 {
    public String ten, ns;
    public double diem1, diem2, diem3, tongDiem;
    public J04005(String ten, String ns, double diem1, double diem2, double diem3, double tongDiem){
        this.ten = ten;
        this.ns = ns;
        this.diem1 = diem1;
        this.diem2 = diem2;
        this.diem3 = diem3;
        this.tongDiem = diem1 + diem2 + diem3;
    }
    public String getTen(){
        return ten;
    }
    public String getNs(){
        return ns;
    }
    public double getTongDiem(){
        return tongDiem;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String ten = sc.nextLine();
        String ns = sc.nextLine();
        double diem1 = sc.nextDouble();
        double diem2 = sc.nextDouble();
        double diem3 = sc.nextDouble();
        double tongDiem = diem1 + diem2 + diem3;
        J04005 ts = new J04005(ten, ns, diem1, diem2, diem3, tongDiem);
        System.out.printf("%s %s %.1f", ts.getTen(), ts.getNs(), ts.getTongDiem());
    }

}
