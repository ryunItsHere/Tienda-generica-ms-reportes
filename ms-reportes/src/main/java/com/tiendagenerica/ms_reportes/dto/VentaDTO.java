package com.tiendagenerica.ms_reportes.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class VentaDTO {
    private Long id;
    private String cedulaCliente;
    private LocalDateTime fecha;
    private Double total;
    private List<DetalleVentaDTO> detalles;
}