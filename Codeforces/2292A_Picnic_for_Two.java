import java.util.*;
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int l = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();
 
            int ans = 0;
 
            int[] vis = new int[l];
            int i = 0;
            while (true) {
                if (vis[i%l] == 0) {
                    vis[i%l] = 1;
                    i += a;
                } else break;
            }
            i = 0;
            while (true) {
                if (vis[i%l] == 1) {
                    vis[i%l] = 2;
                    i += b;
                    ans++;
                } else if (vis[i%l] == 0) {
                    vis[i%l] = 2;
                    i += b;
                } else break;
            }
            System.out.println(ans);
        }
        sc.close();
    }
}