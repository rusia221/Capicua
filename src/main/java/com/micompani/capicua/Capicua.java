/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.micompani.capicua;

/**
 *
 * @author yese2
 */
import java.util.Scanner;

public class Capicua {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("verificar si es Capicúa");

        try {
            System.out.print("Ingrese un número: ");
            int numeroOriginal = scanner.nextInt();

            int numeroAux = numeroOriginal;
            int numeroInvertido = 0;

            while (numeroAux > 0) {
                int digito = numeroAux % 10;
                numeroInvertido = (numeroInvertido * 10) + digito;
                numeroAux = numeroAux / 10;
            }

            System.out.println("Número original: " + numeroOriginal);
            System.out.println("Número invertido: " + numeroInvertido);

            if (numeroOriginal == numeroInvertido) {
                System.out.println("RESULTADO: Es capicúa.");
            } else {
                System.out.println("RESULTADO: No es capicúa.");
            }
        } finally {
            scanner.close();
        }
    }
}
