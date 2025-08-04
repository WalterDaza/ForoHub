package com.challenge.foro_hub.model.dto;

import com.challenge.foro_hub.model.Usuario;

import java.time.LocalDateTime;

public record TopicoDTO (
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaDeCreacion,
        UsuarioDTO autor,
        CursoDTO curso
) {
}
