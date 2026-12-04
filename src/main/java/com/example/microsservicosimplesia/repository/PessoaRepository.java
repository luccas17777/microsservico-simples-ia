package com.example.microsservicosimplesia.repository;

import com.example.microsservicosimplesia.entity.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {

    Pessoa findByEmail(String email);
}
