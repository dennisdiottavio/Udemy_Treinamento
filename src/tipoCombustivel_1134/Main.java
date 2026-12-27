package tipoCombustivel_1134;

import java.util.Scanner; // EN: Import Scanner / ES: Importar Scanner / IT: Importa Scanner / PT: Importa Scanner

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); // EN: Input reader / ES: Lector / IT: Lettore / PT: Leitor de entrada
        int[] contadores; // EN: Declare array / ES: Declarar arreglo / IT: Dichiara array / PT: Declara o
                          // vetor
        contadores = new int[3]; // EN: Allocate 3 slots / ES: Reservar 3 espacios / IT: Alloca 3 slot / PT:
                                 // Aloca 3 posições (0=Álcool, 1=Gasolina, 2=Diesel)

        while (entrada.hasNextInt()) { // EN: Read while int exists / ES: Leer enteros / IT: Leggi interi / PT: Lê
                                       // enquanto houver inteiro
            int codigo = entrada.nextInt(); // EN: Fuel code / ES: Código / IT: Codice / PT: Código do combustível

            if (codigo == 4) {
                break; // EN: Stop on 4 / ES: Salir en 4 / IT: Esci su 4 / PT: Encerra ao ler 4
            }

            switch (codigo) {
                case 1:
                    contadores[0]++; // EN: Alcohol count / ES: Alcohol / IT: Alcol / PT: Incrementa Álcool
                    break;
                case 2:
                    contadores[1]++; // EN: Gasoline count / ES: Gasolina / IT: Benzina / PT: Incrementa Gasolina
                    break;
                case 3:
                    contadores[2]++; // EN: Diesel count / ES: Diesel / IT: Diesel / PT: Incrementa Diesel
                    break;
                default:
                    break; // EN: Ignore invalid / ES: Ignorar inválido / IT: Ignora non valido / PT:
                           // Ignora códigos fora de 1..4
            }
        }

        System.out.println("MUITO OBRIGADO"); // EN: Header / ES: Encabezado / IT: Intestazione / PT: Cabeçalho
                                              // obrigatório
        System.out.println("Alcool: " + contadores[0]); // EN: Alcohol total / ES: Total Alcohol / IT: Totale Alcol /
                                                        // PT: Total de Álcool
        System.out.println("Gasolina: " + contadores[1]); // EN: Gasoline total / ES: Total Gasolina / IT: Totale
                                                          // Benzina / PT: Total de Gasolina
        System.out.println("Diesel: " + contadores[2]); // EN: Diesel total / ES: Total Diesel / IT: Totale Diesel / PT:
                                                        // Total de Diesel

        entrada.close(); // EN: Close Scanner / ES: Cerrar Scanner / IT: Chiudi Scanner / PT: Fecha o
                         // Scanner
    }
}