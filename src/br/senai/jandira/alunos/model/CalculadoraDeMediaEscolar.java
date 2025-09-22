package br.senai.jandira.alunos.model;

import java.util.Scanner;

public class CalculadoraDeMediaEscolar {

    String nomeDoAluno;
    Double primeiraNota;
    Double segundaNota;
    Double terceiraNota;
    Double quartaNota;
    Double mediaFinal;
    String aprovacao;

    public void ObterDados(){
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o nome do aluno:");
        nomeDoAluno = leitor.nextLine();

        System.out.print("Sua primeira nota =");
        primeiraNota = leitor.nextDouble();

        System.out.print("Sua segunda nota =");
        segundaNota = leitor.nextDouble();

        System.out.print("Sua terceira nota =");
        terceiraNota = leitor.nextDouble();

        System.out.print("Sua quarta nota =");
        quartaNota = leitor.nextDouble();

        calcularMedia();
    }
    public void calcularMedia(){
        mediaFinal = (primeiraNota + segundaNota + terceiraNota + quartaNota) / 4;

        resultarMediaFinal();

    }
    public void resultarMediaFinal(){
        System.out.println("Sua média final é " + mediaFinal);

        calcularAprovacao();
    }
    public void calcularAprovacao(){

        if (mediaFinal >= 5.0) {
            aprovacao = "Aprovado(a)!";
        } else if (mediaFinal < 3.0) {
            aprovacao = "Reprovado";
        } else {
            aprovacao = "de Recuperação";
        }
        mostrarAprovacao();
    }
    public void mostrarAprovacao(){
        System.out.println("O(A) aluno(a) está " + aprovacao);

    }
}
