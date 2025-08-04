package com.challenge.foro_hub.mapper;

import com.challenge.foro_hub.model.Usuario;
import com.challenge.foro_hub.model.dto.UsuarioDTO;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public UsuarioDTO toDTO (Usuario usuario){
        return new UsuarioDTO(
                usuario.getId(),
                usuario.getName()
        );
    }

}
