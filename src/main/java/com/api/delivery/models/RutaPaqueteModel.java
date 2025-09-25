package com.api.delivery.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "rutas_paquetes")
public class RutaPaqueteModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ruta_id", nullable = false)
    private RutaModel ruta;

    @ManyToOne
    @JoinColumn(name = "paquete_id", nullable = false)
    private PaqueteModel paquete;

    @Column(name = "orden_entrega")
    private Integer ordenEntrega;

    @Column(name = "entregado")
    private Boolean entregado;

    @Column(name = "fecha_entrega")
    private LocalDateTime fechaEntrega;

    public RutaPaqueteModel() {
        this.entregado = false;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public RutaModel getRuta() { return ruta; }
    public void setRuta(RutaModel ruta) { this.ruta = ruta; }
    public PaqueteModel getPaquete() { return paquete; }
    public void setPaquete(PaqueteModel paquete) { this.paquete = paquete; }
    public Integer getOrdenEntrega() { return ordenEntrega; }
    public void setOrdenEntrega(Integer ordenEntrega) { this.ordenEntrega = ordenEntrega; }
    public Boolean getEntregado() { return entregado; }
    public void setEntregado(Boolean entregado) { this.entregado = entregado; }
    public LocalDateTime getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(LocalDateTime fechaEntrega) { this.fechaEntrega = fechaEntrega; }
}