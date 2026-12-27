// Define o pacote ao qual a classe pertence (deve corresponder à pasta switchExemplo).
package switchExemplo;

// Importa a classe Scanner para ler dados digitados pelo usuário no console.
import java.util.Scanner;

// Declaração da classe pública principal.
public class Main {

    // Ponto de entrada do programa Java.
    public static void main(String[] args) {
        // try-with-resources: cria o Scanner e garante que ele será fechado
        // automaticamente ao sair do bloco.
        try (Scanner scanner = new Scanner(System.in)) {
            // Solicita a entrada ao usuário sem quebrar a linha.
            System.out.print("Digite um número para sabermos o dia da semana: ");
            // Lê o próximo número inteiro digitado pelo teclado.
            int diaNumero = scanner.nextInt();

            // Estrutura condicional switch para mapear o número ao dia correspondente.
            switch (diaNumero) {
                case 1:
                    System.out.println("Domingo");
                    break; // Encerra o switch após executar este caso.
                case 2:
                    System.out.println("Segunda-feira");
                    break;
                case 3:
                    System.out.println("Terça-feira");
                    break;
                case 4:
                    System.out.println("Quarta-feira");
                    break;
                case 5:
                    System.out.println("Quinta-feira");
                    break;
                case 6:
                    System.out.println("Sexta-feira");
                    break;
                case 7:
                    System.out.println("Sábado");
                    break;
                default:
                    // Executado quando diaNumero não corresponde a nenhum case de 1 a 7.
                    System.out.println("Número inválido. Digite um valor de 1 a 7.");
                    break;
            }
        }
    }
}