package com.mycompany.miniestoque_matriz;

import java.util.Scanner;

public class MiniEstoque_Matriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] matriz = new String[3][4];

        matriz[0][0] = "Produto";
        matriz[0][1] = "Quantidade";
        matriz[0][2] = "Preco";
        matriz[0][3] = "Valor Total";

        for (int i = 1; i < matriz.length; i++) {
            System.out.println("Produto " + i + ":");
            System.out.print("Nome: ");
            matriz[i][0] = sc.next();

            System.out.print("Quantidade: ");
            int qtd = sc.nextInt();

            System.out.print("Preco: ");
            double preco = sc.nextDouble();

            double total = qtd * preco;

            matriz[i][1] = Integer.toString(qtd);
            matriz[i][2] = String.format("%.2f", preco);
            matriz[i][3] = String.format("%.2f", total);

            System.out.println();
        }

        System.out.println("Mini Sistema de Estoque");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%-15s", matriz[i][j]);
            }
            System.out.println();
        }
    }
}
