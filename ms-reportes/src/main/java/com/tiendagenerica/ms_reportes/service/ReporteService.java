package com.tiendagenerica.ms_reportes.service;

import com.tiendagenerica.ms_reportes.client.ClienteClient;
import com.tiendagenerica.ms_reportes.client.VentaClient;
import com.tiendagenerica.ms_reportes.dto.*;
import com.tiendagenerica.ms_reportes.pdf.PdfGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReporteService {

    @Autowired
    private VentaClient ventaClient;

    @Autowired
    private ClienteClient clienteClient;

    @Autowired
    private PdfGenerator pdfGenerator;

    // ─────────────────────────────────────────
    // Todas las ventas — JSON
    // ─────────────────────────────────────────
    public List<VentaDTO> obtenerTodasLasVentas() {
        return ventaClient.obtenerTodasLasVentas();
    }

    // ─────────────────────────────────────────
    // Todas las ventas — PDF
    // ─────────────────────────────────────────
    public byte[] obtenerTodasLasVentasPdf()
            throws Exception {
        List<VentaDTO> ventas =
                ventaClient.obtenerTodasLasVentas();
        return pdfGenerator.generarReporteTodasVentas(ventas);
    }

    // ─────────────────────────────────────────
    // Ventas por cliente — JSON
    // ─────────────────────────────────────────
    public ReporteTotalDTO obtenerReporteCliente(
            String cedula) {
        List<VentaDTO> ventas =
                ventaClient.obtenerVentasPorCliente(cedula);
        ClienteDTO cliente =
                clienteClient.obtenerCliente(cedula);

        double totalFacturado = ventas.stream()
                .mapToDouble(VentaDTO::getTotal)
                .sum();

        ReporteTotalDTO reporte = new ReporteTotalDTO();
        reporte.setCedula(cedula);
        reporte.setNombreCliente(
                cliente != null
                        ? cliente.getNombreCompleto()
                        : "Cliente no encontrado");
        reporte.setTotalVentas(ventas.size());
        reporte.setTotalFacturado(totalFacturado);
        reporte.setVentas(ventas);

        return reporte;
    }

    // ─────────────────────────────────────────
    // Ventas por cliente — PDF
    // ─────────────────────────────────────────
    public byte[] obtenerReporteClientePdf(String cedula)
            throws Exception {
        ReporteTotalDTO reporte =
                obtenerReporteCliente(cedula);
        return pdfGenerator.generarReporteCliente(reporte);
    }

    // ─────────────────────────────────────────
    // Total general — JSON
    // ─────────────────────────────────────────
    public ReporteTotalDTO obtenerTotalGeneral() {
        List<VentaDTO> ventas =
                ventaClient.obtenerTodasLasVentas();

        double totalGeneral = ventas.stream()
                .mapToDouble(VentaDTO::getTotal)
                .sum();

        ReporteTotalDTO reporte = new ReporteTotalDTO();
        reporte.setNombreCliente("Sistema completo");
        reporte.setTotalVentas(ventas.size());
        reporte.setTotalFacturado(totalGeneral);
        reporte.setVentas(ventas);

        return reporte;
    }

    // ─────────────────────────────────────────
    // Total general — PDF
    // ─────────────────────────────────────────
    public byte[] obtenerTotalGeneralPdf()
            throws Exception {
        List<VentaDTO> ventas =
                ventaClient.obtenerTodasLasVentas();
        double totalGeneral = ventas.stream()
                .mapToDouble(VentaDTO::getTotal)
                .sum();
        return pdfGenerator.generarReporteTotalGeneral(
                ventas, totalGeneral);
    }

    // ─────────────────────────────────────────
    // Total por cliente — JSON
    // ─────────────────────────────────────────
    public ReporteTotalDTO obtenerTotalPorCliente(
            String cedula) {
        return obtenerReporteCliente(cedula);
    }
}