/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai11;

public class Bai11 {
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) return false;
        return true;
    }

    public static void main(String[] args) {
        int[] a = {2, 3, 4, 5, 6, 7};
        int count = 0;

        for (int x : a) {
            if (isPrime(x)) {
                System.out.print(x + " ");
                count++;
            }
        }
        System.out.println("\nSo luong: " + count);
    }
}

