package com.rubens.mvvm.bibliotecamapperrepository.controller.api;

import com.rubens.mvvm.bibliotecamapperrepository.controller.adapter.LibroAdapterService;

import com.rubens.mvvm.bibliotecamapperrepository.controller.dto.LibroDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/libros")
public class LibroController {

    private final LibroAdapterService libroService;

    public LibroController(LibroAdapterService libroService) {
        this.libroService = libroService;
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<LibroDTO>>  obtenerLibrosdisponibles() {
        List<LibroDTO> librosDTO = libroService.librosDisponibles();
        return ResponseEntity.ok(librosDTO);
    }

    @GetMapping("/prestados")
    public ResponseEntity<List<LibroDTO>>  obtenerLibrosPrestados() {
        List<LibroDTO> librosDTO = libroService.librosPrestados();
        return ResponseEntity.ok(librosDTO);
    }

    @PatchMapping("/{id}/prestamo")
    public ResponseEntity<LibroDTO>  prestarLibroId(@PathVariable("id") Long id) {

        return ResponseEntity.ok(libroService.prestarLibroId(id));
    }

    @PatchMapping("/{id}/devolucion")
    public ResponseEntity<LibroDTO>  devolverLibroId(@PathVariable("id") Long id) {

        return ResponseEntity.ok(libroService.devolverLibroId(id));
    }






}
