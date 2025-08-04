package com.challenge.foro_hub.repository;

import com.challenge.foro_hub.model.Topico;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository<Topico, Long> {

    Page<Topico> findAllStatusTrue (Pageable pageable);

    boolean existsByTituloAndMensaje(String titulo, String mensaje);
}
