// Define o pacote ao qual a classe pertence (organização lógica do projeto).
package verificarMaioridade;

// Importa Year para obter o ano atual do sistema de forma limpa.
import java.time.Year;
// Importa InputMismatchException para tratar entradas que não sejam números inteiros.
import java.util.InputMismatchException;
// Importa Scanner para ler a entrada do usuário pelo console.
import java.util.Scanner;

// Declaração da classe pública principal do programa.
public class Maioridade {

    /**
     * Valida se a idade informada é um valor possível.
     *
     * @param idade idade em anos inteiros
     * @throws IllegalArgumentException se a idade for negativa
     */
    private static void validarIdade(int idade) {
        if (idade < 0) {
            throw new IllegalArgumentException("A idade não pode ser negativa.");
        }
    }

    /**
     * Verifica se uma pessoa é maior ou menor de idade com base na idade informada.
     *
     * @param idade idade da pessoa em anos inteiros
     * @return mensagem indicando maioridade ou menoridade
     */
    public static String verificarMaioridade(int idade) {
        validarIdade(idade);

        // Limite legal adotado: 18 anos ou mais.
        if (idade >= 18) {
            return "Você é maior de idade.";
        }
        return "Você é menor de idade.";
    }

    /**
     * Calcula o ano aproximado de nascimento e o ano em que a pessoa completou
     * ou completará 18 anos (considerando apenas o ano civil atual).
     *
     * @param idade idade da pessoa em anos inteiros
     * @return resumo formatado com nascimento e ano da maioridade
     */
    public static String descreverAnoMaioridade(int idade) {
        validarIdade(idade);

        int anoAtual = Year.now().getValue();
        int anoNascimento = anoAtual - idade;
        int anoMaioridade = anoNascimento + 18;

        // Ajusta o verbo de acordo com a faixa etária.
        if (idade >= 18) {
            return "Você nasceu por volta de " + anoNascimento
                    + " e completou 18 anos em " + anoMaioridade + ".";
        }
        return "Você nasceu por volta de " + anoNascimento
                + " e completará 18 anos em " + anoMaioridade + ".";
    }

    // Ponto de entrada da aplicação Java.
    public static void main(String[] args) {
        // try-with-resources garante que o Scanner será fechado automaticamente.
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Digite sua idade: ");
            int idade = scanner.nextInt();

            String status = verificarMaioridade(idade);
            String resumoAnos = descreverAnoMaioridade(idade);

            System.out.println(status);
            System.out.println(resumoAnos);
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida: digite apenas um número inteiro.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}