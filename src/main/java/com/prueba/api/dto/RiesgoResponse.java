package com.prueba.api.dto;

import com.prueba.api.model.EstadoRiesgo;

import java.math.BigDecimal;

public class RiesgoResponse {
    private Long id;
    private String descripcion;
    private EstadoRiesgo estado;
    private BigDecimal valorAsegurado;

    public RiesgoResponse() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public EstadoRiesgo getEstado() {
        return estado;
    }

    public void setEstado(EstadoRiesgo estado) {
        this.estado = estado;
    }

    public BigDecimal getValorAsegurado() {
        return valorAsegurado;
    }

    public void setValorAsegurado(BigDecimal valorAsegurado) {
        this.valorAsegurado = valorAsegurado;
    }
}
