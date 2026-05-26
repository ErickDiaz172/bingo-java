package com.uucee;

import java.util.Scanner;
import java.util.Random;
import com.Cat;
import com.uucee.objetos.Persona;


import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[][] carton = new int[5][5];
        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        for (int fila = 0; fila < 5; fila++) {
            for (int col = 0; col < 5; col++) {
                int numeroAleatorio;
                do {
                    numeroAleatorio = random.nextInt(75) + 1; 
                } while (yaExisteEnCarton(carton, numeroAleatorio));
                
                carton[fila][col] = numeroAleatorio;
            }
        }

        while (true) {
            System.out.println("\n=================================");
            System.out.println("        Bienvenido al bingo       ");
            System.out.println("=================================");
            System.out.println("Jugador 1 carta:\n");

            for (int fila = 0; fila < 5; fila++) {
                for (int col = 0; col < 5; col++) {
                    if (carton[fila][col] == -1) {
                        System.out.print("X\t");
                    } else {
                        System.out.print(carton[fila][col] + "\t");
                    }
                }
                System.out.println("\n");
            }
            System.out.println("---------------------------------");

            System.out.print("Ingrese el número que salió (o escriba '0' para salir): ");
            int numeroSacado = sc.nextInt();

            if (numeroSacado == 0) {
                System.out.println("¡Gracias por jugar!");
                break;
            }

            boolean encontrado = false;
            for (int fila = 0; fila < 5; fila++) {
                for (int col = 0; col < 5; col++) {
                    if (carton[fila][col] == numeroSacado) {
                        carton[fila][col] = -1; // Lo "tachamos" asignándole -1
                        encontrado = true;
                    }
                }
            }

            if (encontrado) {
                System.out.println("\n¡Genial! El número " + numeroSacado + " estaba en tu cartón y fue tachado.");
            } else {
                System.out.println("\nEl número " + numeroSacado + " no está en tu cartón. ¡Sigue intentando!");
            }
        }
        
        sc.close();
    }

    
    public static boolean yaExisteEnCarton(int[][] matriz, int numero) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == numero) {
                    return true;
                }
            }
        }
        return false;
    }
}




















        
   
   


    



