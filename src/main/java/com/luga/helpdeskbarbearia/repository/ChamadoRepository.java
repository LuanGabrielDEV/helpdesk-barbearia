package com.luga.helpdeskbarbearia.repository;

import com.luga.helpdeskbarbearia.model.Chamado;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface ChamadoRepository extends JpaRepository <Chamado, Long> {
}
