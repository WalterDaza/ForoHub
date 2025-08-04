package com.challenge.foro_hub.service;

import com.challenge.foro_hub.mapper.CursoMapper;
import com.challenge.foro_hub.model.Curso;
import com.challenge.foro_hub.model.dto.CursoDTO;
import com.challenge.foro_hub.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CursoService {

    @Autowired
    private CursoRepository repository;

    @Autowired
    private CursoMapper cursoMapper;

    public CursoDTO crearCurso (CursoDTO cursoDTO) {

        Curso curso = cursoMapper.toEntity(cursoDTO);
        Curso nuevoCurso = repository.save(curso);

        return cursoMapper.toDTO(nuevoCurso);
    }

}
