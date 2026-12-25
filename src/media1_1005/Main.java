package media1_1005;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        /*
         * PT: Cria o objeto Scanner para ler os dados de entrada.
         * EN: Creates the Scanner object to read the input data.
         * ES: Crea el objeto Scanner para leer los datos de entrada.
         * IT: Crea l'oggetto Scanner per leggere i dati di input.
         */
        Scanner entrada = new Scanner(System.in);

        // PT: Define os pesos das notas | EN: Defines the grade weights
        // ES: Define los pesos de las notas | IT: Definisce i pesi dei voti
        final double PESO_A = 3.5;
        final double PESO_B = 7.5;
        final double SOMA_PESOS = PESO_A + PESO_B;

        // PT: Solicita e lê a primeira nota | EN: Prompts and reads the first grade
        // ES: Solicita y lee la primera nota | IT: Richiede e legge il primo voto
        System.out.print("Digite a primeira nota (A): ");
        double a = entrada.nextDouble();

        // PT: Solicita e lê a segunda nota | EN: Prompts and reads the second grade
        // ES: Solicita y lee la segunda nota | IT: Richiede e legge il secondo voto
        System.out.print("Digite a segunda nota (B): ");
        double b = entrada.nextDouble();

        // PT: Calcula a média ponderada | EN: Calculates the weighted average
        // ES: Calcula el promedio ponderado | IT: Calcola la media ponderata
        double media = ((a * PESO_A) + (b * PESO_B)) / SOMA_PESOS;

        // PT: Exibe a média com 5 casas decimais | EN: Displays the average with 5 decimal places
        // ES: Muestra el promedio con 5 decimales | IT: Mostra la media con 5 cifre decimali
        System.out.printf("MEDIA = %.5f%n", media);

        // PT: Fecha o Scanner | EN: Closes the Scanner
        // ES: Cierra el Scanner | IT: Chiude lo Scanner
        entrada.close();
    }

}