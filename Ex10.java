package Lec6_loops;

import java.util.Scanner;

public class Ex10 {

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.print("Nhap chieu cao h: ");
        int h = sc.nextInt();
        for (int i = 1; i <= h; i++) {         
            for (int j = 1; j <= h - i; j++) {
                System.out.print(" ");
            }            
            for (int k = 1; k <= 2 * i - 1; k++) {           
                if (i == h || k == 1 || k == 2 * i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }           
            System.out.println();
        }
    }
}
