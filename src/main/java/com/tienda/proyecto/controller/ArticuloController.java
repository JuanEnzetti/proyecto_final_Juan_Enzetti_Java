package com.tienda.proyecto.controller;

import com.tienda.proyecto.model.Articulo;
import com.tienda.proyecto.service.ArticuloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*") 
@RestController 
@RequestMapping("/api/articulos") 
public class ArticuloController {

    @Autowired
    private ArticuloService articuloService;

    @PostMapping
    public ResponseEntity<Articulo> crearArticulo(@RequestBody Articulo articulo) {
        Articulo nuevoArticulo = articuloService.saveArticulo(articulo);
        return new ResponseEntity<>(nuevoArticulo, HttpStatus.CREATED); 
    }

    @GetMapping
    public ResponseEntity<List<Articulo>> obtenerTodos() {
        List<Articulo> articulos = articuloService.findAllArticulos();
        return new ResponseEntity<>(articulos, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Articulo> obtenerPorId(@PathVariable Long id) {
        return articuloService.findArticuloById(id)
                .map(articulo -> new ResponseEntity<>(articulo, HttpStatus.OK)) 
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND)); 
    }

    @PutMapping("/{id}")
    public ResponseEntity<Articulo> actualizarArticulo(@PathVariable Long id, @RequestBody Articulo articuloActualizado) {
        return articuloService.findArticuloById(id)
                .map(articuloExistente -> {
                    articuloExistente.setNombre(articuloActualizado.getNombre());
                    articuloExistente.setPrecio(articuloActualizado.getPrecio());
                    
                    Articulo articuloGuardado = articuloService.saveArticulo(articuloExistente);
                    return new ResponseEntity<>(articuloGuardado, HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarArticulo(@PathVariable Long id) {
        if (articuloService.findArticuloById(id).isPresent()) {
            articuloService.deleteArticulo(id);
            // Retorna un código 204 (No Content)
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            // Retorna un código 404 (Not Found)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}