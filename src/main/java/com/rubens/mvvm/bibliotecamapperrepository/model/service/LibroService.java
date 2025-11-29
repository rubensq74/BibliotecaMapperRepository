package com.rubens.mvvm.bibliotecamapperrepository.model.service;

import com.rubens.mvvm.bibliotecamapperrepository.model.dominio.Libro;

import java.util.List;

public interface LibroService {

    List<Libro> librosDisponibles();
    List<Libro> librosPrestados();
    Libro buscarLibro(Long codigo);
    Libro prestarLibroId(Long codigo);
    Libro devolverLibroId(Long codigo);


}
