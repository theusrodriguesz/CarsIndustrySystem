package app;

import java.util.Scanner;
import util.Output;
import util.Input;
import fabrica.Fabrica;

public class FabricaApplication {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Output output = new Output();
        Input input = new Input(sc); // nossa classe de input
        Fabrica fabrica = new Fabrica();

        int opcao;
        do {
            opcao = output.mostrarMenu(sc);

            switch(opcao) {
                case 1:
                    String modeloE = input.lerString("Modelo: ");
                    String corE = input.lerString("Cor: ");
                    int anoE = input.lerInt("Ano: ");
                    int autonomia = input.lerInt("Autonomia (km): ");
                    fabrica.fabricarCarroEletrico(modeloE, corE, anoE, autonomia);
                    break;
                case 2:
                    String modeloS = input.lerString("Modelo: ");
                    String corS = input.lerString("Cor: ");
                    int anoS = input.lerInt("Ano: ");
                    int potencia = input.lerInt("Potência (cv): ");
                    fabrica.fabricarCarroEsportivo(modeloS, corS, anoS, potencia);
                    break;
                case 3:
                    fabrica.listarCarros();
                    break;
                case 4:
                    fabrica.testarCarros();
                    break;
                case 5:
                    System.out.println("Saindo do programa...");
                    break;
                default:
                    output.opcoesInvalida();
            }

            System.out.println(); // espaço entre iterações
        } while(opcao != 5);

        sc.close();
    }
}
