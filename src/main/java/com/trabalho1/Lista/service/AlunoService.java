package com.trabalho1.Lista.service;

import com.trabalho1.Lista.model.Aluno;

import java.util.ArrayList;
import java.util.List;

public class AlunoService {
    private static List<Aluno> chamada = new ArrayList<>();

    public static List<Aluno> listarTodos(){
        return chamada;
    };

    public static Aluno buscarPorId(Long id){
        Aluno saida = null;
        for (Aluno aluno : chamada) {
            if(aluno.getId() == id){
                saida = aluno;
                
            }
        }
        return saida;
    };

    public static Aluno adicionar(Aluno aluno) {
        chamada.add(aluno);
        return aluno;
    }

    public static Aluno atualizar(Long id, Aluno alunoAtualizado) {
        for (int i = 0; i < chamada.size(); i++) {
            if (chamada.get(i).getId().equals(id)) {
                chamada.set(i, alunoAtualizado);
                return alunoAtualizado;
            }
        }
        return null;
    }

    public static void remover(Long id) {
        chamada.removeIf(aluno -> aluno.getId().equals(id));
    }
}
