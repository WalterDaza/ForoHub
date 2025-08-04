package com.challenge.foro_hub.mapper;


import com.challenge.foro_hub.model.Curso;
import com.challenge.foro_hub.model.dto.CursoDTO;
import org.springframework.stereotype.Component;

@Component
public class CursoMapper {

    public CursoDTO toDTO(Curso curso) {
        if (curso == null) return null;
        return new CursoDTO(
                curso.getId(),
                curso.getNombre(),
                curso.getCategoria()
        );
    }

    public Curso toEntity(CursoDTO dto) {
        if (dto == null) return null;

        Curso curso = new Curso();
        curso.setNombre(dto.nombre());
        curso.setCategoria(dto.categoria());

        // No seteamos ID manualmente porque lo genera la BD (autoincremental)
        return curso;
    }

}


