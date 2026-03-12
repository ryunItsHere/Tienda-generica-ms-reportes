package com.tiendagenerica.ms_reportes.dto;

import lombok.Data;
import java.util.List;

@Data
public class ReporteTotalDTO {
    private String cedula;
    private String nombreCliente;
    private Integer totalVentas;       // cuántas ventas hizo
    private Double totalFacturado;     // suma de todos sus totales
    private List<VentaDTO> ventas;
}