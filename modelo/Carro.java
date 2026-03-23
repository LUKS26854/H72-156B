package com.sgp.modelos;

public class Carro {

    private String modelo;
    private int ano;
    private double preco;

    public Carro(String modelo, int ano, double preco) {
        this.modelo = modelo;
        this.ano = ano;
        this.preco = preco;
    }

    public void mostrarDados() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
        System.out.println("Preço: R$ " + preco);
        System.out.println("-------------------------");
    }

    public String getModelo() {
        return modelo;
    }
}