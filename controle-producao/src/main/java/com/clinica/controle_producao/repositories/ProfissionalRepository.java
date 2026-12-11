package com.clinica.controle_producao.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.clinica.controle_producao.model.Profissional;

@Repository
public interface ProfissionalRepository extends JpaRepository<Profissional, Long>{
    
    Optional<Profissional> findByIdProfissional(Long idProfissional);

    List<Profissional> findByEspecialidadeIgnoreCase(String especialidade);

    List<Profissional> findByNomeProfissionalContainingIgnoreCase(String nomeProfissional);

}
