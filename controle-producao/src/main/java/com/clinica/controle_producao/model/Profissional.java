package com.clinica.controle_producao.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "profissional")
public class Profissional {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id_profissional")
    private Long idProfissional;

    @Column(name = "nome_profissional", nullable = false)
    private String nomeProfissional;

    @Column(name = "especialidade", nullable = false)
    private String especialidade;

    public Object getNome() {
        
        throw new UnsupportedOperationException("Unimplemented method 'getNome'");
    }
    
    // 1 Profissional -> N Atendimentos
    @OneToMany(mappedBy = "profissional")
    private List<Atendimento> atendimentos;
    
}
