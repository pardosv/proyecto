package com.videojuegos.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping(value="/categorias")
public class CategoriaController {

    @GetMapping("/index")
    public String mostrarIndex() {
        return "listaCategoria"; // <-- Directo a la raíz corregido
    }

    @GetMapping("/create")
    public String crear() {
        return "formularioCategoria"; // <-- Directo a la raíz corregido
    }

    @PostMapping("/save")
    public String guardar(@RequestParam("nombre") String nombre, @RequestParam("descripcion") String descripcion) {
        System.out.println("Nombre Categoria Libro: " + nombre);
        System.out.println("Descripcion Categoria: " + descripcion);
        return "redirect:/categorias/index";
    }
}