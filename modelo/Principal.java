package com.sgp;

import java.util.ArrayList;
import java.util.Scanner;
import com.sgp.modelos.Carro;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Carro> carros = new ArrayList<>();

        int opcao = 0;

        while (opcao != 4) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar carro");
            System.out.println("2 - Listar carros");
            System.out.println("3 - Buscar carro por modelo");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Digite o modelo: ");
                    String modelo = sc.nextLine();

                    System.out.print("Digite o ano: ");
                    int ano = sc.nextInt();

                    System.out.print("Digite o preço: ");
                    double preco = sc.nextDouble();
                    sc.nextLine();

                    Carro c = new Carro(modelo, ano, preco);
                    carros.add(c);

                    System.out.println("Carro cadastrado com sucesso!");
                    break;

                case 2:
                    if (carros.size() == 0) {
                        System.out.println("Nenhum carro cadastrado.");
                    } else {
                        for (Carro carro : carros) {
                            carro.mostrarDados();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite o modelo para buscar: ");
                    String busca = sc.nextLine();

                    boolean encontrado = false;

                    for (Carro carro : carros) {
                        if (carro.getModelo().equalsIgnoreCase(busca)) {
                            carro.mostrarDados();
                            encontrado = true;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Carro não encontrado.");
                    }
                    break;

                case 4:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }

        sc.close();
    }
}