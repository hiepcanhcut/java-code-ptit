import java.util.*;

public class J02025 {
    static int n;
    static Integer[] a;
    static ArrayList<Integer> curList;
    static ArrayList<ArrayList<Integer>> res;

    public static void Try(int start, int curSum){
        if(isPrime(curSum)){
            res.add(new ArrayList<>(curList));
        }

        for(int i = start; i < n; i++){
            curList.add(a[i]);
            Try(i + 1, curSum + a[i]);
            curList.remove(curList.size() - 1);
        }
    }

    public static boolean isPrime(int num){
        if(num < 2) return false;
        for(int i = 2; i <= Math.sqrt(num); i++){
            if(num % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            n = sc.nextInt();
            a = new Integer[n];
            for(int i = 0; i < n; i++){
                a[i] = sc.nextInt();
            }

            Arrays.sort(a, Collections.reverseOrder());

            curList = new ArrayList<>();
            res = new ArrayList<>();

            Try(0, 0);

            Collections.sort(res, new Comparator<ArrayList<Integer>>() {
                @Override
                public int compare(ArrayList<Integer> o1, ArrayList<Integer> o2) {
                    // So sánh từng phần tử tương ứng của 2 dãy
                    int size = Math.min(o1.size(), o2.size());
                    for (int i = 0; i < size; i++) {
                        int val1 = o1.get(i);
                        int val2 = o2.get(i);
                        if (val1 != val2) {
                            return val1 - val2; // Số nhỏ hơn đứng trước (vd: 2 < 3)
                        }
                    }
                    // Nếu giống nhau phần đầu (vd: "3" và "3 2"), dãy ngắn hơn đứng trước
                    return o1.size() - o2.size();
                }
            });

            for(ArrayList<Integer> s : res){
                for (int i = 0; i < s.size(); i++) {
                    System.out.print(s.get(i));
                    if (i < s.size() - 1) {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }
        sc.close();
    }
}

//3 2 5 4
//sort: 2 3 4 5
//dung quay lui