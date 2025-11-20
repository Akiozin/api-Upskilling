package com.Upskilling.api_Upskilling.service;

import com.Upskilling.api_Upskilling.dto.UsuarioRequestDTO;
import com.Upskilling.api_Upskilling.exceptions.UsuarioNaoEncontradoException;
import com.Upskilling.api_Upskilling.model.Usuario;
import com.Upskilling.api_Upskilling.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(id));
    }

    public Usuario salvar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public Usuario atualizar(Long id, UsuarioRequestDTO dto) {
        Usuario usuarioExistente = buscarPorId(id);

        usuarioExistente.setNome(dto.getNome());
        usuarioExistente.setEmail(dto.getEmail());
        usuarioExistente.setAreaAtuacao(dto.getAreaAtuacao());
        usuarioExistente.setNivelCarreira(dto.getNivelCarreira());

        return usuarioRepository.save(usuarioExistente);
    }

    public void deletePorId(Long id) {
        Usuario usuarioParaDeletar = buscarPorId(id);
        usuarioRepository.delete(usuarioParaDeletar);
    }
}