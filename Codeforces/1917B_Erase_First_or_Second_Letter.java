import java.util.Scanner;
 
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
 
            boolean[] vis = new boolean[26];
            int[] distinct = new int[n];
 
            int count = 0;
 
            for (int i = 0; i < n; i++) {
                char curr = s.charAt(i);
                if (!vis[curr-'a']) {
                    vis[curr-'a'] = true;
                    count++;
                }
                distinct[i] = count;
            }
 
            int ans = 0;
            for (int val : distinct) {
                ans += val;
            }
 
            System.out.println(ans);
        }
        sc.close();
    }
}