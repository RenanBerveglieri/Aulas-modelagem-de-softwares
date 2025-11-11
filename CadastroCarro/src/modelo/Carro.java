package modelo;

public class Carro {

    private String modelo, cor;
    private int ano;
    private double preco;

// Construtor da classe
    public Carro() {
    }

    public Carro(String modelo, double preco) {

    }

    public Carro(String modelo, String cor, int ano, double preco) {
        this.ano = ano;
        this.cor = cor;
        this.modelo = modelo;
        this.preco = preco;
    }

    //Métodos acessores
    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

}
