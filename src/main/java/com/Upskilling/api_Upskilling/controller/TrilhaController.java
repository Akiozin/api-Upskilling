package com.Upskilling.api_Upskilling.controller;

import com.Upskilling.api_Upskilling.dto.TrilhaRequestDTO;
import com.Upskilling.api_Upskilling.model.Trilha;
import com.Upskilling.api_Upskilling.service.TrilhaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trilhas")
public class TrilhaController {

    @Autowired
    private TrilhaService trilhaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Trilha criar(@Valid @RequestBody TrilhaRequestDTO dto) {
        Trilha trilha = new Trilha();
        trilha.setNome(dto.getNome());
        trilha.setDescricao(dto.getDescricao());
        trilha.setNivel(dto.getNivel());
        trilha.setCargaHoraria(dto.getCargaHoraria());
        trilha.setFocoPrincipal(dto.getFocoPrincipal());

        return trilhaService.salvar(trilha);
    }

    @GetMapping
    public List<Trilha> listar() {
        return trilhaService.listarTodas();
    }

    @GetMapping("/{id}")
    public Trilha buscar(@PathVariable Long id) {
        return trilhaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Trilha atualizar(@PathVariable Long id, @Valid @RequestBody TrilhaRequestDTO dto) {
        return trilhaService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        trilhaService.deletePorId(id);
    }
}