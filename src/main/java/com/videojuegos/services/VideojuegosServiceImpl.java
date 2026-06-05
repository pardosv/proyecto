package com.videojuegos.services;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.videojuegos.models.Videojuegos;
import com.videojuegos.repository.VideojuegosRepository;

@Service
public class VideojuegosServiceImpl implements IVideojuegosService {

    // Inyectamos el repositorio que creamos en el paso anterior para conectarnos a MySQL
    @Autowired
    private VideojuegosRepository repoVideojuegos;

    @Override
    public List<Videojuegos> buscarTodo() {
        // MODIFICADO: Ahora lee los 12 juegos reales guardados en la tabla de tu base de datos física
        return repoVideojuegos.findAll();
    }

    @Override
    public Videojuegos buscarPorId(Integer idVideojuego) {
        // Busca de forma segura usando la llave primaria en la tabla
        Optional<Videojuegos> optional = repoVideojuegos.findById(idVideojuego);
        if (optional.isPresent()) {
            return optional.get();
        }
        return null;
    }

    @Override
    public void guardar(Videojuegos videojuego) {
        // MODIFICADO: Guarda físicamente el nuevo videojuego en MySQL
        repoVideojuegos.save(videojuego);
    }

    @Override
    public void eliminar(Integer idVideojuegos) {
        // MODIFICADO: Borra el registro de la tabla usando su ID
        repoVideojuegos.deleteById(idVideojuegos);
    }
}