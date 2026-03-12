package com.tiendagenerica.ms_reportes.pdf;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.tiendagenerica.ms_reportes.dto.ReporteTotalDTO;
import com.tiendagenerica.ms_reportes.dto.VentaDTO;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Component
public class PdfGenerator {

    // Fuentes reutilizables
    private static final Font TITULO =
            new Font(Font.FontFamily.HELVETICA, 18,
                    Font.BOLD);
    private static final Font SUBTITULO =
            new Font(Font.FontFamily.HELVETICA, 13,
                    Font.BOLD);
    private static final Font NORMAL =
            new Font(Font.FontFamily.HELVETICA, 10);
    private static final Font NEGRITA =
            new Font(Font.FontFamily.HELVETICA, 10,
                    Font.BOLD);

    // ─────────────────────────────────────────
    // PDF: Todas las ventas
    // ─────────────────────────────────────────
    public byte[] generarReporteTodasVentas(
            List<VentaDTO> ventas) throws Exception {

        Document doc = new Document();
        ByteArrayOutputStream out =
                new ByteArrayOutputStream();
        PdfWriter.getInstance(doc, out);
        doc.open();

        // Título
        doc.add(new Paragraph(
                "Tienda Genérica — Reporte de Ventas",
                TITULO));
        doc.add(new Paragraph(
                "Total de ventas: " + ventas.size(),
                NORMAL));
        doc.add(Chunk.NEWLINE);

        for (VentaDTO venta : ventas) {
            // Encabezado de cada venta
            doc.add(new Paragraph(
                    "Venta #" + venta.getId()
                            + " — Cliente: " + venta.getCedulaCliente()
                            + " — Fecha: " + venta.getFecha(),
                    SUBTITULO));

            // Tabla de detalles
            PdfPTable tabla = new PdfPTable(5);
            tabla.setWidthPercentage(100);
            tabla.setSpacingBefore(5f);

            // Encabezados de tabla
            agregarCeldaEncabezado(tabla, "Producto");
            agregarCeldaEncabezado(tabla, "Cantidad");
            agregarCeldaEncabezado(tabla, "Precio Unit.");
            agregarCeldaEncabezado(tabla, "IVA");
            agregarCeldaEncabezado(tabla, "Subtotal");

            // Filas de detalle
            venta.getDetalles().forEach(d -> {
                tabla.addCell(new Phrase(
                        d.getNombreProducto(), NORMAL));
                tabla.addCell(new Phrase(
                        d.getCantidad().toString(), NORMAL));
                tabla.addCell(new Phrase(
                        "$" + d.getPrecioUnitario(), NORMAL));
                tabla.addCell(new Phrase(
                        "$" + String.format("%.2f", d.getIva()),
                        NORMAL));
                tabla.addCell(new Phrase(
                        "$" + String.format("%.2f",
                                d.getSubtotal()), NORMAL));
            });

            doc.add(tabla);
            doc.add(new Paragraph(
                    "TOTAL: $" + String.format("%.2f",
                            venta.getTotal()), NEGRITA));
            doc.add(Chunk.NEWLINE);
        }

        doc.close();
        return out.toByteArray();
    }

    // ─────────────────────────────────────────
    // PDF: Ventas por cliente con total
    // ─────────────────────────────────────────
    public byte[] generarReporteCliente(
            ReporteTotalDTO reporte) throws Exception {

        Document doc = new Document();
        ByteArrayOutputStream out =
                new ByteArrayOutputStream();
        PdfWriter.getInstance(doc, out);
        doc.open();

        // Título
        doc.add(new Paragraph(
                "Tienda Genérica — Reporte por Cliente",
                TITULO));
        doc.add(Chunk.NEWLINE);

        // Datos del cliente
        doc.add(new Paragraph(
                "Cliente: " + reporte.getNombreCliente(),
                SUBTITULO));
        doc.add(new Paragraph(
                "Cédula: " + reporte.getCedula(), NORMAL));
        doc.add(new Paragraph(
                "Total de compras: "
                        + reporte.getTotalVentas(), NORMAL));
        doc.add(new Paragraph(
                "Total facturado: $"
                        + String.format("%.2f",
                        reporte.getTotalFacturado()), NEGRITA));
        doc.add(Chunk.NEWLINE);

        // Detalle de cada venta
        for (VentaDTO venta : reporte.getVentas()) {
            doc.add(new Paragraph(
                    "Venta #" + venta.getId()
                            + " — " + venta.getFecha(),
                    SUBTITULO));

            PdfPTable tabla = new PdfPTable(4);
            tabla.setWidthPercentage(100);
            tabla.setSpacingBefore(5f);

            agregarCeldaEncabezado(tabla, "Producto");
            agregarCeldaEncabezado(tabla, "Cantidad");
            agregarCeldaEncabezado(tabla, "Precio Unit.");
            agregarCeldaEncabezado(tabla, "Subtotal");

            venta.getDetalles().forEach(d -> {
                tabla.addCell(new Phrase(
                        d.getNombreProducto(), NORMAL));
                tabla.addCell(new Phrase(
                        d.getCantidad().toString(), NORMAL));
                tabla.addCell(new Phrase(
                        "$" + d.getPrecioUnitario(), NORMAL));
                tabla.addCell(new Phrase(
                        "$" + String.format("%.2f",
                                d.getSubtotal()), NORMAL));
            });

            doc.add(tabla);
            doc.add(new Paragraph(
                    "Subtotal venta: $"
                            + String.format("%.2f", venta.getTotal()),
                    NEGRITA));
            doc.add(Chunk.NEWLINE);
        }

        doc.close();
        return out.toByteArray();
    }

    // ─────────────────────────────────────────
    // PDF: Total general del sistema
    // ─────────────────────────────────────────
    public byte[] generarReporteTotalGeneral(
            List<VentaDTO> ventas,
            Double totalGeneral) throws Exception {

        Document doc = new Document();
        ByteArrayOutputStream out =
                new ByteArrayOutputStream();
        PdfWriter.getInstance(doc, out);
        doc.open();

        doc.add(new Paragraph(
                "Tienda Genérica — Resumen General",
                TITULO));
        doc.add(Chunk.NEWLINE);

        doc.add(new Paragraph(
                "Total de ventas registradas: "
                        + ventas.size(), NORMAL));
        doc.add(new Paragraph(
                "Total facturado en el sistema: $"
                        + String.format("%.2f", totalGeneral),
                NEGRITA));
        doc.add(Chunk.NEWLINE);

        // Tabla resumen por venta
        PdfPTable tabla = new PdfPTable(3);
        tabla.setWidthPercentage(100);

        agregarCeldaEncabezado(tabla, "# Venta");
        agregarCeldaEncabezado(tabla, "Cliente");
        agregarCeldaEncabezado(tabla, "Total");

        ventas.forEach(v -> {
            tabla.addCell(new Phrase(
                    v.getId().toString(), NORMAL));
            tabla.addCell(new Phrase(
                    v.getCedulaCliente(), NORMAL));
            tabla.addCell(new Phrase(
                    "$" + String.format("%.2f", v.getTotal()),
                    NORMAL));
        });

        doc.add(tabla);
        doc.close();
        return out.toByteArray();
    }

    // ─────────────────────────────────────────
    // Utilidad: celda con fondo gris
    // ─────────────────────────────────────────
    private void agregarCeldaEncabezado(
            PdfPTable tabla, String texto) {
        PdfPCell celda = new PdfPCell(
                new Phrase(texto, NEGRITA));
        celda.setBackgroundColor(BaseColor.LIGHT_GRAY);
        celda.setPadding(5);
        tabla.addCell(celda);
    }
}