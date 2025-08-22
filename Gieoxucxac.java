
package Lec6_loops;
import java.util.Random;
public class Gieoxucxac {
    public static void main(String[] args) {
        Random rd = new Random();
        int x1;
        int x2;
        int dem = 0;
        do{
            x1 = rd.nextInt(6);
            x2 = rd.nextInt(6);
            dem++;
        }
        while(x1 != x2);
           System.out.println("sau "+ dem + " lan");
           System.out.println("ta duoc doi "+ x1 + " va " + x2);
    }
    
        
            
       
    
}
