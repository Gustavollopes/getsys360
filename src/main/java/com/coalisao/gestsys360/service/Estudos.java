package com.coalisao.gestsys360.service;

import java.util.Scanner;

public class Estudos {
    public static void Media(double nota) {

        if ((nota >= 7) && (nota <= 10)) {
            System.out.print("o Aluno está Aprovado!");
        }

        else if (nota < 7) {
            System.out.print("O Aluno está Reprovado!");
        }
        else {
            System.out.print("Erro no sistema");
        }
    }
}
