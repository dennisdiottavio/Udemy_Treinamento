package area_do_circulo_1002;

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

        // PT: Define a constante PI | EN: Defines the PI constant
        // ES: Define la constante PI | IT: Definisce la costante PI
        final double PI = 3.14159;

        // PT: Solicita e lê o valor do raio | EN: Prompts and reads the radius value
        // ES: Solicita y lee el valor del radio | IT: Richiede e legge il valore del raggio
        System.out.print("Digite o valor do raio (use ponto para decimais): ");
        double raio = entrada.nextDouble();

        // PT: Calcula a área do círculo | EN: Calculates the area of the circle
        // ES: Calcula el área del círculo | IT: Calcola l'area del cerchio
        double area = PI * raio * raio;

        // PT: Exibe o resultado com 4 casas decimais | EN: Displays the result with 4 decimal places
        // ES: Muestra el resultado con 4 decimales | IT: Mostra il risultato con 4 cifre decimali
        System.out.printf("A=%.4f%n", area);

        // PT: Fecha o Scanner | EN: Closes the Scanner
        // ES: Cierra el Scanner | IT: Chiude lo Scanner
        entrada.close();
    }

}