package com.trabalho1.Lista.model;

public class Aluno {
    // Atributos da classe Aluno
    private Long id;
    private String nome;
    private String curso;

    // Construtor vazio (sem argumentos)
    public Aluno() {
    }

    // Construtor com todos os argumentos
    public Aluno(Long id, String nome, String curso) {
        this.id = id;
        this.nome = nome;
        this.curso = curso;
    }

    // Métodos Getters para acessar os atributos
    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCurso() {
        return curso;
    }

    // Métodos Setters para modificar os atributos
    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }
}
