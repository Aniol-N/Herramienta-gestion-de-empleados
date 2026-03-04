/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.util.Scanner;

/**
 *
 * @author aniol
 */
public class DataIn {

    public static final Scanner sc = new Scanner(System.in);

    public static int enteroPositivo(int min, int max, String msg) {
        int n = 0;
        boolean valido = false;

        do {
            try {
                System.out.println(msg);
                n = sc.nextInt();
                sc.nextLine();

                if (n >= min && n <= max) {
                    valido = true;
                } else {
                    System.out.println("Debe estar entre " + min + " y " + max);
                }

            } catch (Exception e) {
                System.out.println("Entrada inválida. Debe ser un número.");
                sc.nextLine();
            }

        } while (!valido);

        return n;
    }

    public static double doublePositivo(String msg) {
        double n;
        do {
            System.out.println(msg);
            n = sc.nextDouble();
            sc.nextLine();
            if (n < 0) {
                System.out.println("El valor debe ser positivo.");
            }
        } while (n < 0);
        return n;
    }

    public static String textoNoVacio(String msg) {
        String t;
        do {
            System.out.println(msg);
            t = sc.nextLine().trim();
            if (t.isEmpty()) {
                System.out.println("El valor no puede estar vacio.");
            }
        } while (t.isEmpty());
        return t;
    }
}
