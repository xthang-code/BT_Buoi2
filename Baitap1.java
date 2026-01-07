
package baitap1;
import java.util.Scanner;
/**
 *
 * @author acer
 */
public class Baitap1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int n,tong=0,i=1;
        System.out.print("Nhap n:");
        Scanner nhap = new Scanner(System.in);
        n = nhap.nextInt();
        while (i<=n){
            tong += i;
            i++;
        }
        System.out.println("Tong la : "+tong);
    }
    
}
