package media2_1006;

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
        final double PESO_A = 2.0;
        final double PESO_B = 3.0;
        final double PESO_C = 5.0;
        final double SOMA_PESOS = PESO_A + PESO_B + PESO_C;

        // PT: Solicita e lê a primeira nota | EN: Prompts and reads the first grade
        // ES: Solicita y lee la primera nota | IT: Richiede e legge il primo voto
        System.out.print("Digite a primeira nota (A): ");
        double a = entrada.nextDouble();

        // PT: Solicita e lê a segunda nota | EN: Prompts and reads the second grade
        // ES: Solicita y lee la segunda nota | IT: Richiede e legge il secondo voto
        System.out.print("Digite a segunda nota (B): ");
        double b = entrada.nextDouble();

        // PT: Solicita e lê a terceira nota | EN: Prompts and reads the third grade
        // ES: Solicita y lee la tercera nota | IT: Richiede e legge il terzo voto
        System.out.print("Digite a terceira nota (C): ");
        double c = entrada.nextDouble();

        // PT: Calcula a média ponderada | EN: Calculates the weighted average
        // ES: Calcula el promedio ponderado | IT: Calcola la media ponderata
        double media = ((a * PESO_A) + (b * PESO_B) + (c * PESO_C)) / SOMA_PESOS;

        // PT: Exibe a média com 1 casa decimal | EN: Displays the average with 1 decimal place
        // ES: Muestra el promedio con 1 decimal | IT: Mostra la media con 1 cifra decimale
        System.out.printf("MEDIA = %.1f%n", media);

        // PT: Fecha o Scanner | EN: Closes the Scanner
        // ES: Cierra el Scanner | IT: Chiude lo Scanner
        entrada.close();
    }

}