package com.prueba.api.service;

import com.prueba.api.config.AppProperties;
import com.prueba.api.entity.Poliza;
import com.prueba.api.exception.NotFoundException;
import com.prueba.api.model.EstadoPoliza;
import com.prueba.api.model.TipoPoliza;
import com.prueba.api.repository.PolizaRepository;
import com.prueba.api.repository.RiesgoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PolizaServiceTest {

    private PolizaRepository polizaRepository;
    private RiesgoRepository riesgoRepository;
    private AppProperties appProperties;
    private PolizaService polizaService;

    @BeforeEach
    void setUp() {
        polizaRepository = mock(PolizaRepository.class);
        riesgoRepository = mock(RiesgoRepository.class);
        appProperties = new AppProperties();
        appProperties.setApiKey("123456");
        appProperties.setIpc(new BigDecimal("0.0510"));
        polizaService = new PolizaService(polizaRepository, riesgoRepository, appProperties);
    }

    @Test
    void renovarPoliza_aplicaIpcYSeteaRenovada() {
        Poliza p = new Poliza();
        p.setId(10L);
        p.setTipo(TipoPoliza.INDIVIDUAL);
        p.setEstado(EstadoPoliza.VIGENTE);
        p.setPrima(new BigDecimal("10000"));
        p.setCanon(new BigDecimal("5000"));
        p.setFechaInicio(LocalDate.of(2026,1,1));
        p.setFechaFin(LocalDate.of(2026,12,31));

        when(polizaRepository.findById(10L)).thenReturn(Optional.of(p));
        when(polizaRepository.save(Mockito.any(Poliza.class))).thenAnswer(i -> i.getArgument(0));

        var resp = polizaService.renovarPoliza(10L);

        assertEquals(EstadoPoliza.RENOVADA, resp.getEstado());
        // prima should be 10000 * 1.0510 = 10510.00 -> but we didn't set scale; check multiplicative value
        assertEquals(new BigDecimal("10510.00"), resp.getPrima().setScale(2));
        assertEquals(new BigDecimal("5255.00"), resp.getCanon().setScale(2));
        verify(polizaRepository, times(1)).save(any(Poliza.class));
    }

    @Test
    void renovarPoliza_notFound_throws() {
        when(polizaRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> polizaService.renovarPoliza(99L));
    }
}

