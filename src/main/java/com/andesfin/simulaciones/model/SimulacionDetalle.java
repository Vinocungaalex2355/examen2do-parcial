package com.andesfin.simulaciones.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "simulacion_detalle")
public class SimulacionDetalle {

    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "simulacion_id", nullable = false)
    private Simulacion simulacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private ProductoFinanciero producto;

    @Column(name = "monto_invertido", nullable = false, precision = 12, scale = 2)
    private BigDecimal montoInvertido;

    @Column(name = "ganancia", nullable = false, precision = 12, scale = 2)
    private BigDecimal ganancia;

    public SimulacionDetalle() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public Simulacion getSimulacion() { return simulacion; }
    public void setSimulacion(Simulacion simulacion) { this.simulacion = simulacion; }

    public ProductoFinanciero getProducto() { return producto; }
    public void setProducto(ProductoFinanciero producto) { this.producto = producto; }

    public BigDecimal getMontoInvertido() { return montoInvertido; }
    public void setMontoInvertido(BigDecimal montoInvertido) { this.montoInvertido = montoInvertido; }

    public BigDecimal getGanancia() { return ganancia; }
    public void setGanancia(BigDecimal ganancia) { this.ganancia = ganancia; }
}
