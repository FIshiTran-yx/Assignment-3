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

public class BaiTap6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        int soBiMat = rand.nextInt(100) + 1; // 1-100
        int duDoan;

        System.out.println("=== GAME DOAN SO (1-100) ===");

        do {
            System.out.print("Nhap so ban doan: ");
            duDoan = scanner.nextInt();

            if (duDoan > soBiMat) {
                System.out.println("Sai roi! So bi mat NHO HON so nay.");
            } else if (duDoan < soBiMat) {
                System.out.println("Sai roi! So bi mat LON HON so nay.");
            } else {
                System.out.println("CHINH XAC! Ban qua dinh!");
            }

        } while (duDoan != soBiMat);
    }
}
