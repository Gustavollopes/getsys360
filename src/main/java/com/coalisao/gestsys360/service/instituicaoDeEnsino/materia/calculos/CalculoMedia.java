package com.coalisao.gestsys360.service.instituicaoDeEnsino.materia.calculos;

import com.coalisao.gestsys360.service.instituicaoDeEnsino.materia.Materia;

public class CalculoMedia {
    Avaliacoes avaliacoes;
    Materia materia;

    public static double Soma() {
        double media = 0;
        double nota = 0;
        for (int i = 0; i < avaliacoes.exercicio; i++) {

            media = media + avaliacoes.exercicio;

        }
        media = media / nota;
        return media;
    }

}
//travei com os problemas de conceitos a serem aplicados