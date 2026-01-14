/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec5;

/**
 *
 * @author Fishinyx
 */
import java.util.Scanner;
import java.util.Random;

public class BaiTap5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        int soBiMat = rand.nextInt(10) + 1; // 1-10
        int duDoan;
        int soLanDoan = 0;

        System.out.println("May da nghi ra mot so tu 1 den 10.");

        do {
            System.out.print("Ban doan so may? ");
            duDoan = scanner.nextInt();
            soLanDoan++; // Tang so lan doan len 1

        } while (duDoan != soBiMat); // Neu doan sai thi quay lai

        System.out.println("Chuc mung! So bi mat la " + soBiMat);
        System.out.println("Ban mat " + soLanDoan + " lan de doan dung.");
    }
}
