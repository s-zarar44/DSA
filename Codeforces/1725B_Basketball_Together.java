import java.util.*;
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int d = sc.nextInt();
 
        int[] candidates = new int[n];
        for (int i = 0; i < n; i++) {
            candidates[i] = sc.nextInt();
        }
        Arrays.sort(candidates);
        int count = 0;
        int rem = n;
        int j = n-1;
 
        while (j >= 0 && rem >= (d / candidates[j]) + 1) {
            int playersNeeded = (d / candidates[j]) + 1;
            j--;
            rem -= playersNeeded;
            count++;
        }
        System.out.println(count);
        sc.close();
    }
}