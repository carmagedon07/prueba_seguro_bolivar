package com.prueba.api.dto;

import com.prueba.api.model.EstadoPoliza;
import com.prueba.api.model.TipoPoliza;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class PolizaResponse {
    private Long id;
    private TipoPoliza tipo;
    private EstadoPoliza estado;
    private BigDecimal prima;
    private BigDecimal canon;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private List<RiesgoResponse> riesgos;

    public PolizaResponse() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoPoliza getTipo() {
        return tipo;
    }

    public void setTipo(TipoPoliza tipo) {
        this.tipo = tipo;
    }

    public EstadoPoliza getEstado() {
        return estado;
    }

    public void setEstado(EstadoPoliza estado) {
        this.estado = estado;
    }

    public BigDecimal getPrima() {
        return prima;
    }

    public void setPrima(BigDecimal prima) {
        this.prima = prima;
    }

    public BigDecimal getCanon() {
        return canon;
    }

    public void setCanon(BigDecimal canon) {
        this.canon = canon;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public List<RiesgoResponse> getRiesgos() {
        return riesgos;
    }

    public void setRiesgos(List<RiesgoResponse> riesgos) {
        this.riesgos = riesgos;
    }
}
