package com.challenge.foro_hub.controller;

import com.challenge.foro_hub.model.dto.CursoDTO;
import com.challenge.foro_hub.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @PostMapping
    public ResponseEntity<CursoDTO> crearCurso(@RequestBody CursoDTO cursoDTO) {
        CursoDTO nuevoCurso = cursoService.crearCurso(cursoDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCurso);
    }

}
