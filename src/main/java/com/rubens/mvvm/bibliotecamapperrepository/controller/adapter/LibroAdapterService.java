package com.rubens.mvvm.bibliotecamapperrepository.controller.adapter;



import com.rubens.mvvm.bibliotecamapperrepository.controller.dto.LibroDTO;

import java.util.List;

public interface LibroAdapterService {
    List<LibroDTO> librosDisponibles();
    List<LibroDTO> librosPrestados();
    LibroDTO buscarLibro(Long codigo);
    LibroDTO prestarLibroId(Long id);
    LibroDTO devolverLibroId(Long id);
}
