import java.util.Scanner;
 
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int x = sc.nextInt();
 
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
 
            int max = Math.max(x, arr[0]);
            int[] prefix = new int[n];
            prefix[0] = 2 * max;
 
            int originalMax = arr[0];
            int originalCost = arr[0];
            int frontCost = x + max;
 
            for (int i = 1; i < n; i++) {
                max = Math.max(max, arr[i]);
                frontCost += max;
 
                originalMax = Math.max(originalMax, arr[i]);
                originalCost += originalMax;
 
                int endCost = originalCost + max;
                prefix[i] = Math.max(frontCost, endCost);
            }
 
            for (int i = 0; i < n; i++) {
                System.out.print(prefix[i] + " ");
            }
            System.out.println();
        }
 
        sc.close();
    }
}