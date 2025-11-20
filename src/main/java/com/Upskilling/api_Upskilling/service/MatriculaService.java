package com.Upskilling.api_Upskilling.service;

import com.Upskilling.api_Upskilling.exceptions.MatriculaJaExistenteException;
import com.Upskilling.api_Upskilling.exceptions.MatriculaNaoEncontradaException;
import com.Upskilling.api_Upskilling.model.Matricula;
import com.Upskilling.api_Upskilling.model.Trilha;
import com.Upskilling.api_Upskilling.model.Usuario;
import com.Upskilling.api_Upskilling.repository.MatriculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MatriculaService {

    @Autowired
    private MatriculaRepository matriculaRepository;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private TrilhaService trilhaService;

    public Matricula matricularUsuario(Long usuarioId, Long trilhaId) {
        Usuario usuario = usuarioService.buscarPorId(usuarioId);
        Trilha trilha = trilhaService.buscarPorId(trilhaId);

        if (matriculaRepository.existsByUsuarioAndTrilha(usuario, trilha)) {
            throw new MatriculaJaExistenteException(
                    "O usuário '" + usuario.getNome() + "' já está matriculado na trilha '" + trilha.getNome() + "'."
            );
        }

        Matricula novaMatricula = new Matricula();
        novaMatricula.setUsuario(usuario);
        novaMatricula.setTrilha(trilha);
        novaMatricula.setDataInscricao(LocalDate.now());
        novaMatricula.setStatus("ATIVA");

        return matriculaRepository.save(novaMatricula);
    }


    public List<Matricula> listarMatriculasPorUsuario(Long usuarioId) {
        usuarioService.buscarPorId(usuarioId);

        return matriculaRepository.findByUsuarioId(usuarioId);
    }

    public void cancelarMatricula(Long matriculaId) {
        Matricula matricula = matriculaRepository.findById(matriculaId)
                .orElseThrow(() -> new MatriculaNaoEncontradaException(matriculaId));

        matriculaRepository.delete(matricula);
    }

    public Matricula transferirTrilha(Long matriculaId, Long novaTrilhaId) {
        Matricula matriculaAtual = matriculaRepository.findById(matriculaId)
                .orElseThrow(() -> new MatriculaNaoEncontradaException(matriculaId));

        Trilha novaTrilha = trilhaService.buscarPorId(novaTrilhaId);

        Usuario usuario = matriculaAtual.getUsuario();

        if (matriculaRepository.existsByUsuarioAndTrilha(usuario, novaTrilha)) {
            throw new MatriculaJaExistenteException(
                    "Transferência falhou: O usuário já está matriculado na trilha de destino."
            );
        }

        matriculaAtual.setTrilha(novaTrilha);
        matriculaAtual.setDataInscricao(LocalDate.now());
        matriculaAtual.setStatus("ATIVA");

        return matriculaRepository.save(matriculaAtual);
    }
}