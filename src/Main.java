import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

        // Ler quantidade de dias
        System.out.print("Digite a quantidade de dias de estudo (até 7): ");
        int dias = sc.nextInt();

        int[] horas = new int[dias];
        int total = 0;

        // Ler horas por dia
        System.out.println("Digite as horas de estudo em cada dia:");
        for (int i = 0; i < dias; i++) {
            horas[i] = sc.nextInt();
            total += horas[i];
        }

        // Calcular média
        double media = (double) total / dias;

        // Saída formatada
        System.out.println("Dias de estudo: " + dias);

        System.out.print("Horas: ");
        for (int h : horas) {
            System.out.print(h + " ");
        }
        System.out.println();

        System.out.println("Total: " + total + " horas");
        System.out.printf("Média: %.1f horas/dia%n", media);

        // Verificar meta
        if (total >= 20) {
            System.out.println("Meta atingida");
        } else {
            System.out.println("Meta não atingida");
        }



    }
}