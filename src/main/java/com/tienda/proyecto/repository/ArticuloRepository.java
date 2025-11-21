package com.tienda.proyecto.repository;

import com.tienda.proyecto.model.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository 

public interface ArticuloRepository extends JpaRepository<Articulo, Long> {

}