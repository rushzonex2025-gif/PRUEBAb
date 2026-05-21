package plantaindustrial;

import java.util.Scanner;

public class Plantaindustrial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner sc = new Scanner(System.in);

	        System.out.print("Cantidad de datos: ");
	        int n = sc.nextInt();

	        int[] datos = new int[n];

	        System.out.println("Ingrese la secuencia:");

	        for (int i = 0; i < n; i++) {
	            datos[i] = sc.nextInt();
	        }

	        int inicio = 0;

	        int bloque = 1;
	        int bloqueMayorPares = 1;

	        int mayorSecuenciaPares = -1;

	        int bloqueMasCercano = 1;
	        int sumaMasCercana = Integer.MAX_VALUE;

	        boolean existeCapicua = false;

	        for (int i = 0; i <= n; i++) {

	            boolean finBloque = false;

	            if (i == n) {
	                finBloque = true;
	            }
	            else if (datos[i] == 0) {

	                // Si el siguiente también es 0,
	                // el primero pertenece al bloque
	                if (i < n - 1 && datos[i + 1] == 0) {
	                    continue;
	                }
	                else {
	                    finBloque = true;
	                }
	            }

	            if (finBloque) {

	                int suma = 0;

	                int paresActuales = 0;
	                int maxPares = 0;

	                // Analizar bloque
	                for (int j = inicio; j < i; j++) {

	                    suma += datos[j];

	                    // Secuencia de pares
	                    if (datos[j] % 2 == 0) {

	                        paresActuales++;

	                        if (paresActuales > maxPares) {
	                            maxPares = paresActuales;
	                        }

	                    } else {
	                        paresActuales = 0;
	                    }
	                }

	                // Mayor secuencia de pares
	                if (maxPares > mayorSecuenciaPares) {

	                    mayorSecuenciaPares = maxPares;
	                    bloqueMayorPares = bloque;
	                }

	                // Suma más cercana a cero
	                if (Math.abs(suma) < Math.abs(sumaMasCercana)) {

	                    sumaMasCercana = suma;
	                    bloqueMasCercano = bloque;
	                }

	                // Verificar capicúa
	                boolean capicua = true;

	                int izquierda = inicio;
	                int derecha = i - 1;

	                while (izquierda < derecha) {

	                    if (datos[izquierda] != datos[derecha]) {
	                        capicua = false;
	                        break;
	                    }

	                    izquierda++;
	                    derecha--;
	                }

	                if (capicua && i > inicio) {
	                    existeCapicua = true;
	                }

	                bloque++;
	                inicio = i + 1;
	            }
	        }

	        System.out.println("\nBloque con mayor secuencia de pares: "
	                + bloqueMayorPares);

	        System.out.println("Longitud máxima de pares: "
	                + mayorSecuenciaPares);

	        System.out.println("Bloque con suma más cercana a cero: "
	                + bloqueMasCercano);

	        if (existeCapicua) {
	            System.out.println(
	                    "Existe al menos un bloque capicúa.");
	        } else {
	            System.out.println(
	                    "No existe ningún bloque capicúa.");
	        }

	        sc.close();
	    }
	}
