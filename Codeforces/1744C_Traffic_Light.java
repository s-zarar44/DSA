import java.util.*;
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            char c = sc.next().charAt(0);
 
            String s = sc.next();
 
            if (c == 'g') {
                System.out.println(0);
                continue;
            }
            int offset = 0;
 
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == 'g') {
                    offset = i+1;
                    break;
                }
            }
 
            int max = 0;
            int count = 0;
 
            for (int i = offset; i < n+offset; i++) {
                char curr = s.charAt(i%n);
                if (curr == c) {
                    count = 1;
                    i++;
                    while (i < n+offset && s.charAt(i%n) != 'g') {
                        i++;
                        count++;
                    }
                    max = Math.max(max, count);
                }
            }
            System.out.println(max);
        }
        sc.close();
    }
}