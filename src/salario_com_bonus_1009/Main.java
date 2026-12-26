package salario_com_bonus_1009;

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

        // EN: Defines the commission rate (15%) | ES: Define la tasa de comisión (15%)
        final double TAXA_COMISSAO = 0.15;

        // EN: Prompts and reads the salesperson's name | ES: Solicita y lee el nombre
        // del vendedor
        System.out.print("Digite o nome do vendedor: ");
        String nomeVendedor = entrada.nextLine();

        // EN: Prompts and reads the fixed salary | ES: Solicita y lee el salario fijo
        System.out.print("Digite o salário fixo: ");
        double salarioFixo = entrada.nextDouble();

        // EN: Prompts and reads the total sales in the month | ES: Solicita y lee el
        // total de ventas del mes
        System.out.print("Digite o total de vendas no mês: ");
        double totalVendasMes = entrada.nextDouble();

        // EN: Calculates the commission and the total salary | ES: Calcula la comisión
        // y el salario total
        double comissao = totalVendasMes * TAXA_COMISSAO;
        double totalAReceber = salarioFixo + comissao;

        // EN: Displays a summary using all declared and calculated variables
        // ES: Muestra un resumen usando todas las variables declaradas y calculadas
        System.out.println("\n--- RESUMO ---");
        System.out.printf("Vendedor: %s%n", nomeVendedor);
        System.out.printf("Salário fixo: R$ %.2f%n", salarioFixo);
        System.out.printf("Total de vendas: R$ %.2f%n", totalVendasMes);
        System.out.printf("Comissão (%.0f%%): R$ %.2f%n", TAXA_COMISSAO * 100, comissao);
        System.out.printf("TOTAL = R$ %.2f%n", totalAReceber);

        // EN: Closes the Scanner | ES: Cierra el Scanner
        entrada.close();
    }

}