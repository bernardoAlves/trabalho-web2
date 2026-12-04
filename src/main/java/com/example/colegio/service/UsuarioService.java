package com.example.colegio.service;

import com.example.colegio.model.usuario.DadosUsuario;
import com.example.colegio.model.usuario.Usuario;
import com.example.colegio.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public void cadastrar(Usuario usuario) {

        if (this.usuarioRepository.existsByLogin(usuario.getLogin())) {
            throw new RuntimeException("Já existe usuário cadastrado com essa credencial.");
        }


        usuario.setSenha(new BCryptPasswordEncoder().encode(usuario.getSenha()));
        this.usuarioRepository.save(usuario);
    }
    public List<DadosUsuario> findAll() {
        return this.usuarioRepository.findAll().stream().map(DadosUsuario::new).toList();
    }
    public DadosUsuario findUsuario(Long id) {
        Usuario usuario = this.usuarioRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Usuário não encontrado"));
        return new DadosUsuario(usuario.getId(), usuario.getLogin(), usuario.getPermissao());
    }
}
