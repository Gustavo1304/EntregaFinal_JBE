package com.techlab.api_techlab.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.techlab.api_techlab.exception.TerapiaNoEncontradoException;
import com.techlab.api_techlab.model.Categoria;
import com.techlab.api_techlab.model.Terapia;
import com.techlab.api_techlab.repository.CategoriaRepository;
import com.techlab.api_techlab.repository.TerapiaRepository;
import com.techlab.api_techlab.util.Validador;


@Service
public class TerapiaService {

    private final TerapiaRepository repository;
    private final CategoriaRepository categoriaRepository;

    public TerapiaService(TerapiaRepository repository, CategoriaRepository categoriaRepository) {
        this.repository = repository;
        this.categoriaRepository = categoriaRepository;
    }

    // GET /terapias
    public List<Terapia> listarTodos() {
        return repository.findAll();
    }

    // GET /terapiass/{id}
    public Terapia obtenerPorId(int id) {
        Optional<Terapia> resultado = repository.findById(id);
        if (resultado.isEmpty()) {
            throw new TerapiaNoEncontradoException("No se encontro un producto con el id " + id);
        }
        return resultado.get();
    }

    // POST /terapiass
    // La regla de nombre repetido se vuelve a agregar en el paso 18.
    public Terapia guardar(Terapia t) {
        Validador.validarNombre(t.getNombre());
        Validador.validarPrecio(t.getPrecio());
        Validador.validarStock(t.getStock());

        // El id lo asigna la base: se ignora el que envíe el cliente.
        // Con id 0, save() hace un INSERT.
        t.setId(0);
        t.setCategoria(obtenerCategoria(t));
        return repository.save(t);
    }

    // PUT /terapias/{id}
    public Terapia actualizar(int id, Terapia datos) {
        // Si el id no existe, obtenerPorId lanza la excepción y no se modifica nada
        Terapia t = obtenerPorId(id);

        Validador.validarNombre(datos.getNombre());
        Validador.validarPrecio(datos.getPrecio());
        Validador.validarStock(datos.getStock());

        t.setNombre(datos.getNombre());
        t.setPrecio(datos.getPrecio());
        t.setStock(datos.getStock());
        t.setCategoria(obtenerCategoria(datos));

        // Como t ya tiene un id existente, save() hace un UPDATE
        return repository.save(t);
    }

    // DELETE /terapias/{id}
    public void eliminar(int id) {
        // Primero se busca, así un id inexistente responde 404
        Terapia t = obtenerPorId(id);
        repository.delete(t);
    }

    // GET /terapias/categoria/{categoria}
    // Versión temporal: recorre los productos de la base.
    // En el paso 16 se reemplaza por una consulta que filtra en la base.
    public List<Terapia> listarPorCategoria(String categoria) {
        List<Terapia> resultado = new ArrayList<>();
        for (Terapia t : repository.findAll()) {
            if (t.getCategoria().getNombre().equalsIgnoreCase(categoria)) {
                resultado.add(t);
            }
        }
        return resultado;
    }

    // Comprueba que la categoría enviada exista en la base y la devuelve completa
    private Categoria obtenerCategoria(Terapia t) {
        if (t.getCategoria() == null) {
            throw new IllegalArgumentException("La categoría es obligatoria.");
        }
        int idCategoria = t.getCategoria().getId();
        Optional<Categoria> resultado = categoriaRepository.findById(idCategoria);
        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("No existe la categoría con id " + idCategoria);
        }
        return resultado.get();
    }
}

