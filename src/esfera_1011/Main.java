package esfera_1011;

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

        // EN: Prompts and reads the radius value | ES: Solicita y lee el valor del
        // radio
        System.out.print("Digite o valor do raio: ");
        double raio = entrada.nextDouble();

        // EN: Calculates the volume of the sphere using Math.PI: V = (4.0 / 3.0) * PI *
        // R^3
        // ES: Calcula el volumen de la esfera usando Math.PI: V = (4.0 / 3.0) * PI *
        // R^3
        double volume = (4.0 / 3.0) * Math.PI * Math.pow(raio, 3);

        // EN: Displays the formatted result | ES: Muestra el resultado formateado
        System.out.printf("VOLUME = %.3f%n", volume);

        // EN: Closes the Scanner | ES: Cierra el Scanner
        entrada.close();
    }

}