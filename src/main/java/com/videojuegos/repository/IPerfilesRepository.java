package com.videojuegos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.videojuegos.models.Perfil;

public interface IPerfilesRepository extends JpaRepository<Perfil, Integer> {

}