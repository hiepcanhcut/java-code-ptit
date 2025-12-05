import java.util.*;
public class J04006 {
    public String ten;
    public String lop;
    public String ns;
    public double gpa;

    public J04006(String ten, String lop, String ns, double gpa){
        this.ten = ten;
        this.lop = lop;
        this.ns = format(ns);
        this.gpa = gpa;
    }

    public String format(String ns){
        if(ns.charAt(1) == '/') ns = "0" + ns;
        if(ns.charAt(4) == '/') ns = ns.substring(0, 3) + "0" + ns.substring(3);
        return ns;
    }
    
    public double getGpa(){
        return gpa;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ten = sc.nextLine();
        String lop = sc.nextLine();
        String ns = sc.nextLine();
        double gpa = sc.nextDouble();
        J04006 sv = new J04006(ten, lop, ns, gpa);
        System.out.printf("B20DCCN001 %s %s %s %.2f", sv.ten, sv.lop, sv.ns, sv.gpa);
        sc.close();
    }
}
