package com.andesfin.simulaciones.repository;

import com.andesfin.simulaciones.model.Simulacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SimulacionRepository extends JpaRepository<Simulacion, UUID> { }
