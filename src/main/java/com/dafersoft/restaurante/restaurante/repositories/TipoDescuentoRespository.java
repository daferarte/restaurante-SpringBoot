package com.dafersoft.restaurante.restaurante.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dafersoft.restaurante.restaurante.entities.TipoDescuento;

public interface TipoDescuentoRespository extends JpaRepository<TipoDescuento, Integer>{ 
}
