package com.andesfin.simulaciones.repository;

import com.andesfin.simulaciones.model.ProductoFinanciero;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductoFinancieroRepository extends JpaRepository<ProductoFinanciero, UUID> { }
