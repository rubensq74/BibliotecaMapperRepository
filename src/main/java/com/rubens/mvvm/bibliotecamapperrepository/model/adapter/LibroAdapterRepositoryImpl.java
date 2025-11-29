package com.rubens.mvvm.bibliotecamapperrepository.model.adapter;

import com.rubens.mvvm.bibliotecamapperrepository.mapper.LibroMapper;
import com.rubens.mvvm.bibliotecamapperrepository.model.dominio.Libro;
import com.rubens.mvvm.bibliotecamapperrepository.persistense.entity.LibroEntity;
import com.rubens.mvvm.bibliotecamapperrepository.repository.crud.LibroCrudRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.logging.Logger;

@Service
public class LibroAdapterRepositoryImpl implements LibroAdapterRepository{

    private static LibroCrudRepository libroCrudRepository;
    private static final Logger logger = Logger.getLogger(LibroAdapterRepositoryImpl.class.getName());

    LibroAdapterRepositoryImpl(LibroCrudRepository libroCrudRepository) {
        this.libroCrudRepository = libroCrudRepository;
    }

    @Override
    public Libro prestarLibro(Libro libro) {
        LibroEntity entity = LibroMapper.domainToEntity(libro);
        logger.info("Prestar libro: " + entity.toString());
        return LibroMapper.entityToDomain(libroCrudRepository.actualizar(entity));
    }

    @Override
    public Libro devolverLibro(Libro libro) {
        LibroEntity entity = LibroMapper.domainToEntity(libro);
        return LibroMapper.entityToDomain(libroCrudRepository.actualizar(entity));
    }

    @Override
    public List<Libro> librosDisponibles() {

        return LibroMapper.listEntityToDomainList(libroCrudRepository.getLibros(false));
    }

    @Override
    public List<Libro> librosPrestados() {
        return LibroMapper.listEntityToDomainList(libroCrudRepository.getLibros(true));
    }

    @Override
    public Libro buscarLibroPorId(Long codigo) {

        return LibroMapper.entityToDomain(libroCrudRepository.buscarLibroPorId(codigo));
    }
}
