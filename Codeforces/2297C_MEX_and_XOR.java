import java.util.Scanner;
 
public class Practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
 
        while (t-- > 0) {
            int n = sc.nextInt();
            if (n % 4 == 3) {
                System.out.println(0);
            } else if (n % 4 == 0) {
                System.out.println(1);
            } else if (n % 4 == 1) {
                System.out.println(n > 1 ? 2 : n);
            } else {
                System.out.println(2);
            }
        }
        sc.close();
    }
}