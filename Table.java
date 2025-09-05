//Write a Java program to print table of any number.
package table;
import java.util.*;
public class Table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println("Multiplication Table of " + num + ":");
        int i = 1;
        while (i <= 10) {   
            System.out.println(num + " x " + i + " = " + (num * i));
            i++;
        }

        sc.close();
    }
    
}
