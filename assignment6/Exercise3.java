
package assignment6;
import java.util.Scanner;
public class Exercise3 {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        int height = n.nextInt();
        System.out.print("Enter the height: ");
        
        int width = n.nextInt();
        System.out.print("Enter the width: ");
        for (int i = 1; i <= height; i++){
            System.out.print("*");
            for (int j = 1; j <= width; j++){
                System.out.print("*");
            }
        }
    }
}
