
package baitap2;
import java.util.Scanner;
/**
 *
 * @author acer
 */
public class Baitap2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       int n,tong=0;
       System.out.print("Nhap n : ");
       Scanner nhap = new Scanner(System.in);
       n = nhap.nextInt();
       for(int i = 2;i<=n;i=i+2){
           tong =tong + i;
       }
       System.out.println("Tong la : "+tong);
    }
    
}
