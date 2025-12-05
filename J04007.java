import java.util.*;

public class J04007 {
    public String ten;
    public String gt;
    public String ns;
    public String dchi;
    public String msthue;
    public String nk;

    public J04007(String ten, String gt, String ns, String dchi, String msthue, String nk){
        this.ten = ten;
        this.gt = gt;
        this.ns = format(ns);
        this.dchi = dchi;
        this.msthue = msthue;
        this.nk = format(nk);
    }

    public String format(String s){
        if(s.charAt(1) == '/') s = "0" + s;
        if(s.charAt(4) == '/') s = s.substring(0, 3) + "0" + s.substring(3);
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ten = sc.nextLine();
        String gt = sc.nextLine();
        String ns = sc.nextLine();
        String dchi = sc.nextLine();
        String msthue = sc.nextLine();
        String nk = sc.nextLine();
        J04007 nv = new J04007(ten, gt, ns, dchi, msthue, nk);
        System.out.printf("00001 %s %s %s %s %s %s", nv.ten, nv.gt, nv.ns, nv.dchi, nv.msthue, nv.nk);
    }
}
