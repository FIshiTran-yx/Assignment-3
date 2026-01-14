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

public class BaiTap3 {

    public static void main(String[] args) {
        Random rand = new Random();

        int n = rand.nextInt(78) + 3;

        System.out.println("so random la: " + n);

        if (n % 2 == 0) {
            System.out.println("so chang.");
        } else {
            System.out.println("so le.");
        }
    }
}
