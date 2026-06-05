package com.videojuegos.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.videojuegos.models.Videojuegos;

public interface IVideojuegosRepository extends JpaRepository<Videojuegos, Integer> {

    // Buscar videojuegos por su estado (ej: activos/inactivos o en stock)
    List<Videojuegos> findByActivo(boolean activo);
    
    // Buscar videojuegos destacados y que estén activos, ordenados del más reciente al más viejo por ID
    List<Videojuegos> findByDestacadoAndActivoOrderByIdDesc(int destacado, boolean activo);
    
    // Buscar videojuegos cuyo costo de compra se encuentre en un rango de precios
    List<Videojuegos> findByCostoBetween(double costo1, double costo2);
    
    // CORRECCIÓN: Se cambió 'NomLibroIn' por 'NomVideojuegosIn' para coincidir con el atributo de la entidad
    List<Videojuegos> findByNomVideojuegosIn(String[] titulos);
}