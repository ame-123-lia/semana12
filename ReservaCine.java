package semana12;

import java.util.Scanner;
public class ReservaCine {

	public static void main(String[] args) {
		int[][] asientos = new int[3][4];
		Scanner leer = new Scanner(System.in);

        System.out.println("--- SISTEMA DE RESERVA DE CINE ---");

        
        System.out.print("Ingrese fila (0 a 2): ");
        int f = leer.nextInt();

        System.out.print("Ingrese columna (0 a 3): ");
        int c = leer.nextInt();

        
        if (f >= 0 && f <= 2 && c >= 0 && c <= 3) {
            asientos[f][c] = 1;
            System.out.println("\nReserva realizada con éxito.");
        } else {
            System.out.println("\n: La posición indicada no existe.");
        }

        
        System.out.println("\nEstado de la sala:");
        for (int i = 0; i < 3; i++) {           
            for (int j = 0; j < 4; j++) {       
                System.out.print(asientos[i][j] + "  "); 
            }
            System.out.println(); 
        }

        leer.close();
    }


	}


