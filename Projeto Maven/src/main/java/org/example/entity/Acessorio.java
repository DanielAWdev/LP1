package org.example.entity;

public class Acessorio {
    private int id;
    private String nome;
    private String material;
    private double preco;

    public Acessorio(String nome, String material, double preco) {
        this(0, nome, material, preco);
    }

    public Acessorio(int id, String nome, String material, double preco) {
        this.id = id;
        this.nome = nome;
        this.material = material;
        this.preco = preco;
    
    }
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getMaterial() { return material; }
    public double getPreco() { return preco; }
}