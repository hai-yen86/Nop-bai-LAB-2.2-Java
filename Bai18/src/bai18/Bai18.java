/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai18;

public class Bai18 {
    public static void main(String[] args) {
        int[][] a = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int main = 0, sub = 0;
        int n = a.length;

        for (int i = 0; i < n; i++) {
            main += a[i][i];
            sub += a[i][n - 1 - i];
        }

        System.out.println("Cheo chinh: " + main);
        System.out.println("Cheo phu: " + sub);
    }
}

