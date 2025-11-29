package com.rubens.mvvm.bibliotecamapperrepository.controller.adapter;

import com.rubens.mvvm.bibliotecamapperrepository.controller.dto.LibroDTO;


import com.rubens.mvvm.bibliotecamapperrepository.controller.mapper.LibroDtoMapperStruts;
import com.rubens.mvvm.bibliotecamapperrepository.model.dominio.Libro;
import com.rubens.mvvm.bibliotecamapperrepository.model.service.LibroServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroAdapterServiceImpl implements LibroAdapterService {

    private final LibroServiceImpl libroService;
    private final LibroDtoMapperStruts libroDtoMapper;

    private static final Logger logger = LoggerFactory.getLogger(LibroAdapterServiceImpl.class);

    public LibroAdapterServiceImpl(LibroServiceImpl libroService,  LibroDtoMapperStruts libroDtoMapper) {
        this.libroService = libroService;
        this.libroDtoMapper = libroDtoMapper;
    }


    @Override
    public List<LibroDTO> librosDisponibles() {
        List<Libro> libros = libroService.librosDisponibles();
        logger.info("Libros disponibles: " + libros);
        return libroDtoMapper.domainToDtos(libros);
    }

    @Override
    public List<LibroDTO> librosPrestados() {
        List<Libro> libros = libroService.librosPrestados();
        return libroDtoMapper.domainToDtos(libros);
    }

    @Override
    public LibroDTO buscarLibro(Long codigo) {
       Libro libro =  libroService.buscarLibro(codigo);
        return libroDtoMapper.domainToDto(libro);
    }

    @Override
    public LibroDTO prestarLibroId(Long id) {

        return libroDtoMapper.domainToDto(libroService.prestarLibroId(id));
    }

    @Override
    public LibroDTO devolverLibroId(Long id) {
        return libroDtoMapper.domainToDto(libroService.devolverLibroId(id));
    }
}
