package com.andesfin.simulaciones.repository;

import com.andesfin.simulaciones.model.SimulacionDetalle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SimulacionDetalleRepository extends JpaRepository<SimulacionDetalle, UUID> { }
