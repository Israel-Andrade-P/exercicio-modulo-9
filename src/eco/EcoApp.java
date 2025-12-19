package eco;

import java.util.Scanner;

public class EcoApp {
    private Scanner sc;

    public EcoApp(Scanner sc) {
        this.sc = sc;
    }

    public void iniciarApp() {
        boolean isRunning = true;
        do {
            System.out.println("Aperte 1 para continuar ou 2 para sair: ");
            String out = sc.nextLine().toLowerCase();
            switch (out) {
                case "1" -> {
                    System.out.println("Digite uma palavra ou frase: ");
                    System.out.println(sc.nextLine());
                }
                case "2" -> {
                    isRunning = false;
                    System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
                }
                default -> System.out.println("Opção inválida");
            }
        }while(isRunning);
    }
}
