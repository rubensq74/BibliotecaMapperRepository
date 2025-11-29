package com.rubens.mvvm.bibliotecamapperrepository.controller.dto;

import lombok.Data;


@Data
public class LibroDTO {
    private Long codigo;
    private String titulo;
    private String autor;
    private String isbn;
    private String genero;
    private Integer anio;
    private Boolean estado;
}
