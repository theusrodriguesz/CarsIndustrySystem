package util;

import java.util.Scanner;

public class Output {

    private final String RESET = "\u001B[0m";
    private final String VERMELHO = "\u001B[31m";
    private final String VERDE = "\u001B[32m";
    private final String AMARELO = "\u001B[33m";
    private final String AZUL = "\u001B[34m";
    private final String ROXO = "\u001B[35m";
    private final String CIANO = "\u001B[36m";

    public int mostrarMenu(Scanner sc) {
        System.out.println(AZUL + "╔══════════════════════════════╗" + RESET);
        System.out.println(AZUL + "║      FÁBRICA DE CARROS       ║" + RESET);
        System.out.println(AZUL + "╠══════════════════════════════╣" + RESET);
        System.out.println(VERDE + "║ 1. Fabricar Carro Elétrico   ║" + RESET);
        System.out.println(VERDE + "║ 2. Fabricar Carro Esportivo  ║" + RESET);
        System.out.println(AMARELO + "║ 3. Listar Todos os Carros    ║" + RESET);
        System.out.println(CIANO + "║ 4. Testar Carros             ║" + RESET);
        System.out.println(ROXO + "║ 5. Sair                      ║" + RESET);
        System.out.println(AZUL + "╚══════════════════════════════╝" + RESET);
        System.out.print("Escolha uma opção: ");
        int opcao = sc.nextInt();
        sc.nextLine(); // limpa buffer
        return opcao;
    }

    public void opcoesInvalida() {
        System.out.println(VERMELHO + "Opção inválida, tente novamente!" + RESET);
    }
}
