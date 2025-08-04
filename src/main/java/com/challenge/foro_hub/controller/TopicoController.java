package com.challenge.foro_hub.controller;

import com.challenge.foro_hub.model.dto.ActualizarTopicoDTO;
import com.challenge.foro_hub.model.dto.CrearTopicoDTO;
import com.challenge.foro_hub.model.dto.TopicoDTO;
import com.challenge.foro_hub.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    @PostMapping
    public ResponseEntity<TopicoDTO> crearTopico(@RequestBody @Valid CrearTopicoDTO crearTopicoDTO, Authentication authentication){
        TopicoDTO topicoDTO = topicoService.crearTopico(crearTopicoDTO, authentication);
        return ResponseEntity.status(HttpStatus.CREATED).body(topicoDTO);
    }

    @GetMapping
    public ResponseEntity<Page<TopicoDTO>> listarTopicos ( @PageableDefault(size = 10, sort = "titulo") Pageable pageable){
        Page<TopicoDTO> litaTopicos= topicoService.listarTopicos(pageable);
        return ResponseEntity.ok(litaTopicos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoDTO> topicoPorID (@PathVariable Long id) {
        TopicoDTO topicoDTO = topicoService.topicoPorId(id);
        return ResponseEntity.ok().body(topicoDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicoDTO> actualizarTopico (@PathVariable Long id, @RequestBody ActualizarTopicoDTO actualizarTopicoDTO) {
        TopicoDTO topicoDTO = topicoService.actualizarTopico(id,actualizarTopicoDTO);
        return ResponseEntity.ok(topicoDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarTopico (@PathVariable Long id){
        topicoService.eliminarTopico(id);
        return new ResponseEntity<>("Topico Eliminado", HttpStatus.OK);
    }

}
