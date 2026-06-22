/*
 * Project: COFIDI
 * 
 * File: Reporte.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.utilities;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.faces.context.FacesContext;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletResponse;

import mx.com.televisa.cofidi.dto.ReporteGenericoDTO;
import mx.com.televisa.cofidi.entity.XxcofidiFacturaTab;
import mx.com.televisa.cofidi.entity.XxcofidiHistoricoUsuarioTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRExporter;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;

import org.apache.log4j.Logger;

/*
 * Clase encargada de generar los reportes solicitados en la aplicacion
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
public class Reporte implements Serializable {

    private static final long   serialVersionUID = -7706907429110580064L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER         = Logger.getLogger(
                                                         Reporte.class);
    public static final String  lsPDF            = "pdf";
    public static final String  lsXLS            = "xlsx";

    /**
     * Metodo que identifica el tipo de reporte (el formato a exportar) para
     * colocar el encabezado
     * 
     * @param toResponse
     *            El objeto HTTP al que se le colocara el encabezado
     * 
     * @param tsNombreReporte
     *            Nombre que se le dara al archivo sin extension
     * 
     * @param tsTipoReporte
     *            El tipo de archivo que se desea exportar, ej: xls=Excel,
     *            pdf=Formato pdf, etc
     * 
     * @param toJasperPrint
     *            Parametro del JasperReport
     * 
     * @param toOuputStream
     *            El Stream de salida
     * 
     * @return Un objeto exportador generico de Jasper Report
     */
    private JRExporter colocarEncabezado(HttpServletResponse toResponse,
            String tsNombreReporte, String tsTipoReporte,
            JasperPrint toJasperPrint, OutputStream toOuputStream) {

        JRExporter loExporter = null;

        // Para reporte en PDF
        if (lsPDF.contains(tsTipoReporte)) {
            toResponse.setContentType("application/pdf");
            toResponse.setHeader("Content-Disposition", "attachment; filename="
                    + tsNombreReporte + ".pdf");

            loExporter = new JRPdfExporter();
        }
        // Para reporte en Excel .xlsx
        else if (lsXLS.contains(tsTipoReporte)) {
            // Esta linea forzar el formato XLSX, cambiar si es necesario
            // toResponse.setContentType("application/vnd.
            // openxmlformats-officedocument.spreadsheetml.sheet");
            toResponse.setContentType("application/xls");
            toResponse.setHeader("Content-Disposition", "attachment; filename="
                    + tsNombreReporte + ".xlsx");
            loExporter = new JRXlsxExporter();
        }

        loExporter.setParameter(
                JRExporterParameter.JASPER_PRINT, toJasperPrint);
        loExporter.setParameter(
                JRExporterParameter.OUTPUT_STREAM, toOuputStream);

        return loExporter;
    }

    /**
     * Metodo que genera el reporte de usuarios para auditoria
     * 
     * @param taUsuarios
     *            Lista de usuarios que se agregaran al reporte
     * @param taParametros
     *            Parametros enviados al iReport
     * 
     * @return
     */
    public String generarReporteUsuarios(List<XxcofidiUsuarioTab> taUsuarios, // DMAP Comment : Dead Code Detected - The Following Method has no reference generarReporteUsuarios
            Map<String, Object> taParametros) {

        poLOGGER.info("generarReporteUsuarios: ");
        FacesContext loContexto = null;
        OutputStream loOuputStream = null;
        JRExporter loExporter = null;
        try {
            loContexto = FacesContext.getCurrentInstance();
            ServletContext loServletContext = (ServletContext) loContexto
                    .getExternalContext().getContext();
            HttpServletResponse loResponse = (HttpServletResponse) loContexto
                    .getExternalContext().getResponse();

            String lsPath = loServletContext
                    .getRealPath("/reportesJasper/reporteUsuario.jasper");

            JasperPrint loJasperPrint = JasperFillManager.fillReport(lsPath,
                    taParametros, new JRBeanCollectionDataSource(taUsuarios));

            loOuputStream = loResponse.getOutputStream();

            loExporter = colocarEncabezado(loResponse, "reporteUsuarios",
                    lsXLS, loJasperPrint, loOuputStream);

            // Lanzar el reporte
            loExporter.exportReport();

            loOuputStream.flush();
            loContexto.responseComplete();

            poLOGGER.info("Termino, generaReporteUsuarios: ");
        } catch (Throwable e) {
            poLOGGER.error("Error, generaReporteUsuarios: ", e);
            Utils.agregarMsgError("Error, generaReporteUsuarios, favor de "
                    + "verificarlo con el área correspondiente");
        } finally {
            Utils.cerrarRecurso(loOuputStream);
        }
        return Constantes.lsCAD_VACIA;
    }

    /**
     * Metodo que escribe en el reporte generico en la ruta especificada
     * 
     * @param tsRutArchivoFinal
     *            Ruta donde se escribira el archivo final
     * @param toReporteGenerico
     *            Objeto de transporte que lleva toda la informacion necesaria
     *            para formar el reporte
     * 
     * @return true si el reporte se escribio correctamente, false en caso
     *         contrario
     */
    public boolean escribirReporteGenerico(String tsRutArchivoFinal, // DMAP Comment : Dead Code Detected - The Following Method has no reference escribirReporteGenerico
            ReporteGenericoDTO toReporteGenerico, boolean tbIsVersion33) {

        poLOGGER.info("escribirReporteGenerico: ");
        try {
            List<Object> laListaOrigen = new ArrayList<Object>(1);
            laListaOrigen.add(toReporteGenerico);

            Map<String, Object> laParametros = new HashMap<String, Object>();

            String lsRuta = null;
            if (tbIsVersion33) {
                lsRuta = "/mx/com/televisa/cofidi/utilities/generico33.jasper";
            } else {
                lsRuta = "/mx/com/televisa/cofidi/utilities/generico.jasper";
            }
            JasperPrint loJasperPrint = JasperFillManager
                    .fillReport(getClass().getClassLoader()
                            .getResourceAsStream(lsRuta), laParametros,
                            new JRBeanCollectionDataSource(laListaOrigen));

            // Exportar en formato PDF
            JasperExportManager.exportReportToPdfFile(loJasperPrint,
                    tsRutArchivoFinal);
            poLOGGER.info("Termino escribirReporteGenerico: ");
        } catch (JRException e) {
            poLOGGER.error("Error al escribirReporteGenerico: ", e);
            return false;
        } catch (Throwable e) {
            poLOGGER.error("Error desconocido escribirReporteGenerico: ", e);
            return false;
        }
        return true;
    }

    /**
     * Genera el reporte de facturas de la consulta
     * 
     * @param taFacturas
     *            Lista de facturas que seran agregadas al reporte
     * 
     * @return
     */
    public String generarReporteFacturas(List<XxcofidiFacturaTab> taFacturas) { // DMAP Comment : Dead Code Detected - The Following Method has no reference generarReporteFacturas

        poLOGGER.info("generaReporteFacturas: ");
        FacesContext loContexto = null;
        OutputStream loOuputStream = null;
        JRExporter loExporter = null;
        try {
            loContexto = FacesContext.getCurrentInstance();
            ServletContext loServletContext = (ServletContext) loContexto
                    .getExternalContext().getContext();
            HttpServletResponse loResponse = (HttpServletResponse) loContexto
                    .getExternalContext().getResponse();

            String lsPath = loServletContext
                    .getRealPath("/reportesJasper/reporteFacturas.jasper");

            JasperPrint loJasperPrint = JasperFillManager.fillReport(lsPath,
                    null, new JRBeanCollectionDataSource(taFacturas));

            loOuputStream = loResponse.getOutputStream();

            loExporter = colocarEncabezado(loResponse, "reporteFacturas",
                    lsXLS, loJasperPrint, loOuputStream);

            // Lanzar el reporte
            loExporter.exportReport();

            loOuputStream.flush();
            loContexto.responseComplete();

            poLOGGER.info("Termino, generaReporteFacturas: ");
        } catch (JRException e) {
            poLOGGER.error("Error, generaReporteFacturas: ", e);
            Utils.agregarMsgError("Error, generaReporteFacturas: "
                    + e.getCause());
        } catch (IOException e) {
            poLOGGER.error("Error, generaReporteFacturas: ", e);
            Utils.agregarMsgError("Error, generaReporteFacturas: "
                    + e.getCause());
        } catch (Throwable e) {
            poLOGGER.error("Error desconocido, generaReporteFacturas: ", e);
            Utils.agregarMsgError("Error desconocido, generaReporteFacturas: "
                    + e.getCause());
        } finally {
            Utils.cerrarRecurso(loOuputStream);
        }
        return Constantes.lsCAD_VACIA;
    }

    /**
     * Genera el reporte de usuarios ABC
     * 
     * @param taHistoricoUsuarios
     *            Lista de historicos para generar el reporte
     * 
     * @return
     */
    public String generarReporteUsuariosABC( // DMAP Comment : Dead Code Detected - The Following Method has no reference generarReporteUsuariosABC
            List<XxcofidiHistoricoUsuarioTab> taHistoricoUsuarios) {

        poLOGGER.info("generarReporteUsuariosABC:");
        FacesContext loContexto = null;
        OutputStream loOuputStream = null;
        JRExporter loExporter = null;
        try {
            loContexto = FacesContext.getCurrentInstance();
            ServletContext loServletContext = (ServletContext) loContexto
                    .getExternalContext().getContext();
            HttpServletResponse loResponse = (HttpServletResponse) loContexto
                    .getExternalContext().getResponse();

            String lsPath = loServletContext
                    .getRealPath("/reportesJasper/reporteABC.jasper");

            JasperPrint loJasperPrint = JasperFillManager.fillReport(lsPath,
                    null, new JRBeanCollectionDataSource(taHistoricoUsuarios));

            loOuputStream = loResponse.getOutputStream();

            loExporter = colocarEncabezado(loResponse, "reporteUsuariosABC",
                    lsXLS, loJasperPrint, loOuputStream);

            // Lanzar el reporte
            loExporter.exportReport();

            loOuputStream.flush();
            loContexto.responseComplete();

            poLOGGER.info("Termino, generarReporteUsuariosABC: ");
        } catch (JRException e) {
            poLOGGER.error("Error, generarReporteUsuariosABC: ", e);
            Utils.agregarMsgError("Error, generarReporteUsuariosABC: "
                    + e.getCause());
        } catch (IOException e) {
            poLOGGER.error("Error, generarReporteUsuariosABC: ", e);
            Utils.agregarMsgError("Error, generarReporteUsuariosABC: "
                    + e.getCause());
        } catch (Throwable e) {
            poLOGGER.error("Error desconocido, generarReporteUsuariosABC: ", e);
            Utils.agregarMsgError("Error desconocido, generarReporteUsuariosABC: "
                    + e.getCause());
        } finally {
            Utils.cerrarRecurso(loOuputStream);
        }
        return Constantes.lsCAD_VACIA;
    }

}
