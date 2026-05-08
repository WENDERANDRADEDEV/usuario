package com.wender.cadastro_usuario.controller;


import com.wender.cadastro_usuario.business.UsuarioService;
import com.wender.cadastro_usuario.infrastructure.entitys.Usuario;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor // classe que faz a injeção da UsuarioServece
public class UsuarioController {

    private final UsuarioService usuarioService; // injetamos a UsuarioServiçes

    @PostMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario) {
        usuarioService.salvarUsuario(usuario);
        return ResponseEntity.ok().build();
    }
}
