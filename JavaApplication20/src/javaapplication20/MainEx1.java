/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication20;

/**
 *
 * @author aluno.saolucas
 */
public class MainEx1 {

    public static void main(String[] args) {

        Aluno aluno = new Aluno();

        aluno.setNome("Carlos");
        aluno.setIdade(20);
        aluno.setMatricula("2025001");
        aluno.setCurso("Informática");

        aluno.exibirDados();
    }
}