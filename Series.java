//Write a java program to find out the sum of series 1 + 2 + .... + n.
package series;
import java.util.*;
public class Series {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println("Sum of series 1 + 2 + ... + " + n + " = " + sum);
        sc.close();
    }
    
}
