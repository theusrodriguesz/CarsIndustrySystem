package modelos;

public class CarroEletrico extends Carro {
    private int autonomiaBateria;

    public CarroEletrico(String modelo, String cor, int ano, int autonomiaBateria) {
        super(modelo, cor, ano);
        this.autonomiaBateria = autonomiaBateria;
    }

    @Override
    public void acelerar() {
        System.out.println(modelo + " está acelerando silenciosamente!");
    }

    public void carregarBateria() {
        System.out.println(modelo + " está carregando a bateria.");
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Autonomia: " + autonomiaBateria + " km");
    }
}
