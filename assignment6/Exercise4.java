
package assignment6;
import java.util.Scanner;
public class Exercise4 {
     public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.print("Enter the height: ");
        int height = n.nextInt();
        
        for (int i = 1; i <= height; i++){
            System.out.println(" ");
            for (int j = 1; j <= i; j++){
                System.out.print(j);
            }
        }
    }
}
