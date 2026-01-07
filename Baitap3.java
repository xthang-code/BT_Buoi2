
package baitap3;
import java.util.Scanner;
/**
 *
 * @author acer
 */
public class Baitap3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int n;
        System.out.print("Nhap bang nhan ");
        Scanner nhap = new Scanner(System.in);
        n = nhap.nextInt();
        for (int i = 1 ;i<=10; i++){
            System.out.println(n+" x "+i+" = "+(i*n));
        }
        // TODO code application logic here
    }
    
}
