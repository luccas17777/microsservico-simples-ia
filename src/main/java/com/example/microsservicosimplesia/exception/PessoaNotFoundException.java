package com.example.microsservicosimplesia.exception;

public class PessoaNotFoundException extends RuntimeException {

    public PessoaNotFoundException(Long id) {
        super("Pessoa com id " + id + " não encontrada.");
    }
}
