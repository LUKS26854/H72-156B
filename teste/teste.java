package com.sgp.testes; 

import com.sgp.modelos.Carro;

public class Teste { 

    public static void main(String[] args) {
        
        Carro carroNulo = null;
        imprimirCarro(carroNulo);

       
        Carro carro = new Carro("Civic", 2022);
        carro.setPreco(95000.0);
        imprimirCarro(carro);

        
        Carro carroPadrao = new Carro();
        System.out.println("\nTestando construtor com valores padrão:");
        imprimirCarro(carroPadrao);

        
        Carro carroComPreco = new Carro("Corolla", 2023, 120000.0);
        System.out.println("\nTestando construtor com preço:");
        imprimirCarro(carroComPreco);

       
        carro.exibirInfo();

        
        System.out.println("Modelo (público): " + carro.getModelo());

        
        carro.setModelo("Gol");
        System.out.println("Modelo modificado (setter): " + carro.getModelo());

        
        carro.setAno(2020);
        System.out.println("Carro após modificações: " + carro.toString());
    }

    
    public static void imprimirCarro(Carro carro) {
        if (carro == null) {
            System.out.println("Carro não inicializado!");
            return;
        }
        System.out.println(carro);
        carro.exibirInfo();
    }
}