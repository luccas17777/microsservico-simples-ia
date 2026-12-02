package com.example.microsservicosimplesia.dto;

import com.example.microsservicosimplesia.entity.Pessoa;

public record PessoaResponse(Long id, String nome, String email, String cidade) {

    public static PessoaResponse from(Pessoa pessoa) {
        return new PessoaResponse(pessoa.getId(), pessoa.getNome(), pessoa.getEmail(), pessoa.getCidade());
    }
}
