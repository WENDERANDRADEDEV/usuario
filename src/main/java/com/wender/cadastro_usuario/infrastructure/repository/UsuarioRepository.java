package com.wender.cadastro_usuario.infrastructure.repository;

import com.wender.cadastro_usuario.infrastructure.entitys.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // O Spring Data JPA cria a query automaticamente pelo nome do método
    Optional<Usuario> findByEmail(String email);

    @Transactional // se der algum erro esse medoto não deixa deletar o email
    void deleteByEmail(String email);

}

