package com.videojuegos.services;

import java.util.List;

import com.videojuegos.models.Videojuegos;

public interface IVideojuegosService {
    
    List<Videojuegos> buscarTodo();
    Videojuegos buscarPorId(Integer idVideojuegos);
    void guardar(Videojuegos videojuegos);
    // ADICIONADO: Contrato para habilitar la eliminación de registros desde la base de datos
    void eliminar(Integer idVideojuegos);

}