
package assignment6;
import java.util.Scanner;
public class Exercise6 {
     public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n1 = n.nextInt();
        int k = 1;
        for (int i = 1; i<=n1; i++){
            k += n1%10;
            n1 /=10;
        }
        System.out.println("The sum of the digits is: " + k);
    }
}
