package com.techlab.api_techlab.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import com.techlab.api_techlab.model.Terapia;
import com.techlab.api_techlab.service.TerapiaService;


@RestController 
@RequestMapping ("/terapias")
public class TerapiaController {

    private final TerapiaService terapiaService;

    public TerapiaController(TerapiaService terapiaService){
        this.terapiaService = terapiaService;
    }

    @GetMapping 
    public ResponseEntity<List<Terapia>> listar(){
        return ResponseEntity.ok(terapiaService.listarTodos());
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Terapia>> listarPorCategoria(@PathVariable String categoria){
        return ResponseEntity.ok(terapiaService.listarPorCategoria(categoria));
    }

    @GetMapping ("/{id}")
    public ResponseEntity<Terapia> obtener(@PathVariable int id) {
        return ResponseEntity.ok(terapiaService.obtenerPorId(id));
    }

    @PostMapping 
    public ResponseEntity<Terapia> crear(@RequestBody Terapia t){
        Terapia nuevo = terapiaService.guardar(t);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping ("/{id}")
    public ResponseEntity<Terapia> actualizar(@PathVariable int id, @RequestBody Terapia datos){
        return ResponseEntity.ok(terapiaService.actualizar(id,datos));
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        terapiaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // GET /productos/stock-bajo
    @GetMapping("/stock-bajo")

    public ResponseEntity<List<Terapia>> stockBajo() {
        return ResponseEntity.ok(terapiaService.listarStockBajo());
    }
    
}
