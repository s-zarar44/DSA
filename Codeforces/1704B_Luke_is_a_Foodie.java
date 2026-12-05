import java.util.*;
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();
 
            int[][] intervals = new int[n][2];
            for (int i = 0; i < n; i++) {
                int curr = sc.nextInt();
                intervals[i][0] = curr - x;
                intervals[i][1] = curr + x;
            }
 
            int changes = 0;
            int l = intervals[0][0];
            int r= intervals[0][1];
 
            for (int i = 1; i < n; i++) {
                l = Math.max(l, intervals[i][0]);
                r = Math.min(r, intervals[i][1]);
 
                if (l > r) {
                    changes++;
                    l = intervals[i][0];
                    r = intervals[i][1];
                }
            }
            System.out.println(changes);
 
        }
        sc.close();
    }
}