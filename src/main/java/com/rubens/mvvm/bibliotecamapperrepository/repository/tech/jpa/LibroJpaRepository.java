package com.rubens.mvvm.bibliotecamapperrepository.repository.tech.jpa;


import com.rubens.mvvm.bibliotecamapperrepository.persistense.entity.LibroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibroJpaRepository  extends JpaRepository<LibroEntity, Long> {
    List<LibroEntity> findByPrestado(boolean estado);
}
