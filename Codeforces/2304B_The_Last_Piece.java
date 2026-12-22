import java.util.PriorityQueue;
import java.util.Scanner;
 
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            String s = sc.next();
            int n = s.length();
 
            long ans = 1;
 
            for (int i = n - 1; i >= 0; i--) {
                if (i == n-1 && s.charAt(i) == 'L') {
                    ans = -1;
                    break;
                }
                if (s.charAt(i) == 'L') ans += 1;
                else ans += ans+1;
            }
            System.out.println(ans);
        }
        sc.close();
    }
}