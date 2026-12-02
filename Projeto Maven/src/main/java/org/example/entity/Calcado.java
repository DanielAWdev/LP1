package org.example.entity;

public class Calcado {
    private int id;
    private String modelo;
    private int numeracao;
    private double preco;
    private String cor;

    public Calcado(String modelo, int numeracao, double preco, String cor) {
        this(0, modelo, numeracao, preco, cor);
    }

    public Calcado(int id, String modelo, int numeracao, double preco, String cor) {
        this.id = id;
        this.modelo = modelo;
        this.numeracao = numeracao;
        this.preco = preco;
        this.cor = cor;
    
    }
    public int getId() { return id; }
    public String getModelo() { return modelo; }
    public int getNumeracao() { return numeracao; }
    public double getPreco() { return preco; }
    public String getCor() { return cor; }
}