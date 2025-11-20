package com.Upskilling.api_Upskilling.repository;

import com.Upskilling.api_Upskilling.model.Matricula;
import com.Upskilling.api_Upskilling.model.Trilha;
import com.Upskilling.api_Upskilling.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List; // Importe java.util.List

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    boolean existsByUsuarioAndTrilha(Usuario usuario, Trilha trilha);

    List<Matricula> findByUsuarioId(Long usuarioId);
}