package fabrica;

import modelos.Carro;
import modelos.CarroEletrico;
import modelos.CarroEsportivo;
import java.util.ArrayList;

public class Fabrica {
    private ArrayList<Carro> carros = new ArrayList<>();

    public void fabricarCarroEletrico(String modelo, String cor, int ano, int autonomia) {
        CarroEletrico ce = new CarroEletrico(modelo, cor, ano, autonomia);
        carros.add(ce);
        System.out.println(modelo + " foi fabricado e adicionado à lista!");
    }

    public void fabricarCarroEsportivo(String modelo, String cor, int ano, int potencia) {
        CarroEsportivo ce = new CarroEsportivo(modelo, cor, ano, potencia);
        carros.add(ce);
        System.out.println(modelo + " foi fabricado e adicionado à lista!");
    }

    public void listarCarros() {
        if (carros.isEmpty()) {
            System.out.println("Nenhum carro na fábrica!");
            return;
        }
        System.out.println("=== Lista de Carros ===");
        for (Carro c : carros) {
            c.exibirInfo();
            System.out.println("---------------------");
        }
    }

    public void testarCarros() {
        if (carros.isEmpty()) {
            System.out.println("Nenhum carro para testar!");
            return;
        }
        System.out.println("=== Teste dos Carros ===");
        for (Carro c : carros) {
            c.acelerar();
            System.out.println("---------------------");
        }
    }
}
