package com.prueba.api.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.annotation.PostConstruct;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

@ConfigurationProperties(prefix = "app")
@Validated
public class AppProperties {

    @NotBlank
    private String apiKey;

    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal ipc = new BigDecimal("0.0510");

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public BigDecimal getIpc() {
        return ipc;
    }

    public void setIpc(BigDecimal ipc) {
        this.ipc = ipc;
    }

    @PostConstruct
    public void validate() {
        if (ipc.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalStateException("app.ipc must be >= 0");
        }
    }
}
