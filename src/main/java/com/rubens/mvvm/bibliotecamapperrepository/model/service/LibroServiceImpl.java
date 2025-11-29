package com.rubens.mvvm.bibliotecamapperrepository.model.service;

import com.rubens.mvvm.bibliotecamapperrepository.model.adapter.LibroAdapterRepository;
import com.rubens.mvvm.bibliotecamapperrepository.model.dominio.Libro;
import org.springframework.stereotype.Service;


import java.util.List;
/*
    Full logica de negocio
 */
@Service
public class LibroServiceImpl implements LibroService {

    private final LibroAdapterRepository libroAdapter;

    public LibroServiceImpl(LibroAdapterRepository libroAdapter) {
        this.libroAdapter = libroAdapter;
    }


    @Override
    public List<Libro> librosDisponibles() {
        return libroAdapter.librosDisponibles();
    }

    @Override
    public List<Libro> librosPrestados() {
        return libroAdapter.librosPrestados();
    }

    @Override
    public Libro buscarLibro(Long codigo) {

        return libroAdapter.buscarLibroPorId(codigo);
    }

    @Override
    public Libro prestarLibroId(Long codigo) {

        Libro libro  = libroAdapter.buscarLibroPorId(codigo);
        libro.setEstado(true);
        return libroAdapter.prestarLibro(libro);
    }

    @Override
    public Libro devolverLibroId(Long codigo) {

        Libro libro  = libroAdapter.buscarLibroPorId(codigo);
        libro.setEstado(false);
        return libroAdapter.devolverLibro(libro);
    }
}
