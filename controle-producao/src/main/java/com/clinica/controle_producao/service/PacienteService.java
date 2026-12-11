
package com.clinica.controle_producao.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.clinica.controle_producao.DTO.CreatePacienteDTO;
import com.clinica.controle_producao.DTO.PacienteDTO;
import com.clinica.controle_producao.model.Paciente;
import com.clinica.controle_producao.repositories.PacienteRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    // Criar paciente
    public PacienteDTO criarPaciente(CreatePacienteDTO dto) {

        if (dto == null || !StringUtils.hasText(dto.getNomePaciente())) {
            throw new IllegalArgumentException("Nome do paciente é obrigatório");
        }

        Paciente paciente = Paciente.builder()
                .nomePaciente(dto.getNomePaciente().trim())
                .tea(dto.isTea())
                .build();

        Paciente salvo = pacienteRepository.save(paciente);

        return toDTO(salvo);
    }

    // Buscar paciente por ID
    public PacienteDTO buscarPorId(Long idPaciente) {

        Paciente paciente = pacienteRepository.findByIdPaciente(idPaciente)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));

        return toDTO(paciente);
    }

    // Listar todos os pacientes
    public List<PacienteDTO> listarTodos() {

        return pacienteRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // Buscar paciente por nome
    public PacienteDTO buscarPorNome(String nome) {

        Paciente paciente = pacienteRepository.findByNomePacienteIgnoreCase(nome)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));

        return toDTO(paciente);
    }

    // Buscar pacientes por TEA
    public List<PacienteDTO> buscarPorTea(boolean tea) {

        return pacienteRepository.findByTea(tea)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // Conversão Entity -> DTO
    private PacienteDTO toDTO(Paciente paciente) {

        return PacienteDTO.builder()
                .idPaciente(paciente.getIdPaciente())
                .nomePaciente(paciente.getNomePaciente())
                .tea(paciente.isTea())
                .build();
    }
}
