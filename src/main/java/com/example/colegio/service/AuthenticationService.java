package com.example.colegio.service;

import com.example.colegio.model.usuario.Usuario;
import com.example.colegio.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class AuthenticationService implements UserDetailsService {
    private final UsuarioRepository usuarioRepository;

    public AuthenticationService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        Usuario usuario = this.usuarioRepository.findByLogin(login);

        if (Objects.isNull(usuario)) {
            throw new UsernameNotFoundException("Usuário não encontrado");
        }
        UserDetails details = User.withUsername(usuario.getLogin())
                .password(usuario.getSenha())
                .authorities(usuario.getPermissao())
                .build();
        return details;
    }
}
