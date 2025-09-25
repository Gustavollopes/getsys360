package com.coalisao.gestsys360.service;

import java.util.*;
public class Main {
    public static void main(String[] args) {

        System.out.print("Digite o nome do Aluno: ");
        Scanner Entrada = new Scanner(System.in);
        String nomeDoAluno = Entrada.nextLine();
        System.out.println("O Nome do Aluno é: " + nomeDoAluno +"!");
        
        System.out.print("Digite o nome da matéria desejada: ");
        Scanner Materia = new Scanner(System.in);
        String MateriaDesejada = Materia.nextLine();
        System.out.println("A matéria desejada foi: "  + MateriaDesejada +"!");



        double media = Soma.Soma();
        System.out.println("Sua média é: " + media);
        Estudos.Media(media);
    }
}
