package com.videojuegos.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// 2. Le decimos a Hibernate que esto es una entidad y cómo se llamará la tabla
@Entity
@Table(name = "perfiles")
public class Perfil {
    
    // 3. Definimos la Llave Primaria (ID) y que será Auto-Increméntal en MySQL
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    private String nomPerfil;
    private String descripcion;
    private boolean activo;
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNomPerfil() {
        return nomPerfil;
    }
    public void setNomPerfil(String nomPerfil) {
        this.nomPerfil = nomPerfil;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public boolean isActivo() {
        return activo;
    }
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}