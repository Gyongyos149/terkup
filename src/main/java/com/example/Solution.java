/*
* File: main.java
* Author:Szücs Gyöngyi
* Copyright: 2026, Szücs Gyöngyi
* Group: Szoft II-E
* Date: 2026-02-02
* Github: https://github.com/gyongyi123/
* Licenc: MIT
*/

package com.example;
import java.util.Scanner;

public class Solution {
    public static void task1() {
        System.out.println("Szücs Gyöngyi, 2026, Szoft II-E, 2026-02-02");
        System.out.println("Feladat 301 megoldása:!");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Sugár: ");
        String radiusStr = scanner.nextLine();
        double radius = Double.parseDouble(radiusStr);

        System.out.print("Magasság: ");
        String heightStr = scanner.nextLine();
        double height = Double.parseDouble(heightStr);

        double volume = 1./3.* Math.pow(radius, 2) * Math.PI * height;


        // System.out.println("Térfogat: " + volume);
        System.out.printf("Térfogat: %.2f\n", volume);
    }
}