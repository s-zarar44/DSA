import java.util.PriorityQueue;
import java.util.Scanner;
 
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] nums = new int[n];
 
            for (int i = 0; i < n; i++) {
                nums[i] = sc.nextInt();
            }
            int max = 0;
            int maxIndex = -1;
            for (int i = 0; i < n; i++) {
                max = Math.max(max, nums[i]);
            }
 
            int ans = 0;
 
            if (nums[0] == max || nums[n-1] == max) ans = max-1;
            else ans = max-2;
 
            System.out.println(ans);
        }
        sc.close();
    }
}