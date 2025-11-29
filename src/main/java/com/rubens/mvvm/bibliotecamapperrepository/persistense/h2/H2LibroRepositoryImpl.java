package com.rubens.mvvm.bibliotecamapperrepository.persistense.h2;


import com.rubens.mvvm.bibliotecamapperrepository.persistense.entity.LibroEntity;
import com.rubens.mvvm.bibliotecamapperrepository.repository.crud.LibroCrudRepository;
import com.rubens.mvvm.bibliotecamapperrepository.repository.tech.jpa.LibroJpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class H2LibroRepositoryImpl implements LibroCrudRepository {
    private final LibroJpaRepository jpaRepository;

    public H2LibroRepositoryImpl(LibroJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void guardar(LibroEntity libroEntity) {
        jpaRepository.save(libroEntity);
    }

    @Override
    public LibroEntity actualizar(LibroEntity libro) {

        return jpaRepository.save(libro);
    }

    @Override
    public List<LibroEntity> getLibros(boolean estado) {

        return jpaRepository.findByPrestado(estado);
    }

    @Override
    public LibroEntity buscarLibroPorId(Long codigo) {
        return jpaRepository.findById(codigo).orElse(null);
    }
}
