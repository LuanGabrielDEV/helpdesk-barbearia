package com.luga.helpdeskbarbearia.repository;

import com.luga.helpdeskbarbearia.model.Usuario;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface UsuarioRepository extends JpaRepository <Usuario, Long> {
}
