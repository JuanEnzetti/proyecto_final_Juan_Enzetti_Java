package com.tienda.proyecto.service;

import com.tienda.proyecto.model.Articulo;
import com.tienda.proyecto.repository.ArticuloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ArticuloService {

    @Autowired 
    private ArticuloRepository articuloRepository;

    public Articulo saveArticulo(Articulo articulo) {
        return articuloRepository.save(articulo);
    }

    public List<Articulo> findAllArticulos() {
        return articuloRepository.findAll();
    }

    public Optional<Articulo> findArticuloById(Long id) {
        return articuloRepository.findById(id);
    }
    public void deleteArticulo(Long id) {
        articuloRepository.deleteById(id);
    }
}