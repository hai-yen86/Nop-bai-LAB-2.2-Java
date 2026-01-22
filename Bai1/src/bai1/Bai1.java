/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai1;

/**
 *
 * @author ACER
 */
import java.util.Scanner;

public class Bai1 {
    static class SinhVien {
        String ma, ten;
        double diem;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so sinh vien: ");
        int n = sc.nextInt();
        sc.nextLine();

        SinhVien[] ds = new SinhVien[n];

        for (int i = 0; i < n; i++) {
            ds[i] = new SinhVien();
            System.out.println("Sinh vien " + (i + 1));
            System.out.print("Ma: ");
            ds[i].ma = sc.nextLine();
            System.out.print("Ten: ");
            ds[i].ten = sc.nextLine();
            System.out.print("Diem: ");
            ds[i].diem = sc.nextDouble();
            sc.nextLine();
        }

        System.out.println("\nSinh vien DAT:");
        for (SinhVien sv : ds) {
            if (sv.diem >= 5)
                System.out.println(sv.ma + " - " + sv.ten);
        }

        System.out.println("\nSinh vien KHONG DAT:");
        for (SinhVien sv : ds) {
            if (sv.diem < 5)
                System.out.println(sv.ma + " - " + sv.ten);
        }
    }
}

