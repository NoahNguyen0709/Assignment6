
package assignment6;
import java.util.Scanner;
public class Exercise5 {
    public static void main(String[] args) {
        int a = 1;
        Scanner n = new Scanner(System.in);
        System.out.print("Enter a nuber: ");
        int n1= n.nextInt();
        
        for (int i = 1; i<= n1; i++){
            a *= i;
        }
        System.out.println("The factorial of " + n1 + " is: " + a);
    }
}
