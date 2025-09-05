//Write a Java program to print all natural numbers in reverse (from n to 1). - using while loop
package first;
import java.util.*;
public class First {
public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter a number: ");
        int n = sc.nextInt();    
        while (n >= 1) {
            System.out.print(n + " ");
            n--;
        }
        sc.close();
    }   
}
