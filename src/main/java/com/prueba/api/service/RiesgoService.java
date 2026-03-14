package com.prueba.api.service;

import com.prueba.api.dto.RiesgoRequest;
import com.prueba.api.dto.RiesgoResponse;
import com.prueba.api.entity.Poliza;
import com.prueba.api.entity.Riesgo;
import com.prueba.api.exception.BusinessException;
import com.prueba.api.exception.NotFoundException;
import com.prueba.api.model.EstadoRiesgo;
import com.prueba.api.model.TipoPoliza;
import com.prueba.api.repository.PolizaRepository;
import com.prueba.api.repository.RiesgoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RiesgoService {

    private final RiesgoRepository riesgoRepository;
    private final PolizaRepository polizaRepository;

    public RiesgoService(RiesgoRepository riesgoRepository, PolizaRepository polizaRepository) {
        this.riesgoRepository = riesgoRepository;
        this.polizaRepository = polizaRepository;
    }

    @Transactional
    public RiesgoResponse agregarRiesgo(Long polizaId, RiesgoRequest req) {
        Poliza p = polizaRepository.findById(polizaId).orElseThrow(() -> new NotFoundException("POLIZA_NO_ENCONTRADA", "Póliza no encontrada"));
        if (p.getTipo() != TipoPoliza.COLECTIVA) {
            throw new BusinessException("TIPO_POLIZA_INVALIDO", "Solo se pueden agregar riesgos a pólizas colectivas");
        }
        long count = riesgoRepository.countByPolizaId(polizaId);
        if (p.getTipo() == TipoPoliza.INDIVIDUAL && count >= 1) {
            throw new BusinessException("MAX_RIESGOS_EXCEDIDOS", "Una póliza individual solo puede tener 1 riesgo");
        }
        Riesgo r = new Riesgo();
        r.setPoliza(p);
        r.setDescripcion(req.getDescripcion());
        r.setEstado(EstadoRiesgo.ACTIVO);
        r.setValorAsegurado(req.getValorAsegurado());
        Riesgo saved = riesgoRepository.save(r);

        RiesgoResponse rr = new RiesgoResponse();
        rr.setId(saved.getId());
        rr.setDescripcion(saved.getDescripcion());
        rr.setEstado(saved.getEstado());
        rr.setValorAsegurado(saved.getValorAsegurado());
        return rr;
    }

    @Transactional
    public void cancelarRiesgo(Long riesgoId) {
        Riesgo r = riesgoRepository.findById(riesgoId).orElseThrow(() -> new NotFoundException("RIESGO_NO_ENCONTRADO", "Riesgo no encontrado"));
        r.setEstado(EstadoRiesgo.CANCELADO);
        riesgoRepository.save(r);
    }
}
