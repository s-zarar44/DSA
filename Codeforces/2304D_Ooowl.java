import java.util.Scanner;
 
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            String s = sc.next();
 
            int lInd = s.lastIndexOf('l');
            int count = 0;
            int ans = 0;
 
            for (int i = 1; i < n-1; i++) {
 
                if (s.charAt(i-1) == 'o') count++;
                int costW = s.charAt(i) == 'w' ? 0 : 1;
                int costL = lInd > i ? 0 : 1;
 
                int remaining = k-costW-costL;
 
                if (remaining < 0) continue;
 
                int currAns = count + Math.min(remaining, i-count);
                if (currAns > 0) ans = Math.max(currAns + 2, ans);
            }
            System.out.println(ans);
        }
        sc.close();
    }
}