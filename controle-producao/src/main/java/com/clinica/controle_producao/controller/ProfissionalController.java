
package com.clinica.controle_producao.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clinica.controle_producao.DTO.CreateProfissionalDTO;
import com.clinica.controle_producao.DTO.ProfissionalDTO;
import com.clinica.controle_producao.service.ProfissionalService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/profissional")
@RequiredArgsConstructor
public class ProfissionalController {

    private final ProfissionalService profissionalService;

    // Criar profissional
    @PostMapping
    public ResponseEntity<ProfissionalDTO> criar(
            @RequestBody CreateProfissionalDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(profissionalService.criarProfissional(dto));
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<ProfissionalDTO>> listar() {

        return ResponseEntity.ok(profissionalService.listarTodos());
    }

    // Buscar por ID
    @GetMapping("/id/{id}")
    public ResponseEntity<ProfissionalDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                profissionalService.buscarPorId(id));
    }

    // Buscar por especialidade
    @GetMapping("/especialidade/{especialidade}")
    public ResponseEntity<List<ProfissionalDTO>> buscarPorEspecialidade(
            @PathVariable String especialidade) {

        return ResponseEntity.ok(
                profissionalService.buscarPorEspecialidade(especialidade));
    }

    // Buscar por nome
    @GetMapping("/nome/{nomeProfissional}")
    public ResponseEntity<List<ProfissionalDTO>> buscarPorNome(
            @PathVariable String nomeProfissional) {

        return ResponseEntity.ok(
                profissionalService.buscarPorNome(nomeProfissional));
    }
}
