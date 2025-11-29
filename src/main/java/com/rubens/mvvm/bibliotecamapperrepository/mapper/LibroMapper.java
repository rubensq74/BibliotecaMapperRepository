package com.rubens.mvvm.bibliotecamapperrepository.mapper;


import com.rubens.mvvm.bibliotecamapperrepository.controller.dto.LibroDTO;
import com.rubens.mvvm.bibliotecamapperrepository.model.dominio.Libro;
import com.rubens.mvvm.bibliotecamapperrepository.persistense.entity.LibroEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import java.util.List;

public class LibroMapper {

    private static final Logger logger = LoggerFactory.getLogger(LibroMapper.class);

    public static LibroEntity domainToEntity (Libro libro) {
        LibroEntity entity = new LibroEntity();
        entity.setId(libro.getCodigo());
        entity.setTitulo(libro.getTitulo());
        entity.setAutor(libro.getAutor());
        entity.setIsbn(libro.getIsbn());
        entity.setGenero(libro.getGenero());
        entity.setPrestado(libro.getEstado());
        entity.setAnioPublicacion(libro.getAnio());
        return entity;
    }

    public static Libro entityToDomain(LibroEntity entity) {
        Libro libro = new Libro();
        libro.setAnio(entity.getAnioPublicacion());
        libro.setIsbn(entity.getIsbn());
        libro.setTitulo(entity.getTitulo());
        libro.setAutor(entity.getAutor());
        libro.setCodigo(entity.getId());
        libro.setEstado(entity.getPrestado());
        libro.setGenero(entity.getGenero());
        return libro;
    }

    public static LibroDTO domainToDto(Libro libro) {
        LibroDTO dto = new LibroDTO();
        dto.setCodigo(libro.getCodigo());
        dto.setIsbn(libro.getIsbn());
        dto.setTitulo(libro.getTitulo());
        dto.setAutor(libro.getAutor());
        dto.setEstado(libro.getEstado());
        dto.setGenero(libro.getGenero());
        dto.setAnio(libro.getAnio());
        return dto;
    }

    public static List<Libro> listEntityToDomainList(List<LibroEntity> entities) {
        logger.info(entities.toString());
    return entities.stream()
                .map(LibroMapper::entityToDomain)
                .toList();
    }
}
