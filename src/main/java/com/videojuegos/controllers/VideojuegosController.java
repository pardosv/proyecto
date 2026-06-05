package com.videojuegos.controllers;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.videojuegos.models.Videojuegos;
import com.videojuegos.services.IVideojuegosService;

@Controller
@RequestMapping("/videojuegos")
public class VideojuegosController {

    @Autowired
    private IVideojuegosService serviceVideojuegos;

    // MODIFICADO: Ahora procesa la eliminación real en MySQL y genera la alerta flotante de éxito
    @GetMapping("/delete")
    public String eliminar(@RequestParam("id") int idVideojuego, RedirectAttributes attributes) {
        // Ejecuta el borrado físico en la base de datos por medio de JPA
        serviceVideojuegos.eliminar(idVideojuego);
        
        // Inyecta el mensaje flash que captura tu vista 'tablaVideojuego.html'
        attributes.addFlashAttribute("msg", "¡El videojuego ha sido eliminado permanentemente del sistema con éxito!");
        
        // Redirecciona al listado refrescando los datos en tiempo real
        return "redirect:/videojuegos/index"; 
    }

    @GetMapping("/view/{id}")
    public String verDetalle(@PathVariable("id") int idVideojuego, Model model) {
        Videojuegos videojuego = serviceVideojuegos.buscarPorId(idVideojuego);
        model.addAttribute("videojuego", videojuego);
        return "detalleVideojuego"; 
    }

    @GetMapping("/create")
    public String crear(Videojuegos videojuego) { 
        return "formularioVideojuego"; 
    }
    
    @PostMapping("/save")
    public String guardar(Videojuegos videojuego, BindingResult result, RedirectAttributes attributes, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("videojuegos", videojuego); // Sincronizado con th:object de la vista
            return "formularioVideojuego"; 
        }
        
        // Blindaje preventivo: Si la imagen llega vacía, evita nulos asignando no-image.png
        if (videojuego.getImagen() == null || videojuego.getImagen().isEmpty()) {
            videojuego.setImagen("no-image.png");
        }
        
        serviceVideojuegos.guardar(videojuego);
        attributes.addFlashAttribute("msg", "¡Videojuego Guardado con Éxito!");
        return "redirect:/videojuegos/index";
    }

    @GetMapping("/index")
    public String mostrarIndex(Model model) {
        List<Videojuegos> lista = serviceVideojuegos.buscarTodo(); 
        model.addAttribute("listadoVideojuegos", lista); 
        model.addAttribute("videojuegos", lista); 
        return "tablaVideojuego"; 
    }

    @InitBinder
    public void initBinder(WebDataBinder webDataBinder) {
        // SINCRONIZADO: Cambiado a dd-MM-yyyy para leer el formato exacto de tu datepicker de JQuery UI
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        webDataBinder.registerCustomEditor(Date.class, new CustomDateEditor(dateFormat, false));
    }
}