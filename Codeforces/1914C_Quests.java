import java.util.Scanner;
 
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
 
            int[] a = new int[n];
            int[] b = new int[n];
 
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
 
            for (int i = 0; i < n; i++) {
                b[i] = sc.nextInt();
            }
 
            int maxB = 0;
            int max = 0;
            int sum = 0;
 
            int limit = Math.min(n, k);
 
            for (int i = 0; i < limit; i++) {
                maxB = Math.max(maxB, b[i]);
                sum += a[i];
                int currSum = sum + ((k-i-1) * maxB);
 
                max = Math.max(max, currSum);
            }
            System.out.println(max);
        }
        sc.close();
    }
}