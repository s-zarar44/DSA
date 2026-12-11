import java.util.*;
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
            long prev = arr[0];
 
            StringBuilder sb = new StringBuilder();
            sb.append("-");
            boolean possible = true;
 
 
            for (int i = 1; i < n; i++) {
                long curr = arr[i];
                if (curr >= prev) {
                    sb.append("-");
                } else {
                    long add = curr + x;
                    long mul = curr * x;
 
                    long min = Math.min(add, mul);
                    long max = Math.max(add, mul);
 
                    if (min < prev && max < prev) {
                        possible = false;
                        break;
                    }
 
                    if (min >= prev && min == add) {
                        sb.append("+");
                        curr = min;
                    }
                    else if (min >= prev && min == mul) {
                        sb.append("*");
                        curr = min;
                    }
                    else if (max >= prev && max == add) {
                        sb.append("+");
                        curr = max;
                    }
                    else if (max >= prev && max == mul) {
                        sb.append("*");
                        curr = max;
                    }
                }
                prev = curr;
            }
            System.out.println(possible ? sb.toString() : -1);
        }
        sc.close();
    }
}