package org.example.entity;

public class Cabelo {
    private int id;

    private String cor;
    private double comprimento;
    private String estilo;
    private String tipo;
    private String textura;

    public Cabelo(String cor, double comprimento, String estilo, String tipo, String textura) {
        this(0, cor, comprimento, estilo, tipo, textura);
    }

    public Cabelo(int id, String cor, double comprimento, String estilo, String tipo, String textura) {
        this.id = id;
        this.cor = cor;
        this.comprimento = comprimento;
        this.estilo = estilo;
        this.tipo = tipo;
        this.textura = textura;
    
    }
    public int getId() { return id; }
    public String getCor() {
        return cor;
    }
    public double getComprimento() {
        return comprimento;
    }
    public String getEstilo() {
        return estilo;
    }
    public String getTipo() {
        return tipo;
    }
    public String getTextura() {
        return textura;
    }
}