package com.tiendagenerica.ms_reportes.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class VentaDTO {
    private Long id;
    private String cedulaCliente;
    private LocalDateTime fecha;
    private Double total;
    private List<DetalleVentaDTO> detalles;
}