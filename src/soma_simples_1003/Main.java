package soma_simples_1003;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // PT: Solicita e lê o primeiro valor inteiro | EN: Prompts and reads the first integer value
        // ES: Solicita y lee el primer valor entero | IT: Richiede e legge il primo valore intero
        System.out.print("Digite o primeiro número inteiro (A): ");
        int a = entrada.nextInt();

        // PT: Solicita e lê o segundo valor inteiro | EN: Prompts and reads the second integer value
        // ES: Solicita y lee el segundo valor entero | IT: Richiede e legge il secondo valore intero
        System.out.print("Digite o segundo número inteiro (B): ");
        int b = entrada.nextInt();

        // PT: Calcula a soma dos valores | EN: Calculates the sum of the values
        // ES: Calcula la suma de los valores | IT: Calcola la somma dei valori
        int soma = a + b;

        // PT: Exibe o resultado formatado | EN: Displays the formatted result
        // ES: Muestra el resultado formateado | IT: Mostra il risultato formattato
        System.out.println("SOMA = " + soma);

        // PT: Fecha o Scanner | EN: Closes the Scanner
        // ES: Cierra el Scanner | IT: Chiude lo Scanner
        entrada.close();
    }

}