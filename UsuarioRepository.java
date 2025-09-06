package com.luiz.padaria.infastructure.repository;

import com.luiz.padaria.infastructure.entiys.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByCpf(String cpf);

    @Transactional
    void deleteByCpf(String cpf);

    List<Usuario> cpf(String cpf);
}
