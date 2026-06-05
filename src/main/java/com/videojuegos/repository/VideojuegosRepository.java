package com.videojuegos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.videojuegos.models.Videojuegos;

@Repository
public interface VideojuegosRepository extends JpaRepository<Videojuegos, Integer> {
    // Al heredar de JpaRepository, Spring Boot se encarga de hacer las consultas a MySQL automáticamente
}