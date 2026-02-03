package com.andesfin.simulaciones.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class SimulacionResponse {

    private UUID simulacionId;
    private UUID usuarioId;
    private LocalDateTime fecha;
    private BigDecimal capitalInvertido;
    private BigDecimal gananciaTotal;

    public UUID getSimulacionId() { return simulacionId; }
    public void setSimulacionId(UUID simulacionId) { this.simulacionId = simulacionId; }

    public UUID getUsuarioId() { return usuarioId; }
    public void setUsuarioId(UUID usuarioId) { this.usuarioId = usuarioId; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public BigDecimal getCapitalInvertido() { return capitalInvertido; }
    public void setCapitalInvertido(BigDecimal capitalInvertido) { this.capitalInvertido = capitalInvertido; }

    public BigDecimal getGananciaTotal() { return gananciaTotal; }
    public void setGananciaTotal(BigDecimal gananciaTotal) { this.gananciaTotal = gananciaTotal; }
}
