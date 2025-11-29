package com.rubens.mvvm.bibliotecamapperrepository.model.adapter;

import com.rubens.mvvm.bibliotecamapperrepository.model.dominio.Libro;

import java.util.List;

public interface LibroAdapterRepository {
    Libro prestarLibro(Libro libro);
    Libro devolverLibro(Libro libro);
    List<Libro> librosDisponibles();
    List<Libro> librosPrestados();
    Libro buscarLibroPorId(Long codigo);
}
