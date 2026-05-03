package me.dio.academia.digital.service;

import me.dio.academia.digital.entity.Aluno;

import java.util.List;

public interface AlunoService {

    Aluno criar(Aluno aluno);

    List<Aluno> listarTodos();

    Aluno buscarPorId(Long id);

    void deletar(Long id);
}