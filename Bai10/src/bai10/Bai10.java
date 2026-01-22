/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai10;

public class Bai10 {
    public static void main(String[] args) {
        int[] a = {5, 1, 5, 3};

        Integer max = null, second = null;

        for (int x : a) {
            if (max == null || x > max) {
                second = max;
                max = x;
            } else if (x != max && (second == null || x > second)) {
                second = x;
            }
        }

        if (second == null)
            System.out.println("Khong ton tai so lon thu hai");
        else
            System.out.println("So lon thu hai: " + second);
    }
}

