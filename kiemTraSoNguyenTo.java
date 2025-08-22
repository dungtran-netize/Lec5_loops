
package Lec6_loops;
import java.util.Scanner;

public class kiemTraSoNguyenTo {
    public static boolean kiemTraSoNguyenTo(int n) {
        if (n < 2) return false;
        if (n % 2 == 0) return n == 2;
        int i = 3;
        while (i * i <= n) {
            if (n % i == 0) return false;
            i += 2;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap n: ");
        int n = sc.nextInt();

        System.out.println(kiemTraSoNguyenTo(n) ? (n + " la so nguyen to")
                                      : (n + " khong phai la so nguyen to"));
    }
}
