package com.andesfin.simulaciones.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "simulaciones")
public class Simulacion {

    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(name = "fecha_simulacion", nullable = false)
    private LocalDateTime fechaSimulacion;

    @Column(name = "capital_invertido", nullable = false, precision = 12, scale = 2)
    private BigDecimal capitalInvertido;

    @Column(name = "ganancia_total", nullable = false, precision = 12, scale = 2)
    private BigDecimal gananciaTotal;

    public Simulacion() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public LocalDateTime getFechaSimulacion() { return fechaSimulacion; }
    public void setFechaSimulacion(LocalDateTime fechaSimulacion) { this.fechaSimulacion = fechaSimulacion; }

    public BigDecimal getCapitalInvertido() { return capitalInvertido; }
    public void setCapitalInvertido(BigDecimal capitalInvertido) { this.capitalInvertido = capitalInvertido; }

    public BigDecimal getGananciaTotal() { return gananciaTotal; }
    public void setGananciaTotal(BigDecimal gananciaTotal) { this.gananciaTotal = gananciaTotal; }
}
