package com.challenge.foro_hub.model.dto;

import com.challenge.foro_hub.model.enums.Categoria;

public record CursoDTO(
        Long id,
        String nombre,
        Categoria categoria
) {
}
