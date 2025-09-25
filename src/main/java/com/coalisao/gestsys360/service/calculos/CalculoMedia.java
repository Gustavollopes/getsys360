package com.coalisao.gestsys360.service.calculos;

import java.util.Scanner;

public class CalculoMedia {
    public static double Soma() {
        System.out.println("Digite a quantidade de notas que analisaremos hoje: ");

        Scanner notas = new Scanner(System.in);
        double numeros = notas.nextDouble();
        double media = 0;

        for (int i = 0; i < numeros; i++) {
            System.out.println("Insira a sua nota: ");
            double nota = notas.nextDouble();
            media = media + nota;

        }
        media = media / numeros;
        return media;
    }

    public static double Media(){

    }
}

