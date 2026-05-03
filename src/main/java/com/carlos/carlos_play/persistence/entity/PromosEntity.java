package com.carlos.carlos_play.persistence.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "Promociones")
public class PromosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 150, unique = true)
    private String titulo;
    @Column(nullable = false, length = 150, unique = true)
    private String descripcion;
    @Column(nullable = false, length = 200, unique = true)
    private String img;
    @Column(columnDefinition = "TEXT")
    private String basesCondiciones;

    @Column(name = "valido_desde", nullable = false)
    private LocalDate validoDesde;

    @Column(name = "valido_hasta", nullable = false)
    private LocalDate validoHasta;


    //Geters and Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getBasesCondiciones() {
        return basesCondiciones;
    }

    public void setBasesCondiciones(String basesCondiciones) {
        this.basesCondiciones = basesCondiciones;
    }
}
