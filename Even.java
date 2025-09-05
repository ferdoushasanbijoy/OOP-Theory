//Write a Java program to print sum of all even numbers between 1 to n.
package even;
import java.util.*;
public class Even {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter The Number: ");
        int n = sc.nextInt();
        int sum = 0;
        int i = 2;
        System.out.print("Even Numbers: ");
        while (i <= n) {
            System.out.print(i);
            sum += i;
            if (i + 2 <= n) {   
                System.out.print(" + ");
            }
            i += 2;
        }
        System.out.println("\nSum = " + sum);
        sc.close();
        
    }
    
}
