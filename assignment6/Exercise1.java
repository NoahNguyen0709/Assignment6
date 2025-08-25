
package assignment6;
import java.util.Scanner;
public class Exercise1 {
    public static void main(String[] args) {
        int sum=0;
        Scanner n = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n1 = n.nextInt();
        for(int i = 1 ; i <= n1 ; i++){
            sum += i;
        }
         System.out.println("The total of all number from 1 to n is: " + sum);
    }
}
