import java.util.Scanner;

public class J01025{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int x1a = sc.nextInt(), y1a = sc.nextInt(), x2a = sc.nextInt(), y2a = sc.nextInt();
        int x1b = sc.nextInt(), y1b = sc.nextInt(), x2b = sc.nextInt(), y2b = sc.nextInt();
        // 6 6 8 8 
        // 1 8 4 9
        int minX = Math.min(x1a, x1b);// = 1
        int minY = Math.min(y1a, y1b);// = 6
        int maxX = Math.max(x2a, x2b);// = 8
        int maxY = Math.max(y2a, y2b);// = 9

        int width = maxX - minX;// = 7
        int height = maxY - minY;// = 3
        int side = Math.max(width, height);// = 7

        System.out.println((long) side * side);// = 49
    }
}
