import java.util.*;

public class J04008 {
    private static final double EPS = 1e-9;

    public static double distance(double x1, double y1, double x2, double y2){
        return Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            double x1 = sc.nextDouble();
            double y1 = sc.nextDouble();
            double x2 = sc.nextDouble();
            double y2 = sc.nextDouble();
            double x3 = sc.nextDouble();
            double y3 = sc.nextDouble();

            double AB = distance(x1, y1, x2, y2);
            double BC = distance(x2, y2, x3, y3);
            double CA = distance(x3, y3, x1, y1);

            if(AB + BC <= CA || AB + CA <= BC || BC + CA <= AB){
                System.out.println("INVALID");
            }
            else{
                double chuvi = AB + BC + CA;
                System.out.printf("%.3f\n", chuvi);
            }
        }
    }
}
