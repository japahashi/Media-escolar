package br.senai.jandira.alunos;

import br.senai.jandira.alunos.model.CalculadoraDeMediaEscolar;

public class MediaEscolarApp {
    public static void main(String[] args) {

        System.out.println("CALCULO DE MÉDIA ESCOLAR");
        CalculadoraDeMediaEscolar calculadora = new CalculadoraDeMediaEscolar();
        calculadora.ObterDados();

    }
}
