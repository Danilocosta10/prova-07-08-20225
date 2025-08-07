/******************************************************************************

Welcome to GDB Online.
  GDB online is an online compiler and debugger tool for C, C++, Python, PHP, Ruby, 
  C#, OCaml, VB, Perl, Swift, Prolog, Javascript, Pascal, COBOL, HTML, CSS, JS
  Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/

import java.util.Scanner;

public class Main {

    // Classe interna Sensor
    static class Sensor {
        String local;
        double temperatura;

        Sensor(String local, double temperatura) {
            this.local = local;
            this.temperatura = temperatura;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Sensor[] sensores = new Sensor[5];
        double somaTemperaturas = 0;

        // Leitura dos dados dos 5 sensores
        for (int i = 0; i < sensores.length; i++) {
            System.out.println("Digite o local do sensor " + (i + 1) + ":");
            String local = scanner.nextLine();

            System.out.println("Digite a temperatura do sensor " + (i + 1) + ":");
            double temperatura = scanner.nextDouble();
            scanner.nextLine(); // Limpa o buffer do Scanner

            sensores[i] = new Sensor(local, temperatura);
            somaTemperaturas += temperatura;
        }

        // Exibindo sensores com temperatura acima de 30°C
        System.out.println("\nSensores com temperatura acima de 30°C:");
        for (int i = 0; i < sensores.length; i++) {
            if (sensores[i].temperatura > 30.0) {
                System.out.println("Local: " + sensores[i].local + 
                                   " | Temperatura: " + sensores[i].temperatura + "°C");
            }
        }

        // Calculando e exibindo média
        double media = somaTemperaturas / sensores.length;
        System.out.printf("\nMédia de temperatura: %.2f°C\n", media);

        scanner.close();
    }
}
