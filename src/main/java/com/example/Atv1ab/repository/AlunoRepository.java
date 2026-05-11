package com.example.Atv1ab.repository;

import com.example.Atv1ab.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    //Jpa gera automaticamente
    //save(), findAll(), findById()
    //deleteById


}
