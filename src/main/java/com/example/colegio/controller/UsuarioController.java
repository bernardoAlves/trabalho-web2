package com.example.colegio.controller;

import com.example.colegio.model.usuario.DadosUsuario;
import com.example.colegio.model.usuario.Usuario;
import com.example.colegio.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody @Valid Usuario usuario, UriComponentsBuilder uriComponentsBuilder) {
        try {
            this.usuarioService.cadastrar(usuario);
            URI uri = uriComponentsBuilder.path("/usuario/id/{id}").buildAndExpand(usuario.getId()).toUri();
            return ResponseEntity.created(uri).body(usuario);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<DadosUsuario> findUsuario(@PathVariable Long id) {
        return ResponseEntity.ok(this.usuarioService.findUsuario(id));
    }

    @GetMapping("/find-all")
    public ResponseEntity<List<DadosUsuario>> findAll() {
        return ResponseEntity.ok(this.usuarioService.findAll());
    }
}
