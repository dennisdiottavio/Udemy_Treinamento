package produto_simples_1004;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        /*
         * PT: Cria o objeto Scanner para ler os dados de entrada.
         * EN: Creates the Scanner object to read the input data.
         * ES: Crea el objeto Scanner para leer los datos de entrada.
         * IT: Crea l'oggetto Scanner per leggere i dati di input.
         */
        Scanner entrada = new Scanner(System.in);

        // PT: Solicita e lê o primeiro valor inteiro | EN: Prompts and reads the first integer value
        // ES: Solicita y lee el primer valor entero | IT: Richiede e legge il primo valore intero
        System.out.print("Digite o primeiro valor inteiro (A): ");
        int a = entrada.nextInt();

        // PT: Solicita e lê o segundo valor inteiro | EN: Prompts and reads the second integer value
        // ES: Solicita y lee el segundo valor entero | IT: Richiede e legge il secondo valore intero
        System.out.print("Digite o segundo valor inteiro (B): ");
        int b = entrada.nextInt();

        // PT: Calcula o produto dos valores | EN: Calculates the product of the values
        // ES: Calcula el producto de los valores | IT: Calcola il prodotto dei valori
        int prod = a * b;

        // PT: Exibe o resultado formatado | EN: Displays the formatted result
        // ES: Muestra el resultado formateado | IT: Mostra il risultato formattato
        System.out.println("PROD = " + prod);

        // PT: Fecha o Scanner | EN: Closes the Scanner
        // ES: Cierra el Scanner | IT: Chiude lo Scanner
        entrada.close();
    }

}