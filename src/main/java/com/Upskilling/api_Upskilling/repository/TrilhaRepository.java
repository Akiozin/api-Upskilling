package com.Upskilling.api_Upskilling.repository;

import com.Upskilling.api_Upskilling.model.Trilha;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrilhaRepository extends JpaRepository<Trilha, Long> {

}