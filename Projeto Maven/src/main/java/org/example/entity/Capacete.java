package org.example.entity;

public class Capacete {
    private int id;
    private String marca;
    private String tamanho;
    private boolean comVisor;

    public Capacete(String marca, String tamanho, boolean comVisor) {
        this(0, marca, tamanho, comVisor);
    }

    public Capacete(int id, String marca, String tamanho, boolean comVisor) {
        this.id = id;
        this.marca = marca;
        this.tamanho = tamanho;
        this.comVisor = comVisor;
    
    }
    public int getId() { return id; }
    public String getMarca() { return marca; }
    public String getTamanho() { return tamanho; }
    public boolean isComVisor() { return comVisor; }
}