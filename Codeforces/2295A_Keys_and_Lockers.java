import java.util.*;
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int min = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                int num = sc.nextInt();
                if (num % 3 != 2) min = Math.min(min, num);
            }
            System.out.println(min == Integer.MAX_VALUE ? -1 : min);
        }
        sc.close();
    }
}