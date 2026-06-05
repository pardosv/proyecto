package com.videojuegos.controllers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.videojuegos.models.Videojuegos;
import com.videojuegos.services.IVideojuegosService;

@Controller
public class HomeController {

    @Autowired
    private IVideojuegosService videojuegosService;

    @GetMapping("/")
    public String mostrarHome(
            @RequestParam(name = "txtBuscar", required = false) String txtBuscar,
            @RequestParam(name = "idCategoria", required = false, defaultValue = "0") int idCategoria,
            Model model) {
        
        List<Videojuegos> lista = getVideojuegos();
        
        if (txtBuscar != null && !txtBuscar.trim().isEmpty()) {
            lista = lista.stream()
                .filter(juego -> juego.getNomVideojuegos().toLowerCase().contains(txtBuscar.toLowerCase()) 
                              || juego.getDescripcion().toLowerCase().contains(txtBuscar.toLowerCase()))
                .collect(Collectors.toList());
        }
        
        
        if (idCategoria > 0) {
            lista = lista.stream()
                .filter(juego -> juego.getIdCategoria() != null && juego.getIdCategoria() == idCategoria)
                .collect(Collectors.toList());
        }
        
        
        model.addAttribute("videojuegos", lista);
        
        
        model.addAttribute("txtBuscarValue", txtBuscar);
        model.addAttribute("idCategoriaValue", idCategoria);
        
        return "homeVideojuegos"; 
    }

    @GetMapping("/tabla")
    public String mostrarTabla(Model model) {
        List<Videojuegos> lista = getVideojuegos(); 
        model.addAttribute("videojuegos", lista);
        return "tablaVideojuego"; 
    }

    @GetMapping("/listadoVideojuegos")
    public String mostrarListado(Model model) {
        model.addAttribute("listadoVideojuegos", getVideojuegos());
        return "listadoVideojuegos"; 
    }

    @GetMapping("/detalleVideojuego/{id}")
    public String mostrarDetalle(@PathVariable("id") int id, Model model) {
        Videojuegos videojuego = videojuegosService.buscarPorId(id); 
        model.addAttribute("videojuego", videojuego);
        return "detalleVideojuego"; 
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarVideojuego(@PathVariable("id") int id, Model model) {
        model.addAttribute("mensajeEliminado", "El Id del videojuego " + id + " ha sido eliminado exitosamente");
        return "mensaje";
    }

    @GetMapping("/mensaje")
    public String mostrarMensaje() {
        return "mensaje";
    }

    @GetMapping("/formularioCategoria")
    public String mostrarFormularioCategoria() {
        return "formularioCategoria"; 
    }

    @GetMapping("/listaCategoria")
    public String mostrarListadoCategorias() {
        return "listaCategoria"; 
    }

    
    private List<Videojuegos> getVideojuegos() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        List<Videojuegos> lista = new LinkedList<Videojuegos>();
        try {
            // Juego 1
            Videojuegos videojuego1 = new Videojuegos();
            videojuego1.setId(1);
            videojuego1.setNomVideojuegos("The Legend of Zelda: Breath of the Wild");
            videojuego1.setDescripcion("Una aventura de mundo abierto aclamada por la crítica que redefine los límites de la exploración en la saga de Nintendo.");
            videojuego1.setFecha(sdf.parse("03-03-2017"));
            videojuego1.setCosto(59.99);
            videojuego1.setDestacado(1);
            videojuego1.setImagen("videojuego01.png");
            videojuego1.setIdCategoria(1); // Acción / Aventura

            // Juego 2
            Videojuegos videojuego2 = new Videojuegos();
            videojuego2.setId(2);
            videojuego2.setNomVideojuegos("Elden Ring");
            videojuego2.setDescripcion("La obra maestra de FromSoftware y Hidetaka Miyazaki en colaboración con George R.R. Martin, un colosal juego de rol y acción.");
            videojuego2.setFecha(sdf.parse("25-02-2022"));
            videojuego2.setCosto(59.99);
            videojuego2.setDestacado(1);
            videojuego2.setImagen("videojuego02.png");
            videojuego2.setIdCategoria(3); // RPG / Estrategia

            // Juego 3
            Videojuegos videojuego3 = new Videojuegos();
            videojuego3.setId(3);
            videojuego3.setNomVideojuegos("Minecraft");
            videojuego3.setDescripcion("Un juego de mundo abierto centrado en la creatividad y la construcción donde puedes explorar mundos generados infinitamente.");
            videojuego3.setFecha(sdf.parse("18-11-2011"));
            videojuego3.setCosto(26.95);
            videojuego3.setDestacado(0);
            videojuego3.setImagen("videojuego03.png");
            videojuego3.setIdCategoria(3); // RPG / Estrategia

            // Juego 4
            Videojuegos videojuego4 = new Videojuegos();
            videojuego4.setId(4);
            videojuego4.setNomVideojuegos("Hollow Knight");
            videojuego4.setDescripcion("Un desafiante metroidvania en 2D ambientado en un vasto y ruinoso reino de insectos y héroes.");
            videojuego4.setFecha(sdf.parse("24-02-2017"));
            videojuego4.setCosto(14.99);
            videojuego4.setDestacado(0);
            videojuego4.setImagen("videojuego04.png");
            videojuego4.setIdCategoria(1); // Acción / Aventura

            // Juego 5
            Videojuegos videojuego5 = new Videojuegos();
            videojuego5.setId(5);
            videojuego5.setNomVideojuegos("Resident Evil 4 Remake");
            videojuego5.setDescripcion("Una reimaginación total del clásico de supervivencia y acción. Enfrenta amenazas biológicas extremas en una remota aldea europea.");
            videojuego5.setFecha(sdf.parse("24-03-2023"));
            videojuego5.setCosto(59.99);
            videojuego5.setDestacado(1);
            videojuego5.setImagen("videojuego05.png");
            videojuego5.setIdCategoria(2); // Survival Horror

            // Juego 6
            Videojuegos videojuego6 = new Videojuegos();
            videojuego6.setId(6);
            videojuego6.setNomVideojuegos("God of War Ragnarök");
            videojuego6.setDescripcion("Acompaña Kratos y Atreus en un viaje mítico a través de los Nueve Reinos antes de que acontezca la batalla del fin del mundo.");
            videojuego6.setFecha(sdf.parse("09-11-2022"));
            videojuego6.setCosto(69.99);
            videojuego6.setDestacado(0);
            videojuego6.setImagen("videojuego06.png");
            videojuego6.setIdCategoria(1); // Acción / Aventura

            // Juego 7
            Videojuegos videojuego7 = new Videojuegos();
            videojuego7.setId(7);
            videojuego7.setNomVideojuegos("Silent Hill 2 Remake");
            videojuego7.setDescripcion("Enfréntate a las manifestaciones físicas de la culpa en un pueblo cubierto de niebla densa en esta aclamada obra de terror psicológico.");
            videojuego7.setFecha(sdf.parse("08-10-2024"));
            videojuego7.setCosto(69.99);
            videojuego7.setDestacado(1);
            videojuego7.setImagen("videojuego07.png");
            videojuego7.setIdCategoria(2); // Survival Horror

            // Juego 8
            Videojuegos videojuego8 = new Videojuegos();
            videojuego8.setId(8);
            videojuego8.setNomVideojuegos("Dead Space Remake");
            videojuego8.setDescripcion("Repara los sistemas colapsados de la USG Ishimura y sobrevive a una infestación de necromorfos usando desmembramiento táctico.");
            videojuego8.setFecha(sdf.parse("27-01-2023"));
            videojuego8.setCosto(59.99);
            videojuego8.setDestacado(0);
            videojuego8.setImagen("videojuego08.png");
            videojuego8.setIdCategoria(2); // Survival Horror

            // Juego 9
            Videojuegos videojuego9 = new Videojuegos();
            videojuego9.setId(9);
            videojuego9.setNomVideojuegos("Baldur's Gate 3");
            videojuego9.setDescripcion("Reúne a tu grupo y regresa a los Reinos Olvidados en una historia de compañerismo, traición, sacrificio y el atractivo del poder absoluto.");
            videojuego9.setFecha(sdf.parse("03-08-2023"));
            videojuego9.setCosto(59.99);
            videojuego9.setDestacado(1);
            videojuego9.setImagen("videojuego09.png");
            videojuego9.setIdCategoria(3); // RPG / Estrategia

            // Juego 10
            Videojuegos videojuego10 = new Videojuegos();
            videojuego10.setId(10);
            videojuego10.setNomVideojuegos("Street Fighter 6");
            videojuego10.setDescripcion("Evoluciona tus habilidades en las calles con el nuevo medidor Drive System y domina el cuadrilátero en la entrega definitiva de Capcom.");
            videojuego10.setFecha(sdf.parse("02-06-2023"));
            videojuego10.setCosto(59.99);
            videojuego10.setDestacado(1);
            videojuego10.setImagen("videojuego10.png");
            videojuego10.setIdCategoria(4); // Lucha / Peleas

            // Juego 11
            Videojuegos videojuego11 = new Videojuegos();
            videojuego11.setId(11);
            videojuego11.setNomVideojuegos("Mortal Kombat 1");
            videojuego11.setDescripcion("Descubre un universo de Mortal Kombat renacido, creado por el Dios del Fuego Liu Kang, con un nuevo sistema de combate y fatalities brutales.");
            videojuego11.setFecha(sdf.parse("19-09-2023"));
            videojuego11.setCosto(69.99);
            videojuego11.setDestacado(0);
            videojuego11.setImagen("videojuego11.png");
            videojuego11.setIdCategoria(4); // Lucha / Peleas

            // Juego 12
            Videojuegos videojuego12 = new Videojuegos();
            videojuego12.setId(12);
            videojuego12.setNomVideojuegos("Tekken 8");
            videojuego12.setDescripcion("Siente el poder de cada golpe con gráficos de última generación impulsados por Unreal Engine 5 y el agresivo sistema de combate Heat.");
            videojuego12.setFecha(sdf.parse("26-01-2024"));
            videojuego12.setCosto(69.99);
            videojuego12.setDestacado(1);
            videojuego12.setImagen("videojuego12.png");
            videojuego12.setIdCategoria(4); // Lucha / Peleas

            // Inyección generalizada al listado
            lista.add(videojuego1);
            lista.add(videojuego2);
            lista.add(videojuego3);
            lista.add(videojuego4);
            lista.add(videojuego5);
            lista.add(videojuego6);
            lista.add(videojuego7);
            lista.add(videojuego8);
            lista.add(videojuego9);
            lista.add(videojuego10);
            lista.add(videojuego11);
            lista.add(videojuego12);

        } catch (ParseException e) {
            e.printStackTrace();
        }
        return lista;
    }
}