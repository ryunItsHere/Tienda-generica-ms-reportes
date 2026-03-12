package com.tiendagenerica.ms_reportes.dto;

import lombok.Data;

@Data
public class ClienteDTO {
    private Long id;
    private String cedula;
    private String nombreCompleto;
    private String email;
    private String telefono;
    private String ciudad;
}