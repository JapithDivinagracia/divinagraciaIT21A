
package PRELIM;
import java.util.Scanner;

public class lab2exercise {
    public static void main(String[] args) {
        
        Scanner jap = new Scanner(System.in);
        
        System.out.print("Input the 1st number: ");
        int num1 = jap.nextInt();
        
        System.out.print("Input the 2nd number: ");
        int num2 = jap.nextInt();
        
        System.out.print("Input the 3rd number: ");
        int num3 = jap.nextInt();
        
        jap.close();
        
        if (num1 >= num2 && num1 >= num3) {
            System.out.println("The greatest number is: " + num1);
        } else if (num2 >= num1 && num2 >= num3) {
            System.out.println("The greatest number is: " + num2);
        } else {
            System.out.println("The greatest number is: " + num3);
        }
    }
}
