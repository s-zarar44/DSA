import java.util.*;
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
 
            if (n == 1) {
                System.out.println(0);
                continue;
            }
 
            char prev = s.charAt(0);
            int i = 1;
 
            long sum = 0;
            int count  = 1;
 
            while (i < n) {
                char curr = s.charAt(i);
                if (curr == prev) {
                    count++;
                    i++;
                    continue;
                }
                if (curr == 'L' && prev == 'R') sum += count;
                else if (curr == 'R' && prev == 'L') sum += count;
                else if (curr == 'U' && prev == 'D') sum += count;
                else if (curr == 'D' && prev == 'U') sum += count;
 
                if ((prev == 'R' && curr == 'L') || (prev == 'L' && curr == 'R')) count++;
                else if ((prev == 'U' && curr == 'D') || (prev == 'D' && curr == 'U')) count++;
                else count = 1;
 
                prev = curr;
                i++;
            }
            System.out.println(sum);
        }
        sc.close();
    }
}