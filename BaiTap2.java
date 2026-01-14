/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lec5;

/**
 *
 * @author Fishinyx
 */
import java.util.Random;

public class BaiTap2 {

    public static void main(String[] args) {
        Random rand = new Random();

        double min = 1.8;
        double max = 8.0;

        double ketQua = min + (max - min) * rand.nextDouble();

        System.out.println("so thuc ngay nhien la: " + ketQua);

    }
}
