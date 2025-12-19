package tabuada;

import java.util.Scanner;
import java.util.function.Consumer;

public class TabuadaApp {
    private Scanner sc;

    public TabuadaApp(Scanner sc) {
        this.sc = sc;
    }

    public void iniciarTabuada() {
        while (true) {
            System.out.println("Digite um número que deseja calcular sua tabuada: ");
            while(!sc.hasNextInt()) {
                System.out.println("Isso não é um número!");
                sc.next();
            }
            int num = sc.nextInt();
            calcularTabuada.accept(num);
            System.out.println("Aperte Enter para continuer ou digite Sair para sair.");
            sc.nextLine();
            String out = sc.nextLine().toLowerCase();

            if (out.equals("sair")) break;
        }
        System.out.println("Obrigado, volte sempre!");
    }

    private static final Consumer<Integer> calcularTabuada = num -> {
        int i = 1;
        while(i <= 10) {
            System.out.printf("%d X %d = %d\n", num, i, (num * i));
            i++;
        }
    };
}
