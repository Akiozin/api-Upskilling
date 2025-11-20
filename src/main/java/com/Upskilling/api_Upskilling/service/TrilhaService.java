package com.Upskilling.api_Upskilling.service;

import com.Upskilling.api_Upskilling.dto.TrilhaRequestDTO;
import com.Upskilling.api_Upskilling.exceptions.TrilhaNaoEncontradaException;
import com.Upskilling.api_Upskilling.model.Trilha;
import com.Upskilling.api_Upskilling.repository.TrilhaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrilhaService {

    @Autowired
    private TrilhaRepository trilhaRepository;

    public List<Trilha> listarTodas() {
        return trilhaRepository.findAll();
    }

    public Trilha buscarPorId(Long id) {
        return trilhaRepository.findById(id)
                .orElseThrow(() -> new TrilhaNaoEncontradaException(id));
    }


    public Trilha salvar(Trilha trilha) {
        return trilhaRepository.save(trilha);
    }

    public Trilha atualizar(Long id, TrilhaRequestDTO dto) {
        Trilha trilhaExistente = buscarPorId(id);

        trilhaExistente.setNome(dto.getNome());
        trilhaExistente.setDescricao(dto.getDescricao());
        trilhaExistente.setNivel(dto.getNivel());
        trilhaExistente.setCargaHoraria(dto.getCargaHoraria());
        trilhaExistente.setFocoPrincipal(dto.getFocoPrincipal());

        return trilhaRepository.save(trilhaExistente);
    }

    public void deletePorId(Long id) {
        Trilha trilhaParaDeletar = buscarPorId(id);
        trilhaRepository.delete(trilhaParaDeletar);
    }
}