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

public class BaiTap4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Moi nhap mot so thuc (tu 1 den 100): ");
        double soNguoiDung = scanner.nextDouble();

        double soMay = 1.0 + (100.0 - 1.0) * rand.nextDouble();
        System.out.println("So cua may la: " + soMay);

        if (soNguoiDung > soMay) {
            System.out.println("Ket qua: So ban nhap LON HON so may.");
        } else if (soNguoiDung < soMay) {
            System.out.println("Ket qua: So ban nhap NHO HON so may.");
        } else {
            System.out.println("Ket qua: Hai so BANG NHAU.");
        }
    }
}
