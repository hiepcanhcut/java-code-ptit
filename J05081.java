import java.util.*;

public class J05081 implements Comparable<J05081> {
    public String ma;
    public String matHang;
    public String donVi;
    public long giaMua;
    public long giaBan;

    public J05081(String ma, String matHang, String donVi, long giaMua, long giaBan){
        this.ma = ma;
        this.matHang = matHang;
        this.donVi = donVi;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
    }

    public long loiNhuan(){
        return giaBan - giaMua;
    }

    @Override
    public int compareTo(J05081 other){
        return Long.compare(other.loiNhuan(), this.loiNhuan());
    }

    @Override
    public String toString(){
        return ma + " " + matHang + " " + donVi + " " + giaMua + " " + giaBan + " " + loiNhuan();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        List<J05081> ds = new ArrayList<>();

        for(int i = 0; i < n; i++){
            String matHang = sc.nextLine();
            String donVi = sc.nextLine();
            long giaMua = Long.parseLong(sc.nextLine());
            long giaBan = Long.parseLong(sc.nextLine());

            String ma = String.format("MH%03d", i + 1);
            ds.add(new J05081(ma, matHang, donVi, giaMua, giaBan));
        }

        Collections.sort(ds);

        for(J05081 i : ds){
            System.out.println(i);
        }
    }
}
