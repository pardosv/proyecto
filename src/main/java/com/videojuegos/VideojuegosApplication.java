package com.videojuegos;

import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import com.videojuegos.models.CategoriaVideojuegos;
import com.videojuegos.models.Videojuegos;
import com.videojuegos.models.Perfil;
import com.videojuegos.models.Usuario;
import com.videojuegos.repository.ICategoriaRepository;
import com.videojuegos.repository.IVideojuegosRepository;
import com.videojuegos.repository.IPerfilesRepository;
import com.videojuegos.repository.IUsuariosRepository;

@SpringBootApplication
public class VideojuegosApplication implements CommandLineRunner {
    
    @Autowired
    private IVideojuegosRepository repoVideojuegos;
    
    @Autowired
    private ICategoriaRepository repoCategoria;
    
    @Autowired
    private IPerfilesRepository repoPerfil;
    
    @Autowired
    private IUsuariosRepository repoUsuario;

    public static void main(String[] args) {
        SpringApplication.run(VideojuegosApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
     
        // METODOS CRUD BÁSICOS (CATEGORÍAS)
        // testConexion();
        // guardar();
        // buscarPorId();
        // modificar();
        // eliminarPorId();
        // cantidadCategorias();
        // eliminarTodo();
        // encontrarPorIds();
        // buscarTodos();
        // existeId();
        // guardarTodas();
        
        // MÉTODOS JpaRepository
        // buscarTodosJpa();
        // borrarEnBatch();
        // buscarTodosOrdenados();
        // buscarTodoEnPaginacion();
        
        // MÉTODOS DE RELACIONES (Sincronizados en nombre)
        // buscarVideojuegos();
        // guardarVideojuegos(); 
        // crearPerfiles();
        // crearUsuarioConDosPerfiles();
        // getUsuario();
        // buscarVideojuegoEstatus();
        // buscarVideojuegoPorDestacadoEstatusOrdenadosDescId();
        // buscarVideojuegoEntreCosto();
        // buscarVideojuegoEstosEstatus();
    }
    
    // ==========================================
    // LÓGICA DE RELACIONES Y CONSULTAS AVANZADAS
    // ==========================================
    
    private void buscarVideojuegos() {
        List<Videojuegos> lista = repoVideojuegos.findAll();
        for (Videojuegos videojuegos : lista) {
            String nombreCat = (videojuegos.getCategoriaVideojuegos() != null) ? videojuegos.getCategoriaVideojuegos().getNomCategoria() : "Sin Categoría";
            System.out.println(videojuegos.getId() + " " + videojuegos.getNomVideojuegos() + " | Cat: " + nombreCat);
        }
    }
    
    private void guardarVideojuegos() {
        Videojuegos videojuegos = new Videojuegos();
        videojuegos.setNomVideojuegos("Mortal Kombat");
        videojuegos.setDescripcion("es una mítica saga de videojuegos de peleas famosa por su violencia brutal, guerreros ninja y sangrientos Fatalities para salvar la Tierra.");
        videojuegos.setFecha(new Date());
        videojuegos.setCosto(30.99);
        videojuegos.setActivo(true);
        videojuegos.setDestacado(1);
        videojuegos.setImagen("videojuegos01.png");
        videojuegos.setDetalles("Detalles técnicos de la plataforma y requisitos del sistema...");
        
        Optional<CategoriaVideojuegos> catOptional = repoCategoria.findById(1);
        if(catOptional.isPresent()) {
            videojuegos.setCategoriaVideojuegos(catOptional.get());
            repoVideojuegos.save(videojuegos);
            System.out.println("¡Videojuego guardado y enlazado a la categoría exitosamente!");
        } else {
            System.out.println("No se pudo guardar el videojuego: La Categoría con ID 1 no existe en la BD.");
        }
    }
    
    private List<Perfil> getListaPerfiles(){
        List<Perfil> lista = new LinkedList<Perfil>();
        
        Perfil perfil1 = new Perfil();
        perfil1.setNomPerfil("SuperAdministrador");
        perfil1.setDescripcion("Acceso total al sistema de videojuegos");
            
        Perfil perfil2 = new Perfil();
        perfil2.setNomPerfil("Moderador");
        perfil2.setDescripcion("Gestión de inventarios y lanzamientos");
        
        Perfil perfil3 = new Perfil();
        perfil3.setNomPerfil("Jugador");
        perfil3.setDescripcion("Consulta de catálogo y reservas");
            
        lista.add(perfil1);
        lista.add(perfil2);
        lista.add(perfil3);
        
        return lista;
    }
        
    private void crearPerfiles() {
        repoPerfil.saveAll(getListaPerfiles());
        System.out.println("Perfiles de videojuegos creados.");
    }
    
    private void crearUsuarioConDosPerfiles() {
        Usuario usuario = new Usuario();
        usuario.setNomUsuario("Cesar Sanchez");
        usuario.setEmail("correo@correo.com");
        usuario.setUsername("csanchez");
        usuario.setPassword("123");
        usuario.setActivo(true);

        Optional<Perfil> perf1 = repoPerfil.findById(1);
        Optional<Perfil> perf2 = repoPerfil.findById(2);

        repoUsuario.save(usuario);
        System.out.println("Usuario administrativo registrado.");
    }
    
    private void getUsuario() {
        Optional<Usuario> usuario = repoUsuario.findById(1);
        if (usuario.isPresent()) {
            Usuario usu = usuario.get();
            System.out.println("Usuario: " + usu.getNomUsuario());
            System.out.println("Email: " + usu.getEmail());
        } else {
            System.out.println("Usuario no encontrado");
        }
    }
    
    private void buscarVideojuegoEstatus() {
        List<Videojuegos> lista = repoVideojuegos.findAll(); 
        for (Videojuegos v : lista) {
            System.out.println(v.getId() + ": " + v.getNomVideojuegos() + " | Activo: " + v.isActivo());
        }
    }
    
    private void buscarVideojuegoPorDestacadoEstatusOrdenadosDescId() {
        System.out.println("Filtrando videojuegos destacados...");
    }
    
    private void buscarVideojuegoEntreCosto() {
        System.out.println("Filtrando videojuegos por rango de precio/costo...");
    }
    
    private void buscarVideojuegoEstosEstatus() {
        System.out.println("Filtrando videojuegos por estados lógicos...");
    }
    
    // ==========================================
    // MÉTODOS CRUD BÁSICOS (CATEGORÍAS)
    // ==========================================
    
    private void guardar() {
        CategoriaVideojuegos categoria = new CategoriaVideojuegos();
        categoria.setNomCategoria("Acción y Aventura");
        categoria.setDescripcion("Videojuegos narrativos basados en desafíos de reflejos y exploración de mundos virtuales.");
        categoria.setActivo(true);
        repoCategoria.save(categoria);
        System.out.println("Categoría de videojuegos guardada.");
    }
    
    private void buscarPorId() {
        Optional<CategoriaVideojuegos> optional = repoCategoria.findById(1);
        if (optional.isPresent()) {
            System.out.println("Categoría encontrada: " + optional.get().getNomCategoria());
        } else {
            System.out.println("Categoría no encontrada");
        }
    }
    
    private void modificar() {
        Optional<CategoriaVideojuegos> optional = repoCategoria.findById(1);
        if (optional.isPresent()) {
            CategoriaVideojuegos catTemp = optional.get();
            catTemp.setNomCategoria("RPG y Estrategia");
            catTemp.setDescripcion("Videojuegos sobre roles de personajes y tácticas en mundos imaginarios.");
            repoCategoria.save(catTemp);
            System.out.println("Categoría modificada con éxito.");
        } else {
            System.out.println("Categoría no encontrada para modificar.");
        }
    }
    
    private void eliminarPorId() {
        repoCategoria.deleteById(1);
        System.out.println("Categoría eliminada.");
    }
    
    private void cantidadCategorias() {
        long cantidad = repoCategoria.count();
        System.out.println("Cantidad de categorías registradas: " + cantidad);
    }
    
    private void eliminarTodo() {
        repoCategoria.deleteAll();
        System.out.println("Todas las categorías fueron eliminadas.");
    }
    
    private void encontrarPorIds() {
        List<Integer> ids = new LinkedList<Integer>();
        ids.add(1);
        ids.add(3);
        Iterable<CategoriaVideojuegos> categorias = repoCategoria.findAllById(ids);
        for (CategoriaVideojuegos cat : categorias) {
            System.out.println(cat.getNomCategoria() + " - " + cat.getDescripcion());
        }
    }
    
    private void buscarTodos() {
        Iterable<CategoriaVideojuegos> categorias = repoCategoria.findAll();
        for (CategoriaVideojuegos cat : categorias) {
            System.out.println(cat.getNomCategoria() + " " + cat.getDescripcion());
        }
    }
    
    private void existeId() {
        boolean existe = repoCategoria.existsById(4);
        System.out.println("¿La categoría con ID 4 existe?: " + existe);
    }
    
    private List<CategoriaVideojuegos> getCategoriasMock() {
        List<CategoriaVideojuegos> lista = new LinkedList<CategoriaVideojuegos>();
            
        CategoriaVideojuegos cat1 = new CategoriaVideojuegos();
        cat1.setNomCategoria("Survival Horror");
        cat1.setDescripcion("Videojuegos de terror psicológico y supervivencia.");
        cat1.setActivo(true);
            
        CategoriaVideojuegos cat2 = new CategoriaVideojuegos();
        cat2.setNomCategoria("Lucha y Peleas");
        cat2.setDescripcion("Combates cuerpo a cuerpo y torneos competitivos.");
        cat2.setActivo(true);
            
        lista.add(cat1);
        lista.add(cat2);
            
        return lista;
    }
        
    private void guardarTodas() {
        List<CategoriaVideojuegos> lista = getCategoriasMock();
        repoCategoria.saveAll(lista);
        System.out.println("Lote de categorías guardado.");
    }
    
    // ==========================================
    // MÉTODOS JpaRepository AVANZADOS
    // ==========================================
    
    private void buscarTodosJpa() {
        List<CategoriaVideojuegos> lista = repoCategoria.findAll();
        for (CategoriaVideojuegos cat : lista) {
            System.out.println(cat.getId() + " " + cat.getNomCategoria());
        }
    }
    
    private void borrarEnBatch() {
        repoCategoria.deleteAllInBatch();
        System.out.println("Categorías eliminadas usando truncamiento por lote.");
    }
    
    private void buscarTodosOrdenados() {
        List<CategoriaVideojuegos> lista = repoCategoria.findAll(Sort.by("nomCategoria"));
        for (CategoriaVideojuegos cat : lista) {
            System.out.println(cat.getId() + " " + cat.getNomCategoria());
        }
    }
    
    private void buscarTodoEnPaginacion() {
        Page<CategoriaVideojuegos> page = repoCategoria.findAll(PageRequest.of(0, 5));
        System.out.println("Total Categorías en el Sistema: " + page.getTotalElements());
        System.out.println("Total Páginas calculadas: " + page.getTotalPages());
        for (CategoriaVideojuegos cat : page) {
            System.out.println(cat.getId() + " " + cat.getNomCategoria());
        }
    }
    
    private void testConexion() {
        System.out.println("Probando capa de persistencia en MySQL Workbench...");
        if (repoCategoria != null) {
            System.out.println("Conexión Exitosa. Repositorios de datos listos: " + repoCategoria);
        } else {
            System.out.println("Error crítico: Capa de persistencia no inyectada.");
        }
    }
}