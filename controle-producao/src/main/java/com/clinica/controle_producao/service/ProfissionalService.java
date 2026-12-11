
package com.clinica.controle_producao.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.clinica.controle_producao.DTO.CreateProfissionalDTO;
import com.clinica.controle_producao.DTO.ProfissionalDTO;
import com.clinica.controle_producao.model.Profissional;
import com.clinica.controle_producao.repositories.ProfissionalRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProfissionalService {

    private final ProfissionalRepository profissionalRepository;

    // Criar profissional
    public ProfissionalDTO criarProfissional(CreateProfissionalDTO dto) {

        if (dto == null
                || !StringUtils.hasText(dto.getNomeProfissional())
                || !StringUtils.hasText(dto.getEspecialidade())) {
            throw new IllegalArgumentException(
                    "Nome e especialidade são obrigatórios");
        }

        Profissional profissional = new Profissional();

        profissional.setNomeProfissional(dto.getNomeProfissional().trim());
        profissional.setEspecialidade(dto.getEspecialidade().trim());

        Profissional salvo = profissionalRepository.save(profissional);

        return toDTO(salvo);
    }

    // Buscar profissional por ID
    public ProfissionalDTO buscarPorId(Long idProfissional) {

        Profissional profissional = profissionalRepository
                .findByIdProfissional(idProfissional)
                .orElseThrow(() -> new RuntimeException(
                        "Profissional não encontrado"));

        return toDTO(profissional);
    }

    // Listar todos os profissionais
    public List<ProfissionalDTO> listarTodos() {

        return profissionalRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // Buscar profissionais por especialidade
    public List<ProfissionalDTO> buscarPorEspecialidade(
            String especialidade) {

        return profissionalRepository
                .findByEspecialidadeIgnoreCase(especialidade)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // Buscar profissionais por nome
    public List<ProfissionalDTO> buscarPorNome(String nomeProfissional) {

        return profissionalRepository
                .findByNomeProfissionalContainingIgnoreCase(nomeProfissional)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // Conversão Entity → DTO
    private ProfissionalDTO toDTO(Profissional profissional) {

        return ProfissionalDTO.builder()
                .idProfissional(profissional.getIdProfissional())
                .nomeProfissional(profissional.getNomeProfissional())
                .especialidade(profissional.getEspecialidade())
                .build();
    }
}
