package com.andesfin.simulaciones.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public class SimulacionRequest {

    private UUID usuarioId;
    private List<Item> items;

    public static class Item {
        private UUID productoId;
        private BigDecimal monto;

        public UUID getProductoId() { return productoId; }
        public void setProductoId(UUID productoId) { this.productoId = productoId; }

        public BigDecimal getMonto() { return monto; }
        public void setMonto(BigDecimal monto) { this.monto = monto; }
    }

    public UUID getUsuarioId() { return usuarioId; }
    public void setUsuarioId(UUID usuarioId) { this.usuarioId = usuarioId; }

    public List<Item> getItems() { return items; }
    public void setItems(List<Item> items) { this.items = items; }
}

