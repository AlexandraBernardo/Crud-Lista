package com.trabalho1.Lista.controller;

import org.springframework.web.bind.annotation.*;
import com.trabalho1.Lista.model.Aluno;
import com.trabalho1.Lista.service.AlunoService;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    
    @GetMapping
    public List<Aluno> listarTodos() {
        return AlunoService.listarTodos();
    }

    @PostMapping
    public Aluno criarAluno(@RequestBody Aluno aluno) {
        return AlunoService.adicionar(aluno);
    }

    
    @PutMapping("/{id}")
    public Aluno atualizarAluno(@PathVariable Long id, @RequestBody Aluno aluno) {
        return AlunoService.atualizar(id, aluno);
    }

    
    @DeleteMapping("/{id}")
    public void deletarAluno(@PathVariable Long id) {
        AlunoService.remover(id);
    }

    @GetMapping("/{id}")
    public Aluno obterAluno(@PathVariable Long id) {
        return AlunoService.buscarPorId(id);
    }
}
