/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai20;

import java.util.Random;
import java.util.Scanner;

public class Bai20 {
    public static void main(String[] args) {
        Random rd = new Random();
        Scanner sc = new Scanner(System.in);

        int secret = rd.nextInt(100) + 1;
        int maxTry = 7;

        for (int i = 1; i <= maxTry; i++) {
            System.out.print("Lan " + i + " - Doan so: ");
            int guess = sc.nextInt();

            if (guess == secret) {
                System.out.println("Chinh xac!");
                return;
            } else if (guess < secret) {
                System.out.println("Nho hon");
            } else {
                System.out.println("Lon hon");
            }
        }

        System.out.println("Ban thua! So dung la: " + secret);
    }
}

