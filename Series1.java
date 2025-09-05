//Write a java program to find out the sum of series 12 + 22 + .... + n2
package series1;
import java.util.*;
public class Series1 {

    public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i * i;
        }
        System.out.println("Sum of squares from 1^2 to " + n + "^2 = " + sum);
        sc.close();
    }
    
}
