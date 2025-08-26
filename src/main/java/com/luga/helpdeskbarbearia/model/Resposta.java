package com.luga.helpdeskbarbearia.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

public class Resposta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_resposta")
    private Long idResposta;

    @CreationTimestamp
    @Column(name = "data_resposta", nullable = false)
    private LocalDateTime data_reposta;

    @Column(name = "descricao", nullable = false)
    private String descricao;

    @ManyToOne
    @JoinColumn(name = "id_chamado")
    private Chamado chamado;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    //Getters e Setters
    public Long getIdResposta() {
        return idResposta;
    }

    public void setIdResposta(Long idResposta) {
        this.idResposta = idResposta;
    }

    public LocalDateTime getData_reposta() {
        return data_reposta;
    }

    public void setData_reposta(LocalDateTime data_reposta) {
        this.data_reposta = data_reposta;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Chamado getChamado() {
        return chamado;
    }

    public void setChamado(Chamado chamado) {
        this.chamado = chamado;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
