package model;

public class Carro {

    private String modelo;
    private String cor;
    private int ano;
    private double preco;

 
    public Carro() {
        this.modelo = "";
        this.cor = "";
        this.ano = 0;
        this.preco = 0;
    }

    public Carro(String modelo, String cor, int ano, double preco) {
        this.modelo = modelo;
        this.cor = cor;
        setAno(ano);
        setPreco(preco);
    }

    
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
        if (ano > 1900) {
            this.ano = ano;
        } else {
            System.out.println("Ano inválido");
        }
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco > 0) {
            this.preco = preco;
        } else {
            System.out.println("Preço inválido");
        }
    }

    public void aplicarDesconto(double valor) {
        this.preco = this.preco - valor;
    }

    public String verificarLuxo() {
        if (preco > 500000) {
            return "Carro de luxo";
        }
        return "Carro comum";
    }

    @Override
    public String toString() {
        return "Modelo: " + modelo +
               "\nCor: " + cor +
               "\nAno: " + ano +
               "\nPreço: " + preco +
               "\nTipo: " + verificarLuxo();
    }
}