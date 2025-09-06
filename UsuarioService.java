package com.luiz.padaria.business;


import com.luiz.padaria.infastructure.entiys.Usuario;
import com.luiz.padaria.infastructure.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void salvarUsuario(Usuario usuario){
        repository.saveAndFlush(usuario);
    }


    public Usuario buscarUsuarioPorCpf(String cpf) {
        return repository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("CPF não encontrado"));
    }

    public void deletarUsuarioPorCpf(String cpf) {
        repository.deleteByCpf(cpf);
    }

    public void atualizarUsuarioPorCpf(String cpf, Usuario usuario){
        Usuario usuarioEntity = repository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado"));

        if (usuario.getNome() != null) {
            usuarioEntity.setNome(usuario.getNome());
        }
        if (usuario.getEmail() != null){
            usuarioEntity.setEmail(usuario.getEmail());
        }
        if (usuario.getTelefone() != null){
            usuarioEntity.setTelefone(usuario.getTelefone());
        }
        if (usuario.getDataNascimento() != null){
            usuarioEntity.setDataNascimento(usuario.getDataNascimento());
        }
        repository.save(usuarioEntity);
    }
    public List<Usuario> listarTodos(){
        return repository.findAll();
    }


}
