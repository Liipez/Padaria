package com.luiz.padaria.business;


import com.luiz.padaria.PadariaApplication;
import com.luiz.padaria.infastructure.entiys.Padaria;
import com.luiz.padaria.infastructure.repository.PadariaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PadariaService {
    private final PadariaRepository padariaRepository;

    public void salvarPadaria(Padaria padaria){
        padariaRepository.save(padaria);
    }

    public Padaria buscarPorId(Long id){
        return padariaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item da padaria não encontrado com ID:" + id));
    }

    public List<Padaria> listarTodos(){
        return padariaRepository.findAll();
    }

    public void atualizarPadaria(Long id, Padaria novaPadaria){
        Padaria existente = padariaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item da padaria não encontrado com ID:" + id));

        existente.setNome(novaPadaria.getNome());
        existente.setPreco(novaPadaria.getPreco());
        existente.setQuantidade(novaPadaria.getQuantidade());

        padariaRepository.save(existente);
    }

    public void deletarPorId(Long id){
        padariaRepository.deleteById(id);
    }
}
