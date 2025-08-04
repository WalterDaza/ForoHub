package com.challenge.foro_hub.service;

import com.challenge.foro_hub.mapper.TopicoMapper;
import com.challenge.foro_hub.model.Curso;
import com.challenge.foro_hub.model.Topico;
import com.challenge.foro_hub.model.Usuario;
import com.challenge.foro_hub.model.dto.ActualizarTopicoDTO;
import com.challenge.foro_hub.model.dto.CrearTopicoDTO;
import com.challenge.foro_hub.model.dto.TopicoDTO;
import com.challenge.foro_hub.repository.CursoRepository;
import com.challenge.foro_hub.repository.TopicoRepository;
import com.challenge.foro_hub.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TopicoMapper topicoMapper;

    public TopicoDTO crearTopico (CrearTopicoDTO topicoDTO, Authentication authentication) {

        if (topicoRepository.existsByTituloAndMensaje(topicoDTO.titulo(), topicoDTO.mensaje())) {
            throw new IllegalArgumentException("Ya existe un tópico con el mismo título y mensaje.");
        }

        String username = authentication.getName();
        Usuario autor = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        Curso curso = cursoRepository.findById(topicoDTO.idCurso())
                .orElseThrow(() -> new EntityNotFoundException("Curso no encontrado"));


        Topico topico = topicoMapper.toEntity(topicoDTO, autor, curso);

        Topico nuevoTopico = topicoRepository.save(topico);

        return topicoMapper.toDTO(nuevoTopico);
    }


    public Page<TopicoDTO> listarTopicos (Pageable pageable) {
        Page<TopicoDTO> listaTopicos = topicoRepository.findAllStatusTrue(pageable).map(t -> topicoMapper.toDTO(t));

        return listaTopicos;
    }

    public TopicoDTO topicoPorId (Long id) {
        TopicoDTO topicoDTO = topicoRepository.findById(id)
                .map(topicoMapper::toDTO)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico no encontrado"));

        return topicoDTO;
    }

    public TopicoDTO actualizarTopico (Long id, ActualizarTopicoDTO topicoDTO) {
        Topico topico = topicoRepository.findById(id).orElseThrow();
        topico.setTitulo(topicoDTO.titulo());
        topico.setMensaje(topicoDTO.mensaje());

        Topico topicoActualizado = topicoRepository.save(topico);

        return topicoMapper.toDTO(topicoActualizado);
    }

    public void eliminarTopico (Long id) {
        Topico topico = topicoRepository.getReferenceById(id);
        topico.eliminar();
    }

}
