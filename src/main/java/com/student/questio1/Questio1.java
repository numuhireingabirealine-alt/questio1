/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.questio1;

/**
 *
 * @author PC
 */
import java.util.Scanner;

public class Questio1 {
    public static void main(String[] args) {

        int count = 0;

        for (int i = 1; i <= 50; i++) {

            if (i % 3 == 0) {
                count++;
            }
        }

        System.out.println("Count = " + count);
    }
}
