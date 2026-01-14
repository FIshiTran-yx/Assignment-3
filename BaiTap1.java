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

public class BaiTap1 {

    public static void main(String[] args) {

        Random rand = new Random();

        int soNgauNhien = rand.nextInt(100) + 1;

        System.out.println("SO NGAU NHIEN LA: " + soNgauNhien);
    }
}
