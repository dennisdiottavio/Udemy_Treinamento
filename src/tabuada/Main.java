package tabuada;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        /*
         * EN: Creates the Scanner object to read the input data.
         * ES: Crea el objeto Scanner para leer los datos de entrada.
         */
        Scanner entrada = new Scanner(System.in);

        // EN: Prompts and reads the number | ES: Solicita y lee el número
        System.out.print("Digite um número para ver a tabuada: ");
        int numero = entrada.nextInt();

        // EN: Displays the multiplication table from 1 to 10
        // ES: Muestra la tabla de multiplicar del 1 al 10
        System.out.println("\n--- TABUADA DO " + numero + " ---");
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        // EN: Closes the Scanner | ES: Cierra el Scanner
        entrada.close();
    }

}