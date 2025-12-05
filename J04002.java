import java.util.*;

public class J04002 {
    public int cd, cr, chuvi, dt;
    public String color;

    public J04002(int cd, int cr, String color){
        this.cd = cd;
        this.cr = cr;
        this.color = color;
        this.chuvi = (cd + cr) * 2;
        this.dt = cd * cr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cd = sc.nextInt();
        int cr = sc.nextInt();
        String color = sc.next();

        color = color.substring(0,1).toUpperCase() + color.substring(1).toLowerCase();
        
        J04002 in = new J04002(cd, cr, color);

        if(in.cd <= 0 || in.cr <= 0){
            System.out.println("INVALID");
        }
        else{
            System.out.printf("%d %d %s\n",in.chuvi, in.dt, in.color);
        }
    }
}
