package com.tiendagenerica.ms_reportes.dto;

import lombok.Data;

@Data
public class DetalleVentaDTO {
    private Long codigoProducto;
    private String nombreProducto;
    private Integer cantidad;
    private Double precioUnitario;
    private Double iva;
    private Double subtotal;
}