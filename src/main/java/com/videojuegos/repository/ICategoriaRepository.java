package com.videojuegos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.videojuegos.models.CategoriaVideojuegos;

@Repository
public interface ICategoriaRepository extends JpaRepository<CategoriaVideojuegos, Integer> {

}