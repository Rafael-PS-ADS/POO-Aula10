package com.mycompany.aula10.escola;

public class Professor extends PessoaEscola{
    public Professor(String nome){
        super("prof. " + nome);
    }

    public void setNome(String nome){
        this.nome = "prof. " + nome;
    }
}
