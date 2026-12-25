package diferenca_1007;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        /*
         * EN: Creates the Scanner object to read the input data.
         * ES: Crea el objeto Scanner para leer los datos de entrada.
         */
        Scanner entrada = new Scanner(System.in);

        // EN: Prompts and reads the value of A | ES: Solicita y lee el valor de A
        System.out.print("Digite o primeiro valor inteiro (A): ");
        int a = entrada.nextInt();

        // EN: Prompts and reads the value of B | ES: Solicita y lee el valor de B
        System.out.print("Digite o segundo valor inteiro (B): ");
        int b = entrada.nextInt();

        // EN: Prompts and reads the value of C | ES: Solicita y lee el valor de C
        System.out.print("Digite o terceiro valor inteiro (C): ");
        int c = entrada.nextInt();

        // EN: Prompts and reads the value of D | ES: Solicita y lee el valor de D
        System.out.print("Digite o quarto valor inteiro (D): ");
        int d = entrada.nextInt();

        // EN: Calculates the difference of the products | ES: Calcula la diferencia de los productos
        int diferenca = (a * b) - (c * d);

        // EN: Displays the formatted result | ES: Muestra el resultado formateado
        System.out.println("DIFERENCA = " + diferenca);

        // EN: Closes the Scanner | ES: Cierra el Scanner
        entrada.close();
    }

}