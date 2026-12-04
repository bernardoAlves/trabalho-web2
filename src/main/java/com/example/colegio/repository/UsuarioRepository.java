package com.example.colegio.repository;

import com.example.colegio.model.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findByLogin(String login);
    Boolean existsByLogin(String login);
}
