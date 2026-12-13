
/*
 * File: App.java
 * Author: Ficsor Anett
 * Copyright: 2026, Ficsor Anett
 * Group: szoftE2
 * Date: 2026-12-12
 * Github: https://github.com/anettficsor
 * Licenc: MIT
 */

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("A program kiszámítja egy tórusz térfogatát.");

        while (true) {

            System.out.println("\n1 - Számítás    2 - Névjegy    0 - Kilépés");
            System.out.print("Válassz: ");

            if (!scanner.hasNextLine()) {
                break;
            }

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                showCalculation(scanner);

            } else if (choice.equals("2")) {
                showAbout();

            } else if (choice.equals("0")) {
                break;

            } else {
                System.out.println("Az 1, 2 vagy 0 számot írd be.");
            }
        }

        scanner.close();

    }

    private static double calculateTorusVolume(double minorRadius, double majorRadius) {

        return 2 * Math.pow(Math.PI, 2)
                * majorRadius * Math.pow(minorRadius, 2);

    }

    private static void showCalculation(Scanner scanner) {

        try {

            double minorRadius = readRadius(scanner,
                    "A generáló kör sugara (r): ");

            double majorRadius = readRadius(scanner,
                    "A kör középpontjának távolsága a forgástengelytől (R): ");

            double torusVolume = calculateTorusVolume(minorRadius, majorRadius);

            System.out.printf("A tórusz térfogata: %.2f köbegység.%n", torusVolume);

        } catch (NumberFormatException error) {

            System.out.println("Pozitív számot adj meg, például 2 vagy 2,5.");
        }
    }

    private static double readRadius(Scanner scanner, String prompt) {

        System.out.print(prompt);

        if (!scanner.hasNextLine()) {
            throw new NumberFormatException();
        }

        String input = scanner.nextLine().trim().replace(',', '.');

        double radius = Double.parseDouble(input);

        if (!Double.isFinite(radius) || radius <= 0) {
            throw new NumberFormatException();
        }

        return radius;
    }

    private static void showAbout() {

        System.out.println("Készítette: Ficsor Anett");
        System.out.println("Csoport: szoftE2");
        System.out.println("Készítés dátuma: 2026-12-12");

    }

}
