package com.videojuegos.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.videojuegos.models.Usuario;

@Repository
public interface IUsuariosRepository extends JpaRepository<Usuario, Integer> {
    

    // Busca un usuario en la base de datos a través de su nombre de usuario (username).

    Optional<Usuario> findByUsername(String username);
    
    // Verifica si ya existe un registro con el mismo nombre de usuario.

    boolean existsByUsername(String username);
}