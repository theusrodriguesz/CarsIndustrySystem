package modelos;

public class Carro {
    protected String modelo;
    protected String cor;
    protected int ano;

    public Carro(String modelo, String cor, int ano) {
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
    }

    public void ligar() {
        System.out.println(modelo + " está ligado!");
    }

    public void acelerar() {
        System.out.println(modelo + " está acelerando!");
    }

    public void exibirInfo() {
        System.out.println("Modelo: " + modelo + " | Cor: " + cor + " | Ano: " + ano);
    }
}
