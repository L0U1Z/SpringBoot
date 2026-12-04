package com.produto.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.produto.api.model.Funcionarios;
import com.produto.api.repository.FuncionariosRepository;

@RestController
@RequestMapping("/api/funcionarios")
public class FuncionariosController {

    @Autowired
    private FuncionariosRepository funcionariosRepository;

    @GetMapping
    public List<Funcionarios> listar() {
        return funcionariosRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Funcionarios> buscarPorId(@PathVariable Long id) {
        return funcionariosRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Funcionarios> cadastrar(@RequestBody Funcionarios funcionarios) {
        Funcionarios salvo = funcionariosRepository.save(funcionarios);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Funcionarios> alterar(@PathVariable Long id, @RequestBody Funcionarios dados) {
        return funcionariosRepository.findById(id)
                .map(existente -> {
                    existente.setNome(dados.getNome());
                    existente.setCargo(dados.getCargo());
                    existente.setEmail(dados.getEmail());
                    existente.setSalario(dados.getSalario());
                    Funcionarios atualizado = funcionariosRepository.save(existente);
                    return ResponseEntity.ok(atualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!funcionariosRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        funcionariosRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
