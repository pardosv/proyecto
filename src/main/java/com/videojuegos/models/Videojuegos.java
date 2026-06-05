package com.videojuegos.models;

import java.util.Date;
import jakarta.persistence.*; 

@Entity
@Table(name = "Videojuegos")
public class Videojuegos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private String nomVideojuegos;
    private String descripcion;
    private Date fecha;
    private Double costo;
    private boolean activo;
    private Integer destacado;
    private String imagen;
    private String detalles;

    // CAMBIO/AÑADIDO: Atributo auxiliar para la gestión de filtros en memoria e inyección provisional
    @Transient // Evita que JPA intente mapear este campo como una columna física en la BD real
    private Integer idCategoria;

    @ManyToOne
    @JoinColumn(name = "idCategoria") 
    private CategoriaVideojuegos categoriaVideojuegos; 


    // AÑADIDO: Getter y Setter de idCategoria para que el filtro del HomeController compile perfectamente
    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public CategoriaVideojuegos getCategoriaVideojuegos() {
        return categoriaVideojuegos;
    }

    public void setCategoriaVideojuegos(CategoriaVideojuegos categoriaVideojuegos) {
        this.categoriaVideojuegos = categoriaVideojuegos;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomVideojuegos() {
        return nomVideojuegos;
    }

    public void setNomVideojuegos(String nomVideojuegos) {
        this.nomVideojuegos = nomVideojuegos;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Double getCosto() {
        return costo;
    }

    public void setCosto(Double costo) {
        this.costo = costo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Integer getDestacado() {
        return destacado;
    }

    public void setDestacado(Integer destacado) {
        this.destacado = destacado;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public String getDetalles() {
        return detalles;
    }

    public void setDetalles(String detalles) {
        this.detalles = detalles;
    }
}