package com.wender.cadastro_usuario.business;

import com.wender.cadastro_usuario.infrastructure.entitys.Usuario;

import com.wender.cadastro_usuario.infrastructure.entitys.Usuario;
import com.wender.cadastro_usuario.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;

    @Transactional
    public void salvarUsuario(Usuario usuario) {
        repository.save(usuario);
    }

    @Transactional(readOnly = true)
    public Usuario buscarUsuarioPorEmail(String email) {
        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email não encontrado")
        );
    }

    @Transactional
    public void deletarPorEmail(String email) {
        repository.deleteByEmail(email);
    }

    @Transactional
    public void atualizarUsuarioPorId(Long id, Usuario usuario) {
        // Busca a entidade original (ela fica no estado "Managed")
        Usuario usuarioEntity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        // Atualiza apenas os campos enviados, mantendo o que já existe
        if (usuario.getEmail() != null) {
            usuarioEntity.setEmail(usuario.getEmail());
        }
        if (usuario.getNome() != null) {
            usuarioEntity.setNome(usuario.getNome());
        }

        // No JPA, quando usamos @Transactional, as alterações no objeto
        // são sincronizadas automaticamente com o banco ao fim do método.
    }
}
