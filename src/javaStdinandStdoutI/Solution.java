// Pacote local onde o arquivo está organizado (útil para o seu repositório único no GitHub).
package javaStdinandStdoutI;

// Importa a classe Scanner para ler dados da entrada padrão (stdin).
import java.util.Scanner;

// Classe do exercício (no editor do HackerRank costuma ser exigido o nome Solution).
public class Solution {

    // Ponto de entrada principal do programa.
    public static void main(String[] args) {
        // Instancia o Scanner ligado ao fluxo de entrada padrão (System.in).
        Scanner scanner = new Scanner(System.in);

        // Lê três números inteiros enviados na entrada (um por linha ou separados por
        // espaço).
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        // Imprime cada inteiro na saída padrão (stdout), um por linha.
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        // Fecha o Scanner após o uso para liberar o recurso.
        scanner.close();
    }
}