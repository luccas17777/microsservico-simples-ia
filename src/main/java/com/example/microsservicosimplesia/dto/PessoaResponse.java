package com.example.microsservicosimplesia.dto;

import com.example.microsservicosimplesia.entity.Pessoa;

public record PessoaResponse(String nome, String email, String telefone) {

    public static PessoaResponse from(Pessoa pessoa) {
        return new PessoaResponse(pessoa.getNome(), pessoa.getEmail(), pessoa.getTelefone());
    }
}
