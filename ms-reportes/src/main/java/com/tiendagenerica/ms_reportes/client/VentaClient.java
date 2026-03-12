package com.tiendagenerica.ms_reportes.client;

import com.tiendagenerica.ms_reportes.dto.VentaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Component
public class VentaClient {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${ms.ventas.url}")
    private String ventasUrl;

    // Obtiene todas las ventas del sistema
    public List<VentaDTO> obtenerTodasLasVentas() {
        try {
            ParameterizedTypeReference<List<VentaDTO>> tipo =
                    new ParameterizedTypeReference<List<VentaDTO>>() {};

            ResponseEntity<List<VentaDTO>> response =
                    restTemplate.exchange(
                            ventasUrl + "/ventas/listar",
                            HttpMethod.GET,
                            null,
                            tipo
                    );
            return response.getBody();
        } catch (Exception e) {
            System.err.println(
                    ">>> Error al obtener ventas: "
                            + e.getMessage());
            return new ArrayList<>();
        }
    }

    // Obtiene ventas de un cliente específico
    public List<VentaDTO> obtenerVentasPorCliente(
            String cedula) {
        try {
            ParameterizedTypeReference<List<VentaDTO>> tipo =
                    new ParameterizedTypeReference<List<VentaDTO>>() {};

            ResponseEntity<List<VentaDTO>> response =
                    restTemplate.exchange(
                            ventasUrl + "/ventas/cliente/" + cedula,
                            HttpMethod.GET,
                            null,
                            tipo
                    );
            return response.getBody();
        } catch (Exception e) {
            System.err.println(
                    ">>> Error al obtener ventas del cliente: "
                            + e.getMessage());
            return new ArrayList<>();
        }
    }
}