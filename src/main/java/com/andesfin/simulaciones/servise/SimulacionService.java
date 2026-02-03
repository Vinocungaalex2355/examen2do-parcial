package com.andesfin.simulaciones.service;

import com.andesfin.simulaciones.dto.SimulacionRequest;
import com.andesfin.simulaciones.dto.SimulacionResponse;
import com.andesfin.simulaciones.model.*;
import com.andesfin.simulaciones.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class SimulacionService {

    private final UsuarioRepository usuarioRepository;
    private final ProductoFinancieroRepository productoRepository;
    private final SimulacionRepository simulacionRepository;
    private final SimulacionDetalleRepository detalleRepository;

    public SimulacionService(
            UsuarioRepository usuarioRepository,
            ProductoFinancieroRepository productoRepository,
            SimulacionRepository simulacionRepository,
            SimulacionDetalleRepository detalleRepository
    ) {
        this.usuarioRepository = usuarioRepository;
        this.productoRepository = productoRepository;
        this.simulacionRepository = simulacionRepository;
        this.detalleRepository = detalleRepository;
    }

    @Transactional
    public SimulacionResponse crearSimulacion(SimulacionRequest request) {

        if (request.getUsuarioId() == null) {
            throw new IllegalArgumentException("usuarioId es obligatorio");
        }
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new IllegalArgumentException("Debe enviar al menos 1 producto");
        }

        Usuario usuario = usuarioRepository.findById(request.getUsuarioId())
                .orElseThrow(() -> new IllegalArgumentException("Usuario no existe"));

        BigDecimal totalInvertido = BigDecimal.ZERO;
        BigDecimal gananciaTotal = BigDecimal.ZERO;

        // 1) Calcular totales + validar productos
        for (SimulacionRequest.Item item : request.getItems()) {
            if (item.getProductoId() == null || item.getMonto() == null) {
                throw new IllegalArgumentException("Cada item requiere productoId y monto");
            }
            if (item.getMonto().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("El monto debe ser mayor a 0");
            }

            ProductoFinanciero producto = productoRepository.findById(item.getProductoId())
                    .orElseThrow(() -> new IllegalArgumentException("Producto no existe: " + item.getProductoId()));

            if (producto.getActivo() == null || !producto.getActivo()) {
                throw new IllegalArgumentException("Producto inactivo: " + producto.getNombre());
            }

            totalInvertido = totalInvertido.add(item.getMonto());

            // ganancia = monto * (porcentaje/100)
            BigDecimal gananciaItem = item.getMonto()
                    .multiply(producto.getPorcentajeRetorno())
                    .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);

            gananciaTotal = gananciaTotal.add(gananciaItem);
        }

        // 2) Validar capital disponible
        if (usuario.getCapitalDisponible().compareTo(totalInvertido) < 0) {
            throw new IllegalArgumentException("Capital insuficiente. Disponible: " + usuario.getCapitalDisponible());
        }

        // 3) Crear simulación
        Simulacion simulacion = new Simulacion();
        simulacion.setId(UUID.randomUUID());
        simulacion.setUsuario(usuario);
        simulacion.setFechaSimulacion(LocalDateTime.now());
        simulacion.setCapitalInvertido(totalInvertido.setScale(2, RoundingMode.HALF_UP));
        simulacion.setGananciaTotal(gananciaTotal.setScale(2, RoundingMode.HALF_UP));

        simulacionRepository.save(simulacion);

        // 4) Guardar detalles
        for (SimulacionRequest.Item item : request.getItems()) {
            ProductoFinanciero producto = productoRepository.findById(item.getProductoId()).orElseThrow();

            BigDecimal gananciaItem = item.getMonto()
                    .multiply(producto.getPorcentajeRetorno())
                    .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);

            SimulacionDetalle detalle = new SimulacionDetalle();
            detalle.setId(UUID.randomUUID());
            detalle.setSimulacion(simulacion);
            detalle.setProducto(producto);
            detalle.setMontoInvertido(item.getMonto().setScale(2, RoundingMode.HALF_UP));
            detalle.setGanancia(gananciaItem.setScale(2, RoundingMode.HALF_UP));

            detalleRepository.save(detalle);
        }

        // 5) (Opcional) actualizar capital del usuario
        usuario.setCapitalDisponible(usuario.getCapitalDisponible().subtract(totalInvertido));
        usuarioRepository.save(usuario);

        // 6) Respuesta
        SimulacionResponse response = new SimulacionResponse();
        response.setSimulacionId(simulacion.getId());
        response.setUsuarioId(usuario.getId());
        response.setFecha(simulacion.getFechaSimulacion());
        response.setCapitalInvertido(simulacion.getCapitalInvertido());
        response.setGananciaTotal(simulacion.getGananciaTotal());
        return response;
    }
}
