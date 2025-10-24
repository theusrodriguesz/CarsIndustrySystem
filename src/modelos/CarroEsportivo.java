package modelos;

public class CarroEsportivo extends Carro {
    private int potenciaMotor;

    public CarroEsportivo(String modelo, String cor, int ano, int potenciaMotor) {
        super(modelo, cor, ano);
        this.potenciaMotor = potenciaMotor;
    }

    @Override
    public void acelerar() {
        System.out.println(modelo + " está acelerando em modo turbo!");
    }

    public void ativarModoEsporte() {
        System.out.println(modelo + " ativou o modo esporte!");
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Potência: " + potenciaMotor + " cv");
    }
}
