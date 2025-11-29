package com.rubens.mvvm.bibliotecamapperrepository.persistense.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Entity
@Table(name = "libro")
@Data
public class LibroEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Pattern(
            regexp = "^ISBN-\\d{3}-\\d-\\d{4}-\\d{4}-\\d$",
            message = "El ISBN debe tener el formato ISBN-XXX-X-XXXX-XXXX-X"
    )
    @Column(nullable = false)
    private String isbn;

    @Size(max= 200, message = "maximo 200 caracteres")
    @Column(nullable = false)
    private String titulo;

    @Size(max = 100, message = "maximo 100 caracteres")
    @Column(nullable = false)
    private String autor;

    @Size(max = 50, message = "superó los 50 caracteres")
    @Column(nullable = false)
    private String genero;


    @Max(value = 2025,message = "año no puede se mayor que 2025")
    @Min(value = 1000, message = "año no puede ser menor de 1000")
    @Column(name = "anio_publicacion",nullable = false)
    private Integer anioPublicacion;

    @Column(nullable = false)
    private Boolean prestado = false;
}
