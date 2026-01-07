
package baitap4;
import java.util.Scanner;
/**
 *
 * @author acer
 */
public class Baitap4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.print("Nhap n : ");
        int n;
        Scanner nhap = new Scanner(System.in);
        n = nhap.nextInt();
        for (int i =1;i<=n;i++){
            for (int j =1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        
    }
    
}
