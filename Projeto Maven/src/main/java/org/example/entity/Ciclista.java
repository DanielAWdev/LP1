package org.example.entity;

public class Ciclista {
    private int id;
    private String nome;
    private int idade;
    private double quilometragemTotal;

    public Ciclista(String nome, int idade, double quilometragemTotal) {
        this(0, nome, idade, quilometragemTotal);
    }

    public Ciclista(int id, String nome, int idade, double quilometragemTotal) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.quilometragemTotal = quilometragemTotal;
    
    }
    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public double getQuilometragemTotal() { return quilometragemTotal; }
}