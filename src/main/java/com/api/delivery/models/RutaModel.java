package com.api.delivery.models;
import com.api.delivery.models.EstadoRuta;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "rutas")
public class RutaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "repartidor_id", nullable = false)
    private RepartidorModel repartidor;

    @Column(name = "fecha")
    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoRuta estado;

    @Column(name = "km_estimados", precision = 10, scale = 2)
    private BigDecimal kmEstimados;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "ruta", cascade = CascadeType.ALL)
    private List<RutaPaqueteModel> rutaPaquetes;

    public RutaModel() {
        this.createdAt = LocalDateTime.now();
        this.estado = EstadoRuta.PENDIENTE;
        this.fecha = LocalDate.now();
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public RepartidorModel getRepartidor() { return repartidor; }
    public void setRepartidor(RepartidorModel repartidor) { this.repartidor = repartidor; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public EstadoRuta getEstado() { return estado; }
    public void setEstado(EstadoRuta estado) { this.estado = estado; }
    public BigDecimal getKmEstimados() { return kmEstimados; }
    public void setKmEstimados(BigDecimal kmEstimados) { this.kmEstimados = kmEstimados; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public List<RutaPaqueteModel> getRutaPaquetes() { return rutaPaquetes; }
    public void setRutaPaquetes(List<RutaPaqueteModel> rutaPaquetes) { this.rutaPaquetes = rutaPaquetes; }
}


