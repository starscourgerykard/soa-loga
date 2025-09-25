// ========== RepartidorModel.java ==========
package com.api.delivery.models;
import com.api.delivery.models.TipoVehiculo;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "repartidores")
public class RepartidorModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "telefono")
    private String telefono;

    @Enumerated(EnumType.STRING)
    @Column(name = "vehiculo")
    private TipoVehiculo vehiculo;

    @Column(name = "placa_vehiculo")
    private String placaVehiculo;

    @Column(name = "activo")
    private Boolean activo;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "repartidor", cascade = CascadeType.ALL)
    private List<RutaModel> rutas;

    @OneToMany(mappedBy = "repartidor", cascade = CascadeType.ALL)
    private List<SeguimientoGpsModel> seguimientos;

    public RepartidorModel() {
        this.createdAt = LocalDateTime.now();
        this.activo = true;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public TipoVehiculo getVehiculo() { return vehiculo; }
    public void setVehiculo(TipoVehiculo vehiculo) { this.vehiculo = vehiculo; }
    public String getPlacaVehiculo() { return placaVehiculo; }
    public void setPlacaVehiculo(String placaVehiculo) { this.placaVehiculo = placaVehiculo; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public List<RutaModel> getRutas() { return rutas; }
    public void setRutas(List<RutaModel> rutas) { this.rutas = rutas; }
    public List<SeguimientoGpsModel> getSeguimientos() { return seguimientos; }
    public void setSeguimientos(List<SeguimientoGpsModel> seguimientos) { this.seguimientos = seguimientos; }
}

