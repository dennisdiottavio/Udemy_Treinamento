package grenais_1131;

import java.util.Scanner; // EN: Import Scanner / ES: Importar Scanner / IT: Importa Scanner / PT: Importa Scanner

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); // EN: Input reader / ES: Lector / IT: Lettore / PT: Leitor de entrada

        int qtddGrenal = 0; // EN: Total matches / ES: Total partidos / IT: Totale partite / PT: Total de
                            // Grenais
        int vitoriasInter = 0; // EN: Inter wins / ES: Victorias Inter / IT: Vittorie Inter / PT: Vitórias do
                               // Inter
        int vitoriasGremio = 0; // EN: Gremio wins / ES: Victorias Gremio / IT: Vittorie Gremio / PT: Vitórias
                                // do Grêmio
        int empates = 0; // EN: Draws / ES: Empates / IT: Pareggi / PT: Empates
        int condicaoWhile; // EN: Continuation flag / ES: Continuar / IT: Continua / PT: Controle de novo
                           // Grenal

        do { // EN: Run at least once / ES: Al menos una vez / IT: Almeno una volta / PT:
             // Executa ao menos um Grenal
            int golsInter = entrada.nextInt(); // EN: Inter goals / ES: Goles Inter / IT: Gol Inter / PT: Gols do Inter
            int golsGremio = entrada.nextInt(); // EN: Gremio goals / ES: Goles Gremio / IT: Gol Gremio / PT: Gols do
                                                // Grêmio

            qtddGrenal++; // EN: Increment matches / ES: Incrementar / IT: Incrementa / PT: Incrementa
                          // contador de partidas

            if (golsInter > golsGremio) {
                vitoriasInter++; // EN: Inter won / ES: Ganó Inter / IT: Ha vinto Inter / PT: Soma vitória do
                                 // Inter
            } else if (golsInter < golsGremio) {
                vitoriasGremio++; // EN: Gremio won / ES: Ganó Gremio / IT: Ha vinto Gremio / PT: Soma vitória do
                                  // Grêmio
            } else {
                empates++; // EN: Match drawn / ES: Empate / IT: Pareggio / PT: Soma empate
            }

            System.out.println("Novo grenal (1-sim 2-nao)"); // EN: Beecrowd prompt / ES: Mensaje Beecrowd / IT:
                                                             // Messaggio Beecrowd / PT: Mensagem obrigatória do
                                                             // Beecrowd
            condicaoWhile = entrada.nextInt(); // EN: Read next choice / ES: Leer opción / IT: Leggi scelta / PT: Lê
                                               // opção (1 ou 2)
        } while (condicaoWhile == 1);

        System.out.println(qtddGrenal + " grenais"); // EN: Matches count / ES: Total partidos / IT: Totale partite /
                                                     // PT: Total de Grenais
        System.out.println("Inter:" + vitoriasInter); // EN: Check spacing / ES: Revisar formato / IT: Verifica formato
                                                      // / PT: Conferir formato exato do Beecrowd
        System.out.println("Gremio:" + vitoriasGremio); // EN: Check spacing / ES: Revisar formato / IT: Verifica
                                                        // formato / PT: Conferir formato exato do Beecrowd
        System.out.println("Empates:" + empates); // EN: Check spacing / ES: Revisar formato / IT: Verifica formato /
                                                  // PT: Conferir formato exato do Beecrowd

        if (vitoriasInter > vitoriasGremio) {
            System.out.println("Inter venceu mais"); // EN: Inter won more / ES: Inter ganó más / IT: Inter ha vinto di
                                                     // più / PT: Inter venceu mais
        } else if (vitoriasGremio > vitoriasInter) {
            System.out.println("Gremio venceu mais"); // EN: Gremio won more / ES: Gremio ganó más / IT: Gremio ha vinto
                                                      // di più / PT: Grêmio venceu mais
        } else {
            System.out.println("Nao houve vencedor"); // EN: No winner / ES: Sin ganador / IT: Nessun vincitore / PT:
                                                      // Sem vencedor no padrão do problema
        }

        entrada.close(); // EN: Close Scanner / ES: Cerrar Scanner / IT: Chiudi Scanner / PT: Fecha o
                         // Scanner
    }
}