package com.Upskilling.api_Upskilling.controller;

import com.Upskilling.api_Upskilling.model.Matricula;
import com.Upskilling.api_Upskilling.service.MatriculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/matriculas")
public class MatriculaController {

    @Autowired
    private MatriculaService matriculaService;

    @PostMapping("/usuarios/{usuarioId}/trilhas/{trilhaId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Matricula matricular(@PathVariable Long usuarioId, @PathVariable Long trilhaId) {
        return matriculaService.matricularUsuario(usuarioId, trilhaId);
    }


    @GetMapping("/usuarios/{usuarioId}")
    public List<Matricula> listarPorUsuario(@PathVariable Long usuarioId) {
        return matriculaService.listarMatriculasPorUsuario(usuarioId);
    }

    @DeleteMapping("/{matriculaId}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // 204 No Content
    public void cancelar(@PathVariable Long matriculaId) {
        matriculaService.cancelarMatricula(matriculaId);
    }

    @PutMapping("/{matriculaId}/transferir/{novaTrilhaId}")
    public Matricula transferir(@PathVariable Long matriculaId, @PathVariable Long novaTrilhaId) {
        return matriculaService.transferirTrilha(matriculaId, novaTrilhaId);
    }
}