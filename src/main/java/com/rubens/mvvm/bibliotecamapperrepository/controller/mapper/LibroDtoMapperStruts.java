package com.rubens.mvvm.bibliotecamapperrepository.controller.mapper;


import com.rubens.mvvm.bibliotecamapperrepository.controller.dto.LibroDTO;
import com.rubens.mvvm.bibliotecamapperrepository.model.dominio.Libro;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LibroDtoMapperStruts {
    LibroDTO domainToDto(Libro libro);
    Libro dtoToDomain(LibroDTO libroDTO);
    List<LibroDTO> domainToDtos(List<Libro> domains);
}
