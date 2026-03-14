package com.prueba.api.service;

import com.prueba.api.config.AppProperties;
import com.prueba.api.dto.PolizaResponse;
import com.prueba.api.dto.RiesgoResponse;
import com.prueba.api.entity.Poliza;
import com.prueba.api.entity.Riesgo;
import com.prueba.api.exception.BusinessException;
import com.prueba.api.exception.NotFoundException;
import com.prueba.api.model.EstadoPoliza;
import com.prueba.api.model.TipoPoliza;
import com.prueba.api.repository.PolizaRepository;
import com.prueba.api.repository.RiesgoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PolizaService {

    private final PolizaRepository polizaRepository;
    private final RiesgoRepository riesgoRepository;
    private final AppProperties appProperties;

    public PolizaService(PolizaRepository polizaRepository, RiesgoRepository riesgoRepository, AppProperties appProperties) {
        this.polizaRepository = polizaRepository;
        this.riesgoRepository = riesgoRepository;
        this.appProperties = appProperties;
    }

    public List<PolizaResponse> listarPolizas(Optional<TipoPoliza> tipo, Optional<EstadoPoliza> estado) {
        List<Poliza> polizas;
        if (tipo.isPresent() && estado.isPresent()) {
            polizas = polizaRepository.findByTipoAndEstado(tipo.get(), estado.get());
        } else if (tipo.isPresent()) {
            polizas = polizaRepository.findByTipo(tipo.get());
        } else if (estado.isPresent()) {
            polizas = polizaRepository.findByEstado(estado.get());
        } else {
            polizas = polizaRepository.findAll();
        }
        return polizas.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public List<RiesgoResponse> listarRiesgosDePoliza(Long polizaId) {
        Poliza p = polizaRepository.findById(polizaId).orElseThrow(() -> new NotFoundException("POLIZA_NO_ENCONTRADA", "Póliza no encontrada"));
        return riesgoRepository.findByPolizaId(polizaId).stream().map(this::mapRiesgoResponse).collect(Collectors.toList());
    }

    @Transactional
    public PolizaResponse renovarPoliza(Long polizaId) {
        Poliza p = polizaRepository.findById(polizaId).orElseThrow(() -> new NotFoundException("POLIZA_NO_ENCONTRADA", "Póliza no encontrada"));
        if (p.getEstado() == EstadoPoliza.CANCELADA) {
            throw new BusinessException("POLIZA_CANCELADA_NO_RENOVABLE", "No se puede renovar póliza cancelada");
        }
        // aplicar ipc
        BigDecimal ipc = appProperties.getIpc();
        p.setPrima(p.getPrima().multiply(BigDecimal.ONE.add(ipc)));
        p.setCanon(p.getCanon().multiply(BigDecimal.ONE.add(ipc)));
        p.setEstado(EstadoPoliza.RENOVADA);
        Poliza saved = polizaRepository.save(p);
        return mapToResponse(saved);
    }

    @Transactional
    public PolizaResponse cancelarPoliza(Long polizaId) {
        Poliza p = polizaRepository.findById(polizaId).orElseThrow(() -> new NotFoundException("POLIZA_NO_ENCONTRADA", "Póliza no encontrada"));
        if (p.getEstado() == EstadoPoliza.CANCELADA) {
            throw new BusinessException("POLIZA_YA_CANCELADA", "Póliza ya está cancelada");
        }
        p.setEstado(EstadoPoliza.CANCELADA);
        // cancelar riesgos
        p.getRiesgos().forEach(r -> r.setEstado(com.prueba.api.model.EstadoRiesgo.CANCELADO));
        Poliza saved = polizaRepository.save(p);
        return mapToResponse(saved);
    }

    private PolizaResponse mapToResponse(Poliza p) {
        PolizaResponse resp = new PolizaResponse();
        resp.setId(p.getId());
        resp.setTipo(p.getTipo());
        resp.setEstado(p.getEstado());
        resp.setPrima(p.getPrima());
        resp.setCanon(p.getCanon());
        resp.setFechaInicio(p.getFechaInicio());
        resp.setFechaFin(p.getFechaFin());
        List<RiesgoResponse> riesgos = p.getRiesgos().stream().map(this::mapRiesgoResponse).collect(Collectors.toList());
        resp.setRiesgos(riesgos);
        return resp;
    }

    private RiesgoResponse mapRiesgoResponse(Riesgo r) {
        RiesgoResponse rr = new RiesgoResponse();
        rr.setId(r.getId());
        rr.setDescripcion(r.getDescripcion());
        rr.setEstado(r.getEstado());
        rr.setValorAsegurado(r.getValorAsegurado());
        return rr;
    }
}
