package com.challenge.foro_hub.model;

import com.challenge.foro_hub.model.enums.Categoria;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "cursos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    @Enumerated(EnumType.STRING)
    private Categoria categoria;
    @OneToMany(mappedBy = "curso", orphanRemoval = true, cascade = CascadeType.ALL)
    private List<Topico> topicos;
    @OneToMany(mappedBy = "curso", orphanRemoval = true, cascade = CascadeType.ALL)
    private List<Usuario> usuarios;

}
