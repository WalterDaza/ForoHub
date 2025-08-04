package com.challenge.foro_hub.repository;

import com.challenge.foro_hub.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository <Usuario, Long>{

    Optional<Usuario> findByUsername(String username);

}
