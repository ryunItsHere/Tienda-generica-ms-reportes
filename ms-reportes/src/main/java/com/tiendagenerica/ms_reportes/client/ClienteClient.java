package com.tiendagenerica.ms_reportes.client;

import com.tiendagenerica.ms_reportes.dto.ClienteDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ClienteClient {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${ms.clientes.url}")
    private String clientesUrl;

    // Obtiene datos de un cliente por cédula
    public ClienteDTO obtenerCliente(String cedula) {
        try {
            return restTemplate.getForObject(
                    clientesUrl + "/clientes/buscar/" + cedula,
                    ClienteDTO.class
            );
        } catch (Exception e) {
            System.err.println(
                    ">>> Error al obtener cliente: "
                            + e.getMessage());
            return null;
        }
    }
}