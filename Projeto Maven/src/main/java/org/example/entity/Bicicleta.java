package org.example.entity;

public class Bicicleta {
    private int id;
    private String marca;
    private int marcha;
    private double velocidade;
    private String tipo;
    private double peso;

    public Bicicleta(String marca, int marcha, double velocidade, String tipo, double peso) {
        this(0, marca, marcha, velocidade, tipo, peso);
    }

    public Bicicleta(int id, String marca, int marcha, double velocidade, String tipo, double peso) {
        this.id = id;
        this.marca = marca;
        this.marcha = marcha;
        this.velocidade = velocidade;
        this.tipo = tipo;
        this.peso = peso;
    
    }
    public int getId() { return id; }
    public String getMarca() {
        return marca;
    }
    public int getMarcha() {
        return marcha;
    }
    public double getVelocidade() {
        return velocidade;
    }
    public String getTipo() {
        return tipo;
    }
    public double getPeso() {
        return peso;
    }
}