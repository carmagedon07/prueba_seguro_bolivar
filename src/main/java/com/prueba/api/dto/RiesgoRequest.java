package com.prueba.api.dto;

import java.math.BigDecimal;

public class RiesgoRequest {
    private String descripcion;
    private BigDecimal valorAsegurado;

    public RiesgoRequest() {}

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getValorAsegurado() {
        return valorAsegurado;
    }

    public void setValorAsegurado(BigDecimal valorAsegurado) {
        this.valorAsegurado = valorAsegurado;
    }
}
