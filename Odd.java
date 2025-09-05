//Write a Java program to print sum of all odd numbers between 1 to n.
package odd;
import java.util.*;
public class Odd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);    
        System.out.print("Enter The Number: ");
        int n = sc.nextInt();
        int sum = 0;
        int i = 1;         
        System.out.print("Odd Numbers: ");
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
