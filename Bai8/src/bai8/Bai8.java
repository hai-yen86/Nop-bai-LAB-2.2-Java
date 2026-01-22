/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai8;

import java.util.Scanner;

public class Bai8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap mat khau: ");
        String p = sc.nextLine();

        boolean upper = false, lower = false, digit = false, special = false;

        if (p.length() >= 8) {
            for (char c : p.toCharArray()) {
                if (Character.isUpperCase(c)) upper = true;
                else if (Character.isLowerCase(c)) lower = true;
                else if (Character.isDigit(c)) digit = true;
                else special = true;
            }
        }

        if (upper && lower && digit && special)
            System.out.println("Mat khau MANH");
        else
            System.out.println("Mat khau YEU");
    }
}

