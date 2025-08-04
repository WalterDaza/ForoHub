package com.challenge.foro_hub.mapper;

import com.challenge.foro_hub.model.Curso;
import com.challenge.foro_hub.model.Topico;
import com.challenge.foro_hub.model.Usuario;
import com.challenge.foro_hub.model.dto.CrearTopicoDTO;
import com.challenge.foro_hub.model.dto.TopicoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TopicoMapper {

    @Autowired
    private CursoMapper cursoMapper;

    @Autowired
    private UsuarioMapper usuarioMapper;

    public TopicoDTO toDTO(Topico topico){
        return new TopicoDTO(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaDeCreacion(),
                usuarioMapper.toDTO(topico.getAutor()),
                cursoMapper.toDTO(topico.getCurso())
        );
    }

    public Topico toEntity(CrearTopicoDTO dto, Usuario autor, Curso curso) {
        return new Topico(
                dto.titulo(),
                dto.mensaje(),
                autor,
                curso
        );
    }

}
