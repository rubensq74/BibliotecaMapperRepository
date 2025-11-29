package com.rubens.mvvm.bibliotecamapperrepository.model.dominio;


import com.rubens.mvvm.bibliotecamapperrepository.model.exception.LibroIllegalException;

import java.io.Serializable;
import java.util.Objects;

public class Libro implements Serializable {
    private Long codigo;
    private String titulo;
    private String autor;
    private String isbn;
    private String genero;
    private Integer anio;
    private Boolean estado;

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        if (anio == null || anio < 1000 || anio > 2025) {
            throw new LibroIllegalException("anio del libro no válido");
        }

        this.anio = anio;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Libro libro = (Libro) o;
        return Objects.equals(codigo, libro.codigo) && Objects.equals(titulo, libro.titulo) && Objects.equals(autor, libro.autor) && Objects.equals(isbn, libro.isbn) && Objects.equals(genero, libro.genero) && Objects.equals(anio, libro.anio) && Objects.equals(estado, libro.estado);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo, titulo, autor, isbn, genero, anio, estado);
    }
}
