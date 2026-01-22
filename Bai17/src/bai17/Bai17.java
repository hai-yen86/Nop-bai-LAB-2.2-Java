/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai17;

public class Bai17 {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        System.out.print("Chan: ");
        for (int x : a)
            if (x % 2 == 0) System.out.print(x + " ");

        System.out.print("\nLe: ");
        for (int x : a)
            if (x % 2 != 0) System.out.print(x + " ");
    }
}

