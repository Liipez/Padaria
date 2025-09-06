package com.luiz.padaria.infastructure.repository;

import com.luiz.padaria.infastructure.entiys.Compra;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompraRepository extends JpaRepository<Compra, Long> {
}
