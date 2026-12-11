import java.util.*;
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            TreeMap<Integer, Integer> map = new TreeMap<>(Collections.reverseOrder());
            for (int i = 0; i < n; i++) {
                int num = sc.nextInt();
                map.put(num, i);
            }
 
            long ans = 0;
            int s = 0;
 
            for (Integer idx : map.values()) {
                ans += Math.abs(idx - s);
                s = idx;
            }
            System.out.println(ans);
        }
        sc.close();
    }
}