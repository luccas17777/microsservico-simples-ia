package com.example.microsservicosimplesia.service;

import com.example.microsservicosimplesia.dto.PessoaRequest;
import com.example.microsservicosimplesia.dto.PessoaResponse;
import com.example.microsservicosimplesia.entity.Pessoa;
import com.example.microsservicosimplesia.exception.PessoaNotFoundException;
import com.example.microsservicosimplesia.repository.PessoaRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PessoaService {

    private final PessoaRepository pessoaRepository;

    public PessoaService(PessoaRepository pessoaRepository) {
        this.pessoaRepository = pessoaRepository;
    }

    @Transactional(readOnly = true)
    public List<PessoaResponse> listar() {
        return pessoaRepository.findAll().stream().map(PessoaResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public PessoaResponse buscarPorId(Long id) {
        return PessoaResponse.from(buscarEntidade(id));
    }

    public PessoaResponse buscarPorEmail(String email){
        return PessoaResponse.from(pessoaRepository.findByEmail(email));
    }

    public PessoaResponse criar(PessoaRequest request) {
        Pessoa pessoa = new Pessoa();
        aplicarDados(pessoa, request);
        return PessoaResponse.from(pessoaRepository.save(pessoa));
    }

    public PessoaResponse atualizar(Long id, PessoaRequest request) {
        Pessoa pessoa = buscarEntidade(id);
        aplicarDados(pessoa, request);
        return PessoaResponse.from(pessoaRepository.save(pessoa));
    }

    public void excluir(Long id) {
        pessoaRepository.delete(buscarEntidade(id));
    }

    private Pessoa buscarEntidade(Long id) {
        return pessoaRepository.findById(id).orElseThrow(() -> new PessoaNotFoundException(id));
    }

    private void aplicarDados(Pessoa pessoa, PessoaRequest request) {
        pessoa.setNome(request.nome().trim());
        pessoa.setEmail(request.email().trim());
        pessoa.setTelefone(request.telefone().trim());
    }
}
