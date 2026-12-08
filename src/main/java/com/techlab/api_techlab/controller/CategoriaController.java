package com.techlab.api_techlab.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techlab.api_techlab.model.Terapia;
import com.techlab.api_techlab.service.TerapiaService;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final TerapiaService terapiaService;

    public CategoriaController(TerapiaService terapiaService) {
        this.terapiaService = terapiaService;
    }

    // GET /terapias/{id}/productos
    @GetMapping("/{id}/terapias")
    public ResponseEntity<List<Terapia>> listarTerapias(@PathVariable int id) {
        return ResponseEntity.ok(terapiaService.listarPorCategoriaId(id));
    }
}