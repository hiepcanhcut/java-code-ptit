import java.util.*;

public class J05033 implements Comparable<J05033> {
    int h, m, s;

    public J05033(int h, int m, int s){
        this.h = h;
        this.m = m;
        this.s = s;
    }

    @Override
    public int compareTo(J05033 o){
        if(this.h != o.h) return this.h - o.h;
        if(this.m != o.m) return this.m - o.m;
        return this.s - o.s;
    }

    @Override
    public String toString(){
        return h + " " + m + " " + s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<J05033> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            int h = sc.nextInt();
            int m = sc.nextInt();
            int s = sc.nextInt();
            list.add(new J05033(h, m, s));
        }

        Collections.sort(list);

        for(J05033 i : list){
            System.out.println(i);
        }
    }
}


