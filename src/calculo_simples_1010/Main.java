package calculo_simples_1010;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        /*
         * EN: Creates the Scanner object to read the input data.
         * ES: Crea el objeto Scanner para leer los datos de entrada.
         */
        Scanner entrada = new Scanner(System.in);

        // EN: Prompts and reads data for item 1 | ES: Solicita y lee los datos de la
        // pieza 1
        System.out.print("Digite o código da peça 1: ");
        int cod1 = entrada.nextInt();

        System.out.print("Digite a quantidade de peças 1: ");
        int numPeca1 = entrada.nextInt();

        System.out.print("Digite o valor unitário da peça 1: ");
        double valor1 = entrada.nextDouble();

        // EN: Prompts and reads data for item 2 | ES: Solicita y lee los datos de la
        // pieza 2
        System.out.print("Digite o código da peça 2: ");
        int cod2 = entrada.nextInt();

        System.out.print("Digite a quantidade de peças 2: ");
        int numPeca2 = entrada.nextInt();

        System.out.print("Digite o valor unitário da peça 2: ");
        double valor2 = entrada.nextDouble();

        // EN: Calculates the total amount to pay | ES: Calcula el valor total a pagar
        double totalPeca1 = numPeca1 * valor1;
        double totalPeca2 = numPeca2 * valor2;
        double valorPagar = totalPeca1 + totalPeca2;

        // EN: Displays the summary and formatted total | ES: Muestra el resumen y el
        // total formateado
        System.out.println("\n--- RESUMO ---");
        System.out.printf("Peça %d: %d x R$ %.2f = R$ %.2f%n", cod1, numPeca1, valor1, totalPeca1);
        System.out.printf("Peça %d: %d x R$ %.2f = R$ %.2f%n", cod2, numPeca2, valor2, totalPeca2);
        System.out.printf("VALOR A PAGAR: R$ %.2f%n", valorPagar);

        // EN: Closes the Scanner | ES: Cierra el Scanner
        entrada.close();
    }

}