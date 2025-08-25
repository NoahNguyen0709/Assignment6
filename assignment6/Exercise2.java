
package assignment6;
import java.util.Scanner;
public class Exercise2 {
     public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n1 = n.nextInt();
        for (int i = 0; i <= 9; i++){
            System.out.println(n1 + " x " + (i+1) +  " = " + (n1*(i+1)) );
        }
    }
}
