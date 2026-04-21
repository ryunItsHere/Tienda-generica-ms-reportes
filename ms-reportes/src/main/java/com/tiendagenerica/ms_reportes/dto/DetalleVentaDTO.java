package com.tiendagenerica.ms_reportes.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DetalleVentaDTO {
    @JsonProperty("codigoProducto")
    private Long codigoProducto;
    @JsonProperty("nombreProducto")
    private String nombreProducto;
    private Integer cantidad;
    private Double precioUnitario;
    private Double iva;
    private Double subtotal;
}