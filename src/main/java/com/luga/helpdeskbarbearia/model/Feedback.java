package com.luga.helpdeskbarbearia.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_feedback")
    private Long idFeedback;

    @Column(name = "nota")
    private int nota;

    @Column(name = "comentario")
    private String  comentario;

    @CreationTimestamp
    @Column (name = "data_criacao", nullable = false)
    private LocalDateTime dataCriacao;

    @ManyToOne
    @JoinColumn(name = "id_chamado")
    private Chamado chamado;
}
