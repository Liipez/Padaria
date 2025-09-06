package com.luiz.padaria.infastructure.repository;

import com.luiz.padaria.infastructure.entiys.Padaria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PadariaRepository extends JpaRepository<Padaria, Long> {
}
