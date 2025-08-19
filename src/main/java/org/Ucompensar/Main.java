package org.Ucompensar;

import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.println("************************************");
        System.out.println("****      ADIVINA EL NÚMERO.    ****");
        System.out.println("************************************");
        int aleatorio = rand.nextInt(10) + 1;
        int adivinado = 0;
        int intentos = 3;
        System.out.println("Adivina el numero (entre 1 e 10). Tienes " + intentos + " intentos");

        while (intentos > 0 && adivinado != aleatorio) {
            System.out.println("Ingrese el numero a adivinar");
            System.out.println("Entre 1 y 10");
            adivinado = sc.nextInt();

            if (adivinado == aleatorio) {
                System.out.println("¡Correcto! el numero era: " + aleatorio);
                break;
            } else {
                intentos--;
                if (aleatorio < adivinado) {
                    System.out.println("El numero para adivinar es es menor");
                } else {
                    System.out.println("El numero para adivinar es mayor");
                }
            }
        }
        System.out.println("Lo siento el numero es " + aleatorio);
    }
}
