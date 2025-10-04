package com.dafersoft.restaurante.restaurante.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dafersoft.restaurante.restaurante.entities.Sedes;

@Repository
public interface SedeRepository extends JpaRepository<Sedes, Integer> {
    
}
