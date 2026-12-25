package salario_1008;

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

        // EN: Prompts and reads the employee number | ES: Solicita y lee el número del empleado
        System.out.print("Digite o número do funcionário: ");
        int employeeCode = entrada.nextInt();

        // EN: Prompts and reads the hours worked | ES: Solicita y lee las horas trabajadas
        System.out.print("Digite o número de horas trabalhadas: ");
        int hoursWorked = entrada.nextInt();

        // EN: Prompts and reads the hourly rate | ES: Solicita y lee el valor por hora
        System.out.print("Digite o valor que recebe por hora: ");
        double valuePerHour = entrada.nextDouble();

        // EN: Calculates the total salary | ES: Calcula el salario total
        double totalSalary = hoursWorked * valuePerHour;

        // EN: Displays the formatted results | ES: Muestra los resultados formateados
        System.out.println("NUMBER = " + employeeCode);
        System.out.printf("SALARY = U$ %.2f%n", totalSalary);

        // EN: Closes the Scanner | ES: Cierra el Scanner
        entrada.close();
    }

}