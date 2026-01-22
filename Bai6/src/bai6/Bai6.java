/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai6;

public class Bai6 {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 2, 4, 2, 5};

        int maxCount = 0, value = a[0];

        for (int i = 0; i < a.length; i++) {
            int count = 0;
            for (int j = 0; j < a.length; j++) {
                if (a[i] == a[j]) count++;
            }
            if (count > maxCount) {
                maxCount = count;
                value = a[i];
            }
        }

        System.out.println("So: " + value);
        System.out.println("So lan xuat hien: " + maxCount);
    }
}

