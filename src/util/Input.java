package util;

import java.util.Scanner;

public class Input {
    private Scanner sc;

    public Input(Scanner sc) {
        this.sc = sc; // usa o Scanner da Main
    }

    public String lerString(String mensagem) {
        System.out.print(mensagem);
        return sc.nextLine();
    }

    public int lerInt(String mensagem) {
        System.out.print(mensagem);
        int valor = sc.nextInt();
        sc.nextLine(); // limpa buffer
        return valor;
    }
}
