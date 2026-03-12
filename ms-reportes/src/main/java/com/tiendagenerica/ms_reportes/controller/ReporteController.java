package com.tiendagenerica.ms_reportes.controller;

import com.tiendagenerica.ms_reportes.dto.ReporteTotalDTO;
import com.tiendagenerica.ms_reportes.dto.VentaDTO;
import com.tiendagenerica.ms_reportes.service.ReporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reportes")
@CrossOrigin(origins = "*")
public class ReporteController {

    @Autowired
    private ReporteService reporteService;

    // ─────────────────────────────────────────
    // Todas las ventas
    // GET /reportes/ventas
    // GET /reportes/ventas?formato=pdf
    // ─────────────────────────────────────────
    @GetMapping("/ventas")
    public ResponseEntity<?> todasLasVentas(
            @RequestParam(defaultValue = "json")
            String formato) throws Exception {

        if (formato.equalsIgnoreCase("pdf")) {
            byte[] pdf =
                    reporteService.obtenerTodasLasVentasPdf();
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=ventas.pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdf);
        }

        List<VentaDTO> ventas =
                reporteService.obtenerTodasLasVentas();
        return ResponseEntity.ok(ventas);
    }

    // ─────────────────────────────────────────
    // Ventas por cliente con detalle
    // GET /reportes/ventas/{cedula}
    // GET /reportes/ventas/{cedula}?formato=pdf
    // ─────────────────────────────────────────
    @GetMapping("/ventas/{cedula}")
    public ResponseEntity<?> ventasPorCliente(
            @PathVariable String cedula,
            @RequestParam(defaultValue = "json")
            String formato) throws Exception {

        if (formato.equalsIgnoreCase("pdf")) {
            byte[] pdf =
                    reporteService.obtenerReporteClientePdf(
                            cedula);
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=reporte-cliente-"
                                    + cedula + ".pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdf);
        }

        ReporteTotalDTO reporte =
                reporteService.obtenerReporteCliente(cedula);
        return ResponseEntity.ok(reporte);
    }

    // ─────────────────────────────────────────
    // Total general del sistema
    // GET /reportes/total-general
    // GET /reportes/total-general?formato=pdf
    // ─────────────────────────────────────────
    @GetMapping("/total-general")
    public ResponseEntity<?> totalGeneral(
            @RequestParam(defaultValue = "json")
            String formato) throws Exception {

        if (formato.equalsIgnoreCase("pdf")) {
            byte[] pdf =
                    reporteService.obtenerTotalGeneralPdf();
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=total-general.pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdf);
        }

        ReporteTotalDTO reporte =
                reporteService.obtenerTotalGeneral();
        return ResponseEntity.ok(reporte);
    }

    // ─────────────────────────────────────────
    // Total vendido por cliente específico
    // GET /reportes/total/{cedula}
    // GET /reportes/total/{cedula}?formato=pdf
    // ─────────────────────────────────────────
    @GetMapping("/total/{cedula}")
    public ResponseEntity<?> totalPorCliente(
            @PathVariable String cedula,
            @RequestParam(defaultValue = "json")
            String formato) throws Exception {

        if (formato.equalsIgnoreCase("pdf")) {
            byte[] pdf =
                    reporteService.obtenerReporteClientePdf(
                            cedula);
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=total-cliente-"
                                    + cedula + ".pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdf);
        }

        ReporteTotalDTO reporte =
                reporteService.obtenerTotalPorCliente(cedula);
        return ResponseEntity.ok(reporte);
    }
}