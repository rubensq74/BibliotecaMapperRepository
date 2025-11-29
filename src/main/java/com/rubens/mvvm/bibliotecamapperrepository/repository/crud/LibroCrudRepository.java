package com.rubens.mvvm.bibliotecamapperrepository.repository.crud;

import com.rubens.mvvm.bibliotecamapperrepository.model.dominio.Libro;
import com.rubens.mvvm.bibliotecamapperrepository.persistense.entity.LibroEntity;

import java.util.List;

public interface LibroCrudRepository {
    void guardar(LibroEntity libroEntity);
    LibroEntity actualizar(LibroEntity libro);
    List<LibroEntity> getLibros(boolean estado);
    LibroEntity buscarLibroPorId(Long codigo);
}
