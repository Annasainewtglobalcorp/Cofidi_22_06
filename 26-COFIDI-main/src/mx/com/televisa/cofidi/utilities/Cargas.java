/*
 * Project: COFIDI
 * 
 * File: Cargas.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.utilities;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.xml.bind.JAXBException;

import mx.com.televisa.cofidi.cfd.Comprobante;
import mx.com.televisa.cofidi.cfdi.TUbicacionFiscal;
import mx.com.televisa.cofidi.cfdi33.Comprobante.CfdiRelacionados.CfdiRelacionado;
import mx.com.televisa.cofidi.cfdi33.Comprobante.Complemento;
import mx.com.televisa.cofidi.cfdi33.Comprobante.Conceptos.Concepto;
import mx.com.televisa.cofidi.cfdi33.Comprobante.Conceptos.Concepto.InformacionAduanera;
import mx.com.televisa.cofidi.commonbd.Commonbd;
import mx.com.televisa.cofidi.dto.ConceptoDTO;
import mx.com.televisa.cofidi.dto.ReporteGenericoDTO;
import mx.com.televisa.cofidi.entity.XxcofidiDocumentoTab;
import mx.com.televisa.cofidi.entity.XxcofidiFacturaTab;
import mx.com.televisa.cofidi.entity.XxcofidiOrigenCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiPacCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiParametroCtTab;
import mx.com.televisa.cofidi.retenciones.Retenciones;

import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.apache.xerces.dom.ElementNSImpl;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;

import com.google.common.io.Files;

/*
 * Implementación de los procesos de Carga de Facturas a la Base de Datos
 * 
 * @author ItWeb / Ramsses Solis Hernandez
 * 
 * Hace uso de JAXB para generar el objeto con la informacion de la
 * factura en XML para cada uno de los tres tipos de factura
 * requeridos:CFDI, CFD y Retenciones
 * 
 * @version 1.0.0
 * 
 * @date Marzo 12, 2015 at 16:17
 */
@Name("cargas")
@Scope(ScopeType.APPLICATION)
public class Cargas implements Serializable {

    // Variable autogenerada por la herramienta
    private static final long serialVersionUID = 5092853943202564015L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER = Logger.getLogger(Cargas.class);
    public static boolean pbCargaEnEjecucion = false;
    public static boolean pbEjecutar = true;

    @In(value = "#{entityManager}")
    private EntityManager poEntityManager;
    @In(value = "#{commonbd}")
    private Commonbd poCommonbd;

    /***
     * Metodo getter de pbCargaEnEjecucion
     * 
     * @return
     */
    public static boolean isPbCargaEnEjecucion() {
        return pbCargaEnEjecucion;
    }

    /***
     * Metodo setter de pbCargaEnEjecucion
     * 
     * @param pbCargaEnEjecucion
     */
    public static void setPbCargaEnEjecucion(boolean pbCargaEnEjecucion) {
        Cargas.pbCargaEnEjecucion = pbCargaEnEjecucion;
    }

    public static boolean isPbEjecutar() { // DMAP Comment : Dead Code Detected - The Following Method has no reference isPbEjecutar
        return pbEjecutar;
    }

    public static void setPbEjecutar(boolean pbEjecutar) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPbEjecutar
        Cargas.pbEjecutar = pbEjecutar;
    }

    /***
     * Metodo para hacer la carga inicial a partir de los origenes y pacs
     * definidos
     */
    public String cargaInicialFile() { // DMAP Comment : Dead Code Detected - The Following Method has no reference cargaInicialFile

        if (!pbCargaEnEjecucion) {

            pbCargaEnEjecucion = true;

            String lsFileSep = File.separator;
            String lsRootPath = "D:" + lsFileSep + "SFTP" + lsFileSep
                    + "HISTORICO" + lsFileSep;

            List<String> laPacs = new ArrayList<String>();
            laPacs.add("TRALIX");
            laPacs.add("EDICOM");
            List<String> laOrigenes = new ArrayList<String>();
            laOrigenes.add("INGRESOS");
            laOrigenes.add("EGRESOS");
            String lsRes = Constantes.lsCAD_VACIA;
            pbEjecutar = false;
            for (String lsPac : laPacs) {
                for (String lsOrigen : laOrigenes) {
                    long liTInicio, liTFin, liTiempo;
                    liTInicio = System.currentTimeMillis();

                    // CARGA CICLICA HASTA QUE NO QUEDEN MAS ARCHIVOS XML EN LA
                    // CARPETA

                    StringBuilder loStrBuilder = new StringBuilder();

                    loStrBuilder.append(lsRootPath).append(lsPac)
                            .append(lsFileSep).append(lsOrigen);
                    String lsROOT_DIR_PATH = loStrBuilder.toString();
                    File loDirectorioRaiz = new File(lsROOT_DIR_PATH);

                    if (loDirectorioRaiz.exists()
                            && loDirectorioRaiz.isDirectory()) {

                        // Generar archivo de texto PROCESAR
                        File loProcessFile = new File(lsROOT_DIR_PATH
                                + lsFileSep + "PROCESAR.txt");
                        try {
                            loProcessFile.createNewFile();
                        } catch (IOException e) {
                            poLOGGER.error(
                                    "Error al crear archivo PROCESAR.txt: ", e);
                        }

                        try {

                            // Se comenta esta linea porque ya no se usara este
                            // metodo, solo se utilizo para la primera carga de
                            // COFIDI 1.0
//                            lsRes = cargaInicialFileMultiPacs(lsRootPath,
//                                    lsPac, lsOrigen, poEntityManager, 100);
                            if (!lsRes.isEmpty()) {
                                lsRes += " de " + lsPac + " - " + lsOrigen;
                            }
                        } catch (Exception e) {
                            poLOGGER.error("Error cargaInicialFileMultiPacs: ",
                                    e);
                        }
                    }

                    liTFin = System.currentTimeMillis();
                    liTiempo = liTFin - liTInicio;
                    poLOGGER.info("Tiempo de ejecucion en milisegundos: "
                            + liTiempo);
                    if (!lsRes.isEmpty()) {
                        Utils.agregarMsgInfo(lsRes);
                    }
                }

            }
            poLOGGER.info("PbEjecutar: " + pbEjecutar);
            Utils.agregarMsgInfo("Proceso terminado con exito");
            pbCargaEnEjecucion = false;
            // Sugerir al SO que ejecute el recolector de basura
            System.gc();
            return pbEjecutar ? "/cargaInicial2.seam" : "/cargaInicial.seam";
        } else {
            Utils.agregarMsgInfo("Ya hay un proceso de carga en marcha");
        }
        return Constantes.lsCAD_VACIA;
    }

    /***
     * Metodo que carga los comprobantes a la base de datos
     * 
     * @param tsRootPath
     *            Ruta raiz de donde se extraeran los comprobantes, se
     *            complementa con el pac y origen
     * 
     * @param tsPacName
     *            Nombre del Pac
     * 
     * @param toOrigen
     *            Origen
     * 
     * @param toEntityManager
     *            Entity manager para persistencia
     * 
     *            Ejemplo de ruta formada D:/SFTP/TRALIX/INGRESOS donde:
     *            tsRootPath = D:/SFTP/ tsPacName = TRALIX tsOrigen = INGRESOS
     * @return
     */
    public String cargaInicialFileMultiPacs(String tsRootPath,
            String tsPacName, XxcofidiOrigenCtTab toOrigen,
            EntityManager toEntityManager, int tiNoArchivosPorBloque) {

        // Fecha DEL DIA
        String lsFecDelDia = Utils.formatearFecha(new Date(), Utils.liYYYYMMDD);
        // Nombre del archivo renobrado
        String lsNomNuevo = "";

        XxcofidiDocumentoTab loDocXml = null;
        XxcofidiDocumentoTab loDocPdf = null;
        XxcofidiFacturaTab loFactura = null;

        /**
         * 0.- Leer informacion del origen de datos
         */
        String lsFileSep = File.separator;
        StringBuilder loStrBuilder = new StringBuilder();

        // Root
        loStrBuilder.append(tsRootPath).append(tsPacName).append(lsFileSep)
                .append(toOrigen.getOrigen());
        String lsROOT_DIR_PATH = loStrBuilder.toString();
        // Validar las rutas
        // poLOGGER.info("lsROOT_DIR_PATH: " + lsROOT_DIR_PATH);

        // Path XMLs
        String lsXML_DIR_PATH = lsROOT_DIR_PATH;

        // Path PDFs
        String lsPDF_DIR_PATH = lsROOT_DIR_PATH;

        // Path Procesados
        loStrBuilder.setLength(0);
        loStrBuilder.append(lsROOT_DIR_PATH).append(lsFileSep)
                .append("PROCESADOS");
        String PREOCESADOS_DIR_PATH = loStrBuilder.toString();

        poLOGGER.info("Root: " + lsROOT_DIR_PATH);
        
        Utils.crearCarpeta(PREOCESADOS_DIR_PATH);

        // Path archivo PROCESAR.txt bandera
        String ls_ARCHIVO_FLAG_PROCESAR = lsROOT_DIR_PATH + lsFileSep
                + "PROCESAR.txt";
        File loArchivoBandera = new File(ls_ARCHIVO_FLAG_PROCESAR);
        if (!loArchivoBandera.exists()) {
            return Constantes.lsCAD_VACIA;
        }

        /**
         * 2.-Obtener lista de archivos a procesar
         */

        // --------TRAYENDO FILES
        File[] laFiles = readDirectoryFileNames(lsXML_DIR_PATH);
        Set<File> laFilesSet = new HashSet<File>(Arrays.asList(laFiles));
        poLOGGER.info("PROCESAR " + tiNoArchivosPorBloque + " DE "
                + laFiles.length);
        String lsMsgProcesados = "Se procesaron " + tiNoArchivosPorBloque
                + " de " + laFiles.length;
        // Validar si alguna relacion pac-origen-historico aun cuenta con
        // archivos por procesar
        if (!laFilesSet.isEmpty()) {
            // este pac-origen tiene archivos por procesar
            pbEjecutar = true;
        }
        int liContador = 0;
        for (File loFile : laFilesSet) {

            if (liContador == tiNoArchivosPorBloque) {
                break;
            }

            // Validar que sea archivo
            if (loFile.isDirectory()) {
                continue;
            }

            // Validar tamanio archivo
            if (loFile.length() <= 0) {
                continue;
            }
            // Validar que sea un xml
            if (!loFile.getName().toLowerCase().endsWith(".xml")) {
                continue;
            }

            File loFileXml = loFile;

            if (!loFileXml.exists()) {
                // Sino existe el XML nos pasamos al siguiente archivo
                continue;
            }

            boolean lbPdfExists = false;
            String lsPdfName = loFile.getName().toLowerCase()
                    .replace(".xml", ".pdf");
            String lsPathPdf = lsPDF_DIR_PATH + lsFileSep + lsPdfName;
            File loFilePdf = new File(lsPathPdf);

            if (loFilePdf.exists()) {
                if (loFilePdf.length() > 0) {
                    lbPdfExists = true;
                } else {
                    lbPdfExists = false;
                }

            } else {
                lbPdfExists = false;
            }

            /**
             * VALIDAR QUE VERSION DE XML ES(CFD,CFDI o Retenciones)
             */

            List<String> laAllLines = new ArrayList<String>(0);
            try {
                laAllLines = Files.readLines(loFileXml, StandardCharsets.UTF_8);
            } catch (IOException e1) {
                laAllLines = new ArrayList<String>(0);
                poLOGGER.error(e1);
            }

            int liTipoXml = 0;
            boolean lbComprobante = false;

            for (String lsLine : laAllLines) {
                if (lbComprobante || lsLine.contains("Comprobante")) {
                    lbComprobante = true;
                } else if (lsLine.contains("Retenciones")) {
                    liTipoXml = 1;
                    break;
                }

                // Verificar si contiene la palabra version
                if (lbComprobante
                        && StringUtils.containsIgnoreCase(lsLine, "version")) {
                    lbComprobante = false;
                    lsLine = lsLine.toLowerCase();
                    String lsTmpVersion = lsLine.substring(lsLine
                            .indexOf("version"));
                    int liIndicePrimerComilla = lsTmpVersion.indexOf("\"") + 1;
                    lsTmpVersion = lsTmpVersion
                            .substring(liIndicePrimerComilla);
                    int liIndiceSegundaComilla = lsTmpVersion.indexOf("\"");
                    lsTmpVersion = lsTmpVersion.substring(0,
                            liIndiceSegundaComilla);
                    lsTmpVersion = lsTmpVersion.trim();
                    if ("2.0".equals(lsTmpVersion) || "2.2".equals(lsTmpVersion)) {
                        liTipoXml = 2;
                        break;
                    } else if ("3.2".equals(lsTmpVersion) || "3.0".equals(lsTmpVersion)) {
                        liTipoXml = 3;
                        break;
                    } else if ("3.3".equals(lsTmpVersion)) {
                        // para procesar la version 3.3
                        liTipoXml = 4;
                        break;
                    }
                }
            }

            /**
             * 3.1.- Crear objeto JAXB a partir del XML
             */

            switch (liTipoXml) {

            case 4:
                // procesar aqui la version CFDI(3.3)
                poLOGGER.info("Procesar la version 3.3");
                procesarCFDI33(toEntityManager, loFileXml, tsPacName, toOrigen,
                        loFilePdf, PREOCESADOS_DIR_PATH, lsFecDelDia);

                break;

            case 3:

                // version CFDI(3.2)
                try {
                    mx.com.televisa.cofidi.cfdi.Comprobante loCfdi = JaxbUtils
                            .convertXmltoComprobanteCfdi(loFileXml
                                    .getAbsolutePath());

                    // Se obtiene el nuevo nombre del archivo version 3.2
                    lsNomNuevo = Utils.getNombreNuevoComprobanteV32(loCfdi,
                            obtenerUuidCfdi(loCfdi), lsFecDelDia);

                    // Pesistencia
                    if (toEntityManager == null || !toEntityManager.isOpen()) {
                        // toEntityManager es NULL
                        break;
                    }
                    try {

                        // Objetos a mapear

                        loDocXml = new XxcofidiDocumentoTab();
                        loDocPdf = new XxcofidiDocumentoTab();
                        loFactura = new XxcofidiFacturaTab();

                        /**
                         * 3.2.- Mapear Objeto JAXB a Objeto Entity
                         */
                        loFactura = fillFacturaTabFromCfdi(loCfdi, tsPacName,
                                toOrigen.getOrigen());

                        /**
                         * 3.4- Guardar BLOB xml Si se guarda con exito
                         * renombrarlo
                         */
                        // XML

                        loDocXml.setNomArchivo(lsNomNuevo);
                        loDocXml.setTipoArchivo("xml");
                        loDocXml.setArchivo(Utils.convertirBlob(loFileXml));

                        toEntityManager.persist(loDocXml);
                        toEntityManager.flush();

                        loStrBuilder.setLength(0);
                        loStrBuilder.append(PREOCESADOS_DIR_PATH)
                                .append(File.separator).append(lsNomNuevo)
                                .append(".pdf");
                        String lsArchivoPdfFinal = loStrBuilder.toString();
                        // Validar aqui los parametros de configuracion del
                        // origen:
                        // procesar XML y PDF o solo XML
                        boolean lbPdfGenerado = false;
                        if (toOrigen.isProcesarSoloXml()) {
                            // Generar por defecto el formato generico v 3.2
                            ReporteGenericoDTO loRepGenDto = llenaReporteFromCfdi(loCfdi);
                            lbPdfGenerado = generarPdf(lsArchivoPdfFinal,
                                    loRepGenDto, false);
                            if (lbPdfGenerado) {
                                loDocPdf.setArchivo(Utils
                                        .convertirBlob(lsArchivoPdfFinal));
                            }

                        } else {
                            // Procesar ambos XML y PDF, sino existe el pdf, se
                            // tiene generar y guardar en el formato version 3.2
                            lbPdfGenerado = loFilePdf.exists();
                            if (lbPdfGenerado) {
                                loDocPdf.setArchivo(Utils
                                        .convertirBlob(loFilePdf));

                            } else {
                                // Generar PDF CFDI version 3.2
                                ReporteGenericoDTO loRepGenDto =
                                        llenaReporteFromCfdi(loCfdi);

                                lbPdfGenerado = generarPdf(lsArchivoPdfFinal,
                                        loRepGenDto, false);
                                if (lbPdfGenerado) {
                                    loDocPdf.setArchivo(Utils
                                            .convertirBlob(lsArchivoPdfFinal));
                                }
                            }
                        }

                        if (lbPdfGenerado) {
                            loDocPdf.setNomArchivo(lsNomNuevo);
                            loDocPdf.setTipoArchivo("pdf");

                            toEntityManager.persist(loDocPdf);
                            toEntityManager.flush();
                            // settear el documento resultante
                    loFactura
                            .setXxcofidiDocumentoTabByIdDocumentoPdfFk(loDocPdf);
                        }

                        /**
                         * Guardar BLOBS
                         */
                        // DOCUMENTOS
                    loFactura
                            .setXxcofidiDocumentoTabByIdDocumentoXmlFk(loDocXml);

                        toEntityManager.persist(loFactura);
                        toEntityManager.flush();

                        /**
                         * Mover Archivos a carpeta procesados
                         */
                        loStrBuilder.setLength(0);
                        loStrBuilder.append(PREOCESADOS_DIR_PATH)
                                .append(lsFileSep).append(lsNomNuevo)
                                .append(".xml");
                        String lsPathXmlMovedFile = loStrBuilder.toString();
                        File loMovedFileXml = new File(lsPathXmlMovedFile);

                        if (loFileXml.renameTo(loMovedFileXml)) {

                            if (lbPdfExists) {
                                loStrBuilder.setLength(0);
                                loStrBuilder.append(PREOCESADOS_DIR_PATH)
                                        .append(lsFileSep).append(lsNomNuevo)
                                        .append(".pdf");
                                String lsPathPdfMovedFile = loStrBuilder
                                        .toString();

                                File loMovedFilePdf = new File(
                                        lsPathPdfMovedFile);

                                if (loFilePdf.renameTo(loMovedFilePdf)) {
                                    // PDF SUCCESSFUL MOVE
                                } else {
                                    poLOGGER.error("PDF FAIL MOVE :(");
                                }
                            }
                        } else {
                            poLOGGER.error("XML, Error al mover: "
                                    + loMovedFileXml);
                        }

                    } catch (Exception e) {
                        poLOGGER.error("Error en persistencia CFDI", e);
                    }

                } catch (JAXBException e) {
                    poLOGGER.error("Errorcode: " + e.getErrorCode());
                }
                // version CFDI(3)

                break;

            case 2:

                // version CFD(2)
                // Ahora esta para CFD (Version 2.0)
                try {
                    Comprobante loCfd = JaxbUtils
                            .convertXmltoComprobanteCfd(loFileXml
                                    .getAbsolutePath());

                    // Se obtiene el nuevo nombre del archivo version 2
                    lsNomNuevo = Utils.getNombreNuevoComprobanteV2(loCfd,
                            lsFecDelDia);

                    // Pesistencia
                    if (toEntityManager != null) {

                        try {

                            loDocXml = new XxcofidiDocumentoTab();
                            loDocPdf = new XxcofidiDocumentoTab();
                            loFactura = new XxcofidiFacturaTab();

                            /**
                             * 3.2.- Mapear Objeto JAXB a Objeto Entity
                             */
                            loFactura = fillFacturaTabFromCfd(loCfd, tsPacName,
                                    toOrigen.getOrigen());

                            /**
                             * Guardar BLOB xml Si se guarda con exito
                             * renombrarlo
                             */

                            // XML
                            loDocXml.setNomArchivo(lsNomNuevo);
                            loDocXml.setTipoArchivo("xml");
                            loDocXml.setArchivo(Utils.convertirBlob(loFileXml));

                            toEntityManager.persist(loDocXml);
                            toEntityManager.flush();

                            /**
                             * Guardar BLOB pdf Verificar si existe, de ser asi
                             * guardarlo y renombrarlo Si NO generarlo primero
                             * 
                             */

                            if (lbPdfExists) {

                                loDocPdf.setNomArchivo(lsNomNuevo);
                                loDocPdf.setTipoArchivo("pdf");
                                loDocPdf.setArchivo(Utils
                                        .convertirBlob(loFilePdf));

                                toEntityManager.persist(loDocPdf);
                                toEntityManager.flush();

                            } else {
                                // Generar PDF para CFD
                                loStrBuilder.setLength(0);
                                loStrBuilder.append(PREOCESADOS_DIR_PATH)
                                        .append(lsFileSep).append(lsNomNuevo)
                                        .append(".pdf");
                                String lsRutaArchivoFinal = loStrBuilder
                                        .toString();

                                ReporteGenericoDTO loRepGenDto =
                                        llenaReporteFromCfd(loCfd);

                                if (generarPdf(lsRutaArchivoFinal, loRepGenDto,
                                        false)) {

                                    loDocPdf.setNomArchivo(lsNomNuevo);
                                    loDocPdf.setTipoArchivo("pdf");
                                    loDocPdf.setArchivo(Utils
                                            .convertirBlob(lsRutaArchivoFinal));

                                    toEntityManager.persist(loDocPdf);
                                    toEntityManager.flush();

                                    // Ya existe pdf cambiar bandera
                                    // lbPdfExists = true;

                                } else {
                                    // No se pudo generar el PDF
                                }

                            }

                            /**
                             * Guardar BLOBS
                             */
                            // DOCUMENTO
                    loFactura
                            .setXxcofidiDocumentoTabByIdDocumentoXmlFk(loDocXml);

                    loFactura
                            .setXxcofidiDocumentoTabByIdDocumentoPdfFk(loDocPdf);

                            toEntityManager.persist(loFactura);
                            toEntityManager.flush();

                            /**
                             * Mover Archivos a carpeta procesados
                             */
                            loStrBuilder.setLength(0);
                            loStrBuilder.append(PREOCESADOS_DIR_PATH)
                                    .append(lsFileSep).append(lsNomNuevo)
                                    .append(".xml");
                            String lsPathXmlMovedFile = loStrBuilder.toString();

                            File loMovedFileXml = new File(lsPathXmlMovedFile);

                            if (loFileXml.renameTo(loMovedFileXml)) {
                                // XML SUCCESSFUL MOVE!!!!!!

                                if (lbPdfExists) {
                                    loStrBuilder.setLength(0);
                                    loStrBuilder.append(PREOCESADOS_DIR_PATH)
                                            .append(lsFileSep)
                                            .append(lsNomNuevo).append(".pdf");
                                    String lsPathPdfMovedFile = loStrBuilder
                                            .toString();

                                    File loMovedFilePdf = new File(
                                            lsPathPdfMovedFile);

                                    if (loFilePdf.renameTo(loMovedFilePdf)) {
                                        // PDF SUCCESSFULMOVE
                                    } else {
                                        poLOGGER.error("PDF FAIL MOVE :(");
                                    }
                                }
                            } else {
                                poLOGGER.error("XML FAIL MOVE :(");
                            }

                        } catch (Exception e) {
                            poLOGGER.error("Error en persistencia CFD", e);
                        }

                    } else {
                        // toEntityManager es NULL
                    }

                } catch (JAXBException e) {
                    poLOGGER.error("Errorcode: " + e.getErrorCode());
                    poLOGGER.error("Errorcode: " + e);
                }
                // version CFD(2)

                break;

            case 1:

                // version RETENCIONES
                try {
                    Retenciones loCRet = JaxbUtils
                            .convertXmltoComprobanteRetenciones(loFileXml
                                    .getAbsolutePath());

                    // Se obtiene el nuevo nombre del archivo version 2
                    lsNomNuevo = Utils.getNombreNuevoRetenciones(loCRet,
                            obtenerUuidRetenciones(loCRet), lsFecDelDia);

                    // Pesistencia
                    if (toEntityManager != null) {

                        try {

                            // Objetos a mapear

                            loDocXml = new XxcofidiDocumentoTab();
                            loDocPdf = new XxcofidiDocumentoTab();
                            loFactura = new XxcofidiFacturaTab();

                            /**
                             * 3.2.- Mapear Objeto JAXB a Objeto Entity
                             */
                            loFactura = fillFacturaTabFromRetenciones(loCRet,
                                    tsPacName, toOrigen.getOrigen());

                            /**
                             * Guardar BLOB xml
                             */
                            // XML
                            loDocXml.setNomArchivo(lsNomNuevo);
                            loDocXml.setTipoArchivo("xml");
                            loDocXml.setArchivo(Utils.convertirBlob(loFileXml));

                            toEntityManager.persist(loDocXml);
                            toEntityManager.flush();

                            loStrBuilder.setLength(0);
                            loStrBuilder.append(PREOCESADOS_DIR_PATH)
                                    .append(File.separator).append(lsNomNuevo)
                                    .append(".pdf");
                            String lsArchivoPdfFinal = loStrBuilder.toString();
                            // Validar aqui los parametros de configuracion del
                            // origen:
                            // procesar XML y PDF o solo XML
                            boolean lbPdfGenerado = false;
                            if (toOrigen.isProcesarSoloXml()) {
                                // Generar por defecto el formato retenciones
                                ReporteGenericoDTO loRepGenDto =
                                        llenaReporteFromRetenciones(loCRet);
                                lbPdfGenerado = generarPdf(lsArchivoPdfFinal,
                                        loRepGenDto, false);
                                if (lbPdfGenerado) {
                                    loDocPdf.setArchivo(Utils
                                            .convertirBlob(lsArchivoPdfFinal));
                                }
                            } else {
                                // Procesar ambos XML y PDF, sino existe el pdf,
                                // se tiene generar y guardar en el formato
                                // retenciones
                                lbPdfGenerado = loFilePdf.exists();
                                if (lbPdfGenerado) {
                                    loDocPdf.setArchivo(Utils
                                            .convertirBlob(loFilePdf));

                                } else {
                                    // Generar PDF CFDI retenciones
                                    ReporteGenericoDTO loRepGenDto =
                                            llenaReporteFromRetenciones(loCRet);

                                    lbPdfGenerado = generarPdf(
                                            lsArchivoPdfFinal, loRepGenDto,
                                            false);
                                    if (lbPdfGenerado) {
                                        loDocPdf.setArchivo(Utils
                                                .convertirBlob(lsArchivoPdfFinal));
                                    }
                                }
                            }
                            if (lbPdfGenerado) {
                                loDocPdf.setNomArchivo(lsNomNuevo);
                                loDocPdf.setTipoArchivo("pdf");

                                toEntityManager.persist(loDocPdf);
                                toEntityManager.flush();
                                // settear el documento resultante
                    loFactura
                            .setXxcofidiDocumentoTabByIdDocumentoPdfFk(loDocPdf);
                            }

                            /**
                             * Guardar BLOBS
                             */
                            // DOCUMENTO
                    loFactura
                            .setXxcofidiDocumentoTabByIdDocumentoXmlFk(loDocXml);

                            toEntityManager.persist(loFactura);
                            toEntityManager.flush();

                            /**
                             * Mover Archivos a carpeta procesados
                             */
                            loStrBuilder.setLength(0);
                            loStrBuilder.append(PREOCESADOS_DIR_PATH)
                                    .append(lsFileSep).append(lsNomNuevo)
                                    .append(".xml");
                            String lsPathXmlMovedFile = loStrBuilder.toString();

                            File loMovedFileXml = new File(lsPathXmlMovedFile);

                            if (loFileXml.renameTo(loMovedFileXml)) {
                                // XML SUCCESSFUL MOVE!

                                if (lbPdfExists) {
                                    loStrBuilder.setLength(0);
                                    loStrBuilder.append(PREOCESADOS_DIR_PATH)
                                            .append(lsFileSep)
                                            .append(lsNomNuevo).append(".pdf");
                                    String lsPathPdfMovedFile = loStrBuilder
                                            .toString();

                                    File loMovedFilePdf = new File(
                                            lsPathPdfMovedFile);

                                    if (loFilePdf.renameTo(loMovedFilePdf)) {
                                        // PDF SUCCESSFU MOVE
                                    } else {
                                        poLOGGER.error("PDF FAIL MOVE");
                                    }
                                }
                            } else {
                                poLOGGER.error("XML FAIL MOVE :(");
                            }

                        } catch (Exception e) {
                            poLOGGER.error("Error persistencia RETENCIONES", e);
                        }

                    } else {
                        // toEntityManager es NULL
                    }

                } catch (JAXBException e) {
                    poLOGGER.error("Errorcode: " + e.getErrorCode());
                    poLOGGER.error("Errorcode: " + e);
                }
                // version RETENCIONES

                break;

            default:
                poLOGGER.error("No se reconoce el XML como un comprobante valido");
                break;
            }

            liContador++;
        }

        // Eliminar archvio PROCESAR.txt
        try {
            loArchivoBandera.delete();
        } catch (Exception e) {
            poLOGGER.error(e);
        }
        poLOGGER.info("---------------FIN DEL PROCESO FOR-------------");
        return laFilesSet.isEmpty() ? Constantes.lsCAD_VACIA : lsMsgProcesados;

    }

    /***
     * Metodo que a partir de un objeto JAXB Comprobante(cfdi) genera un objeto
     * XxcofidiFacturaTab
     * 
     * @param toCfdi
     *            Objeto JAXB comprobante tipo cfdi
     * 
     * @param tsPac
     *            String con el nombre del PAC
     * 
     * @param tsOrigen
     *            String con el nombre del Origen
     * 
     * @return XxcofidiFacturaTab
     */
    public XxcofidiFacturaTab fillFacturaTabFromCfdi(
            mx.com.televisa.cofidi.cfdi.Comprobante toCfdi, String tsPac,
            String tsOrigen) {

        XxcofidiFacturaTab loFacturaCfdi = new XxcofidiFacturaTab();

        /**
         * Seteo de campos sin Referencia a documentos XML y PDF
         */

        // ESTADO
        loFacturaCfdi.setXxcofidiEstadoCtTab(Constantes.loSTS_ACTIVO_OBJ);

        // CLIENTE TRANSACCIONAL
        if (toCfdi.getEmisor().getRfc().toUpperCase()
                .contains(Constantes.lsRFC_INTERMEX)
                && toCfdi.getReceptor().getDomicilio() != null) {
            // VALIDAR QUE TENGA REFERENCIA
            loFacturaCfdi.setClienteTransaccional(toCfdi.getReceptor()
                    .getDomicilio().getReferencia() != null ? toCfdi
                    .getReceptor().getDomicilio().getReferencia()
                    : Constantes.lsCAD_VACIA);
        }

        // COMPROBANTE
        loFacturaCfdi.setSerie(toCfdi.getSerie() != null ? toCfdi.getSerie()
                : Constantes.lsCAD_VACIA);
        loFacturaCfdi.setFolio(Utils.casteaNumero(toCfdi.getFolio()));

        String lsUuid = "";
        lsUuid = obtenerUuidCfdi(toCfdi);
        loFacturaCfdi.setUuid(lsUuid);

        loFacturaCfdi.setFecTimbrado(toCfdi.getFecha() != null ? toCfdi
                .getFecha().toGregorianCalendar().getTime() : null);

        // EMISOR
        loFacturaCfdi
                .setNomEmisor(toCfdi.getEmisor().getNombre() != null ? toCfdi
                        .getEmisor().getNombre() : Constantes.lsCAD_VACIA);
        loFacturaCfdi.setRfcEmisor(toCfdi.getEmisor().getRfc());

        // RECEPTOR
        loFacturaCfdi
                .setNomReceptor(toCfdi.getReceptor().getNombre() != null ? toCfdi
                        .getReceptor().getNombre() : Constantes.lsCAD_VACIA);
        loFacturaCfdi.setRfcReceptor(toCfdi.getReceptor().getRfc());

        // Campos faltantes
        // FECHA EMISION
        loFacturaCfdi.setFecEmision(toCfdi.getFecha().toGregorianCalendar()
                .getTime());
        // TIPO COMPROBANTE
        loFacturaCfdi
                .setTipoComprobante(toCfdi.getTipoDeComprobante() != null ? toCfdi
                        .getTipoDeComprobante() : Constantes.lsCAD_VACIA);
        // TOTAL, SUBTOTAL, IMPUESTOS
        loFacturaCfdi.setValTotal(toCfdi.getTotal().toString());
        loFacturaCfdi.setValSubtotal(toCfdi.getSubTotal().toString());
        if (toCfdi.getImpuestos() != null) {

            if (toCfdi.getImpuestos().getTotalImpuestosTrasladados() != null) {
                loFacturaCfdi.setValImpuesto(toCfdi.getImpuestos()
                        .getTotalImpuestosTrasladados().toString());

            } else if (toCfdi.getImpuestos().getTotalImpuestosRetenidos() != null) {
                loFacturaCfdi.setValImpuesto(toCfdi.getImpuestos()
                        .getTotalImpuestosRetenidos().toString());
            } else {
                loFacturaCfdi.setValImpuesto(Constantes.lsCAD_VACIA);
            }

        }
        // PAC Y ORIGEN
        loFacturaCfdi.setPac(tsPac);
        loFacturaCfdi.setOrigen(tsOrigen);

        return loFacturaCfdi;

    }

    /***
     * Metodo que a partir de un objeto JAXB Comprobante(cfd) genera un objeto
     * XxcofidiFacturaTab
     * 
     * @param toCfd
     *            Objeto JAXB comprobante tipo cfd
     * 
     * @param tsPac
     *            String con el nombre del PAC
     * 
     * @param tsOrigen
     *            String con el nombre del Origen
     * 
     * @return XxcofidiFacturaTab
     */
    public XxcofidiFacturaTab fillFacturaTabFromCfd(
            mx.com.televisa.cofidi.cfd.Comprobante toCfd, String tsPac,
            String tsOrigen) {
        XxcofidiFacturaTab loFacturaCfd = new XxcofidiFacturaTab();

        // ESTADO
        loFacturaCfd.setXxcofidiEstadoCtTab(Constantes.loSTS_ACTIVO_OBJ);

        // CLIENTE TRANSACCIONAL
        if (toCfd.getEmisor().getRfc().toUpperCase()
                .contains(Constantes.lsRFC_INTERMEX)) {
            // VALIDAR QUE TENGA REFERENCIA
            loFacturaCfd.setClienteTransaccional(toCfd.getReceptor()
                    .getDomicilio().getReferencia() != null ? toCfd
                    .getReceptor().getDomicilio().getReferencia()
                    : Constantes.lsCAD_VACIA);
        }

        // COMPROBANTE
        loFacturaCfd.setSerie(toCfd.getSerie() != null ? toCfd.getSerie()
                : Constantes.lsCAD_VACIA);
        loFacturaCfd.setFolio(Utils.casteaNumero(toCfd.getFolio()));
        loFacturaCfd.setFecTimbrado(toCfd.getFecha() != null ? toCfd.getFecha()
                .toGregorianCalendar().getTime() : null);

        // EMISOR
        loFacturaCfd.setNomEmisor(toCfd.getEmisor().getNombre() != null ? toCfd
                .getEmisor().getNombre() : Constantes.lsCAD_VACIA);
        loFacturaCfd.setRfcEmisor(toCfd.getEmisor().getRfc());

        // RECEPTOR
        loFacturaCfd
                .setNomReceptor(toCfd.getReceptor().getNombre() != null ? toCfd
                        .getReceptor().getNombre() : Constantes.lsCAD_VACIA);
        loFacturaCfd.setRfcReceptor(toCfd.getReceptor().getRfc());

        // Campos faltantes
        // FECHA EMISION
        loFacturaCfd.setFecEmision(toCfd.getFecha().toGregorianCalendar()
                .getTime());
        // TIPO COMPROBANTE
        loFacturaCfd
                .setTipoComprobante(toCfd.getTipoDeComprobante() != null ? toCfd
                        .getTipoDeComprobante() : Constantes.lsCAD_VACIA);
        // TOTAL, SUBTOTAL, IMPUESTOS
        loFacturaCfd.setValTotal(toCfd.getTotal().toString());
        loFacturaCfd.setValSubtotal(toCfd.getSubTotal().toString());
        if (toCfd.getImpuestos() != null) {

            if (toCfd.getImpuestos().getTotalImpuestosTrasladados() != null) {
                loFacturaCfd.setValImpuesto(toCfd.getImpuestos()
                        .getTotalImpuestosTrasladados().toString());

            } else if (toCfd.getImpuestos().getTotalImpuestosRetenidos() != null) {
                loFacturaCfd.setValImpuesto(toCfd.getImpuestos()
                        .getTotalImpuestosRetenidos().toString());
            } else {
                loFacturaCfd.setValImpuesto(Constantes.lsCAD_VACIA);
            }
        }

        // PAC Y ORIGEN
        loFacturaCfd.setPac(tsPac);
        loFacturaCfd.setOrigen(tsOrigen);

        return loFacturaCfd;
    }

    /***
     * Metodo que a partir de un objeto JAXB Retenciones genera un objeto
     * XxcofidiFacturaTab
     * 
     * @param toCRet
     *            Objeto JAXB comprobante tipo Retenciones
     * 
     * @param tsPac
     *            String con el nombre del PAC
     * 
     * @param tsOrigen
     *            String con el nombre del Origen
     * 
     * @return XxcofidiFacturaTab
     */
    public XxcofidiFacturaTab fillFacturaTabFromRetenciones(Retenciones toCRet,
            String tsPac, String tsOrigen) {
        XxcofidiFacturaTab loFacturaRet = new XxcofidiFacturaTab();

        // ESTADO
        loFacturaRet.setXxcofidiEstadoCtTab(Constantes.loSTS_ACTIVO_OBJ);

        // CLIENTE TRANSACCIONAL NO APLICA PARA RETENCIONES

        // COMPROBANTE
        loFacturaRet.setSerie(toCRet.getNumCert());

        // NO existe folio comotal
        loFacturaRet.setFolio(Utils.casteaNumero(toCRet.getFolioInt()));

        String lsUuid = "";
        String lsFecTimbrado = "";
        List<Object> laListComp = toCRet.getComplemento().getAny();
        for (Object loObj : laListComp) {

            if (loObj instanceof ElementNSImpl) {
                ElementNSImpl loDomElement = (ElementNSImpl) loObj;
                if (loDomElement.getNodeName().contains("TimbreFiscalDigital")) {
                    lsUuid = loDomElement.getAttribute("UUID");
                    lsFecTimbrado = loDomElement.getAttribute("FecTimbrado");
                    break;
                }

            }
        }

        loFacturaRet.setUuid(lsUuid);// Se Trae de DOM element

        loFacturaRet.setFecTimbrado(Utils.castearFecha(lsFecTimbrado,
                Utils.liYYYY_MM_dd_T_HHMMSS));

        // EMISOR
        loFacturaRet.setNomEmisor(toCRet.getEmisor().getNomDenRazSocE());
        loFacturaRet.setRfcEmisor(toCRet.getEmisor().getRFCEmisor());

        // RECEPTOR
        if (toCRet.getReceptor().getNacional() != null) {
            loFacturaRet.setNomReceptor(toCRet.getReceptor().getNacional()
                    .getNomDenRazSocR());
            loFacturaRet.setRfcReceptor(toCRet.getReceptor().getNacional()
                    .getRFCRecep());

        } else if (toCRet.getReceptor().getExtranjero() != null) {
            loFacturaRet.setNomReceptor(toCRet.getReceptor().getExtranjero()
                    .getNomDenRazSocR());
            loFacturaRet.setRfcReceptor(toCRet.getReceptor().getExtranjero()
                    .getNumRegIdTrib());
        }

        // Campos faltantes
        // FECHA EMISION
        loFacturaRet.setFecEmision(toCRet.getFechaExp().toGregorianCalendar()
                .getTime());
        // TIPO COMPROBANTE
        loFacturaRet.setTipoComprobante(Constantes.lsTIPO_COMPROBANTE_RET);

        // TOTAL, SUBTOTAL, IMPUESTOS
        loFacturaRet.setValTotal(toCRet.getTotales().getMontoTotOperacion()
                .toString());
        loFacturaRet.setValImpuesto(toCRet.getTotales().getMontoTotRet()
                .toString());
        // loFacturaRet.setValSubtotal(toCRet.getSubTotal().toString());

        // PAC Y ORIGEN
        loFacturaRet.setPac(tsPac);
        loFacturaRet.setOrigen(tsOrigen);

        return loFacturaRet;
    }

    /***
     * Metodo que regresa un arreglo de Files a partir de la ruta de un folder
     */
    public static File[] readDirectoryFileNames(String tsFolderPath) {
        File loFolder = new File(tsFolderPath);
        File[] laListOfFiles = {};
        poLOGGER.info("Folder exists: " + loFolder.exists());
        if (loFolder.exists()) {
            laListOfFiles = loFolder.listFiles(new XmlFileFilter());
        }

        return laListOfFiles;
    }

    /***
     * Metodo que genera un pdf en la ruta especificada a partir de un objeto
     * ReporteGenericoDTO
     * 
     * @param tsRuta
     *            Ruta donde se generra el pdf
     * 
     * @param toReporteGenerico
     *            Objeto que contiene la informacion parala generacion del odf
     * @param tbIsVersion33
     *            Indica si se genera el formato de la version 3.3 (true) o el
     *            formato generico para las otras versiones
     * 
     * @return true si se genera con exito
     */
    public boolean generarPdf(String tsRuta,
            ReporteGenericoDTO toReporteGenerico, boolean tbIsVersion33) {
        Reporte loReporte = new Reporte();
        boolean lbGenerado = loReporte.escribirReporteGenerico(tsRuta,
                toReporteGenerico, tbIsVersion33);
        return lbGenerado;
    }

    /***
     * Metodo que a partir de un objeto JAXB Comprobante(cfdi) genera un objeto
     * ReporteGenericoDTO que sirve como base para generacion de pdf
     * 
     * @param toCfdi
     *            Objeto JAXB comprobante tipo cfdi
     * 
     * @return ReporteGenericoDTO
     */
    public ReporteGenericoDTO llenaReporteFromCfdi(
            mx.com.televisa.cofidi.cfdi.Comprobante toCfdi) {

        ReporteGenericoDTO loReporteGenDto = new ReporteGenericoDTO();
        StringBuilder loStrBuilder = new StringBuilder();

        // Atributos de Timbre Fiscal Digital
        String lsVersion = "";
        String lsUuid = "";
        String lsFecTimbrado = "";
        String lsSelloCfd = "";
        String lsNoCertificadoSat = "";
        String lsSelloSat = "";

        List<Object> laListComp = null;

        if (toCfdi.getComplemento() != null) {
            laListComp = toCfdi.getComplemento().getAny();
        }

        if (laListComp != null) {
            for (Object loObj : laListComp) {

                if (loObj instanceof ElementNSImpl) {
                    ElementNSImpl loDomElement = (ElementNSImpl) loObj;
                    if (loDomElement.getNodeName().contains(
                            "TimbreFiscalDigital")) {
                        lsVersion = loDomElement.getAttribute("version");
                        lsUuid = loDomElement.getAttribute("UUID");
                        lsFecTimbrado = loDomElement
                                .getAttribute("FecTimbrado");
                        lsSelloCfd = loDomElement.getAttribute("selloCFD");
                        lsNoCertificadoSat = loDomElement
                                .getAttribute("noCertificadoSAT");
                        lsSelloSat = loDomElement.getAttribute("selloSAT");
                        break;
                    }

                }
            }
        }

        // Encabezado
        loReporteGenDto.setPsEncabezado(toCfdi.getEmisor().getNombre());
        // Pie de pagina
        loReporteGenDto
                .setPsDescripcionTipoComprobante("ESTE DOCUMENTO ES UNA "
                        + "REPRESENTACIÓN IMPRESA DE UN CFDI");
        // Direccion
        if (toCfdi.getEmisor().getDomicilioFiscal() != null) {
            TUbicacionFiscal loDomicilioEmisor = toCfdi.getEmisor()
                    .getDomicilioFiscal();
            loStrBuilder.setLength(0);
            loStrBuilder.append(loDomicilioEmisor.getCalle()).append(" ")
                    .append(loDomicilioEmisor.getNoExterior()).append(" ")
                    .append(loDomicilioEmisor.getColonia()).append(" ")
                    .append(loDomicilioEmisor.getMunicipio()).append(" ")
                    .append(loDomicilioEmisor.getEstado()).append(" ")
                    .append(loDomicilioEmisor.getCodigoPostal());
            loReporteGenDto.setPsDireccion(loStrBuilder.toString());
        } else {
            loReporteGenDto.setPsDireccion(Constantes.lsCAD_VACIA);
        }

        // Rfc
        loReporteGenDto.setPsRfc(toCfdi.getEmisor().getRfc());

        // Lugar expedicion
        loReporteGenDto.setPsLugarExpedicion(toCfdi.getLugarExpedicion());
        // Numerocertificado dig
        loReporteGenDto
                .setPsNumeroCertificadoDigital(toCfdi.getNoCertificado());
        // Clave cliente
        loReporteGenDto.setPsClaveCliente(Constantes.lsCAD_VACIA);
        // Serie
        loReporteGenDto.setPsSerie(toCfdi.getSerie());
        // Numero factura---< Folio
        loReporteGenDto.setPsNumeroFatura(toCfdi.getFolio());
        // Feha Emision
        loReporteGenDto.setPsFechaEmision(toCfdi.getFecha() != null ? toCfdi
                .getFecha().toString() : Constantes.lsCAD_VACIA);
        // Folio fiscal - parece uuid
        loReporteGenDto.setPsFolioFiscal(lsUuid);

        // CLIENTE
        // Cliente Nom
        loReporteGenDto.setPsClienteNombre(toCfdi.getReceptor().getNombre());
        // Cliente Rfc
        loReporteGenDto.setPsClienteRfc(toCfdi.getReceptor().getRfc());

        // DOMICILIO CLIENTE
        if (toCfdi.getReceptor().getDomicilio() != null) {
            // Cliente Calle
            loReporteGenDto.setPsClienteCalle(toCfdi.getReceptor()
                    .getDomicilio().getCalle());
            // Cliente NumeroExterior
            loReporteGenDto.setPsClienteNumeroExterior(toCfdi.getReceptor()
                    .getDomicilio().getNoExterior());
            // Cliente Numero Interior
            loReporteGenDto.setPsClienteNumeroInterior(toCfdi.getReceptor()
                    .getDomicilio().getNoInterior());
            // Cliente colonia
            loReporteGenDto.setPsClienteColonia(toCfdi.getReceptor()
                    .getDomicilio().getColonia());
            // Cliente Delegacion
            loReporteGenDto.setPsClienteDelegacion(toCfdi.getReceptor()
                    .getDomicilio().getMunicipio());
            // Cliente Ciudad
            loReporteGenDto.setPsClienteCiudad(toCfdi.getReceptor()
                    .getDomicilio().getLocalidad());
            // Cliente estado
            loReporteGenDto.setPsClienteEstado(toCfdi.getReceptor()
                    .getDomicilio().getEstado());
            // Cliente cp
            loReporteGenDto.setPsClienteCodigoPostal(toCfdi.getReceptor()
                    .getDomicilio().getCodigoPostal());
        }
        // Metodo pago
        loReporteGenDto
                .setPsClienteMetodoPago(toCfdi.getMetodoDePago() != null ? toCfdi
                        .getMetodoDePago() : Constantes.lsCAD_VACIA);
        // Cliente numero cunetapago
        loReporteGenDto
                .setPsClienteNumeroCuentaPago(toCfdi.getNumCtaPago() != null ? toCfdi
                        .getNumCtaPago() : Constantes.lsCAD_VACIA);

        // Cliente Regimen Fiscal
        // No aplica regimen fiscal delcliente, el regimen viene en el emisor
        loReporteGenDto.setPsClienteRegimenFiscal(Constantes.lsCAD_VACIA);

        // CONCEPTOS
        loReporteGenDto.setPaConceptos(agregarConceptosDtoDeCfdi(toCfdi));

        // IMPORTES
        // Importe Subtotal
        loReporteGenDto
                .setPsImporteSubtotal(toCfdi.getSubTotal() != null ? toCfdi
                        .getSubTotal().toString() : Constantes.lsCAD_VACIA);
        // Importe Total
        loReporteGenDto.setPsImporteTotal(toCfdi.getTotal() != null ? toCfdi
                .getTotal().toString() : Constantes.lsCAD_VACIA);
        // Importe IVA
        if (toCfdi.getImpuestos() != null
                && toCfdi.getImpuestos().getTraslados() != null) {

            List<mx.com.televisa.cofidi.cfdi.Comprobante.Impuestos.Traslados.Traslado> laTrasladoList = toCfdi
                    .getImpuestos().getTraslados().getTraslado();
            for (mx.com.televisa.cofidi.cfdi.Comprobante.Impuestos.Traslados.Traslado loTraslado : laTrasladoList) {

                if (loTraslado.getImpuesto().equalsIgnoreCase("IVA")) {

                    loReporteGenDto
                            .setPsImporteIva(loTraslado.getImporte() != null ? loTraslado
                                    .getImporte().toString()
                                    : Constantes.lsCAD_VACIA);

                    loStrBuilder.setLength(0);
                    loStrBuilder.append("IVA ")
                            .append(loTraslado.getTasa().toString())
                            .append("%");
                    loReporteGenDto.setPsTasaImpuesto(loStrBuilder.toString());
                    break;

                } else {
                    loReporteGenDto.setPsImporteIva(Constantes.lsCAD_VACIA);
                }
            }
        }

        // Compania equivalente
        loReporteGenDto.setPsCompaniaEquivalente(Constantes.lsCAD_VACIA);

        // Importe total letra
        loReporteGenDto
                .setPsImporteTotalLetra(toCfdi.getTotal() != null ? Utils
                        .convertirNumeroALetras(toCfdi.getTotal().toString())
                        : Constantes.lsCAD_VACIA);

        // Cadena
        loStrBuilder.setLength(0);
        loStrBuilder.append("||").append(lsVersion).append("|").append(lsUuid)
                .append("|").append(lsFecTimbrado).append("|")
                .append(lsSelloCfd).append("|").append(lsNoCertificadoSat)
                .append("||");
        loReporteGenDto.setPsCadenaOriginalCertificado(loStrBuilder.toString());

        // Sellodigemisor
        loReporteGenDto.setPsSelloDigitalEmisor(toCfdi.getSello());// sello

        // SelloSat
        loReporteGenDto.setPsSelloDigitalSat(lsSelloSat);

        // TIMBRADO
        loReporteGenDto.setPsCertificadoSat(lsNoCertificadoSat);
        loReporteGenDto.setPsFechaCertificadoCFDI(lsFecTimbrado);

        return loReporteGenDto;
    }

    /***
     * Metodo que a partir de un objeto JAXB Comprobante(cfi) genera un objeto
     * ReporteGenericoDTO que sirve como base para generacion de pdf
     * 
     * @param toCfd
     *            Objeto JAXB comprobante tipo cfd
     * 
     * @return ReporteGenericoDTO
     */
    public ReporteGenericoDTO llenaReporteFromCfd(
            mx.com.televisa.cofidi.cfd.Comprobante toCfd) {

        ReporteGenericoDTO loReporteGenDto = new ReporteGenericoDTO();
        StringBuilder loStrBuilder = new StringBuilder();

        // Atributos de Timbre Fiscal Digital
        String lsUuid = "";
        String lsFecTimbrado = "";
        String lsNoCertificadoSat = "";
        String lsSelloSat = "";
        List<Object> laListComp = null;
        if (toCfd.getComplemento() != null) {
            laListComp = toCfd.getComplemento().getAny();
        }

        if (laListComp != null) {

            for (Object loObj : laListComp) {

                if (loObj instanceof ElementNSImpl) {
                    ElementNSImpl loDomElement = (ElementNSImpl) loObj;
                    if (loDomElement.getNodeName().contains(
                            "TimbreFiscalDigital")) {
                        // lsVersion = domElement.getAttribute("version");
                        lsUuid = loDomElement.getAttribute("UUID");
                        lsFecTimbrado = loDomElement
                                .getAttribute("FecTimbrado");
                        // lsSelloCfd = domElement.getAttribute("selloCFD");
                        lsNoCertificadoSat = loDomElement
                                .getAttribute("noCertificadoSAT");
                        lsSelloSat = loDomElement.getAttribute("selloSAT");
                        break;

                    }

                }
            }
        }

        // Encabezado
        loReporteGenDto.setPsEncabezado(toCfd.getEmisor().getNombre());
        // Pie de pagina
        loReporteGenDto
                .setPsDescripcionTipoComprobante("ESTE DOCUMENTO ES UNA "
                        + "REPRESENTACIÓN IMPRESA DE UN CFD");
        // Direccion
        if (toCfd.getEmisor().getDomicilioFiscal() != null) {
            mx.com.televisa.cofidi.cfd.TUbicacionFiscal loDomicilioEmisor = toCfd
                    .getEmisor().getDomicilioFiscal();
            loStrBuilder.setLength(0);
            loStrBuilder.append(loDomicilioEmisor.getCalle()).append(" ")
                    .append(loDomicilioEmisor.getNoExterior()).append(" ")
                    .append(loDomicilioEmisor.getColonia()).append(" ")
                    .append(loDomicilioEmisor.getMunicipio()).append(" ")
                    .append(loDomicilioEmisor.getEstado()).append(" ")
                    .append(loDomicilioEmisor.getCodigoPostal());
            loReporteGenDto.setPsDireccion(loStrBuilder.toString());
        } else {
            loReporteGenDto.setPsDireccion(Constantes.lsCAD_VACIA);
        }

        // Rfc
        loReporteGenDto.setPsRfc(toCfd.getEmisor().getRfc());
        // Lugar expedicion
        if (toCfd.getEmisor().getExpedidoEn() != null
                && toCfd.getEmisor().getExpedidoEn().getEstado() != null) {

            loReporteGenDto.setPsLugarExpedicion(toCfd.getEmisor()
                    .getExpedidoEn().getEstado());

        } else {
            loReporteGenDto.setPsLugarExpedicion(Constantes.lsCAD_VACIA);
        }

        // Numerocertificado dig
        loReporteGenDto.setPsNumeroCertificadoDigital(toCfd.getNoCertificado());
        // Clave cliente
        loReporteGenDto.setPsClaveCliente(Constantes.lsCAD_VACIA);
        // Serie
        loReporteGenDto.setPsSerie(toCfd.getSerie());
        // Numero factura---< Folio
        loReporteGenDto.setPsNumeroFatura(toCfd.getFolio());
        // Feha Emision
        loReporteGenDto.setPsFechaEmision(toCfd.getFecha() != null ? toCfd
                .getFecha().toString() : Constantes.lsCAD_VACIA);
        // Folio fiscal - parece uuid
        loReporteGenDto.setPsFolioFiscal(lsUuid);

        // CLIENTE
        // Cliente Nom
        loReporteGenDto.setPsClienteNombre(toCfd.getReceptor().getNombre());
        // Cliente Rfc
        loReporteGenDto.setPsClienteRfc(toCfd.getReceptor().getRfc());

        // DOMICILIO CLIENTE
        if (toCfd.getReceptor().getDomicilio() != null) {
            // Cliente Calle
            loReporteGenDto.setPsClienteCalle(toCfd.getReceptor()
                    .getDomicilio().getCalle());
            // Cliente NumeroExterior
            loReporteGenDto.setPsClienteNumeroExterior(toCfd.getReceptor()
                    .getDomicilio().getNoExterior());
            // Cliente Numero Interior
            loReporteGenDto.setPsClienteNumeroInterior(toCfd.getReceptor()
                    .getDomicilio().getNoInterior());
            // Cliente colonia
            loReporteGenDto.setPsClienteColonia(toCfd.getReceptor()
                    .getDomicilio().getColonia());
            // Cliente Delegacion
            loReporteGenDto.setPsClienteDelegacion(toCfd.getReceptor()
                    .getDomicilio().getMunicipio());
            // Cliente Ciudad
            loReporteGenDto.setPsClienteCiudad(toCfd.getReceptor()
                    .getDomicilio().getLocalidad());
            // Cliente estado
            loReporteGenDto.setPsClienteEstado(toCfd.getReceptor()
                    .getDomicilio().getEstado());
            // Cliente cp
            loReporteGenDto.setPsClienteCodigoPostal(toCfd.getReceptor()
                    .getDomicilio().getCodigoPostal());
        }
        // Metodo pago
        loReporteGenDto
                .setPsClienteMetodoPago(toCfd.getMetodoDePago() != null ? toCfd
                        .getMetodoDePago() : Constantes.lsCAD_VACIA);
        // Cliente numero cunetapago, no aplica para cfd
        loReporteGenDto.setPsClienteNumeroCuentaPago(Constantes.lsCAD_VACIA);

        // Cliente Regimen Fiscal no aplica en cfd
        loReporteGenDto.setPsClienteRegimenFiscal(Constantes.lsCAD_VACIA);

        // CONCEPTOS
        loReporteGenDto.setPaConceptos(agregarConceptosDtoDeCfd(toCfd));

        // IMPORTES
        // Importe Subtotal
        loReporteGenDto
                .setPsImporteSubtotal(toCfd.getSubTotal() != null ? toCfd
                        .getSubTotal().toString() : Constantes.lsCAD_VACIA);
        // Importe Total
        loReporteGenDto.setPsImporteTotal(toCfd.getTotal() != null ? toCfd
                .getTotal().toString() : Constantes.lsCAD_VACIA);
        // Importe IVA
        if (toCfd.getImpuestos() != null
                && toCfd.getImpuestos().getTraslados() != null) {
            List<mx.com.televisa.cofidi.cfd.Comprobante.Impuestos.Traslados.Traslado> laTrasladoList = toCfd
                    .getImpuestos().getTraslados().getTraslado();
            for (mx.com.televisa.cofidi.cfd.Comprobante.Impuestos.Traslados.Traslado loTraslado : laTrasladoList) {
                if (loTraslado.getImpuesto().equalsIgnoreCase("IVA")) {
                    loReporteGenDto
                            .setPsImporteIva(loTraslado.getImporte() != null ? loTraslado
                                    .getImporte().toString()
                                    : Constantes.lsCAD_VACIA);

                    loStrBuilder.setLength(0);
                    loStrBuilder.append("IVA ")
                            .append(loTraslado.getTasa().toString())
                            .append("%");
                    loReporteGenDto.setPsTasaImpuesto(loStrBuilder.toString());

                    break;
                } else {
                    loReporteGenDto.setPsImporteIva("");
                }
            }
        }

        // Compania equivalente
        loReporteGenDto.setPsCompaniaEquivalente(Constantes.lsCAD_VACIA);

        // Importe total letra
        loReporteGenDto.setPsImporteTotalLetra(toCfd.getTotal() != null ? Utils
                .convertirNumeroALetras(toCfd.getTotal().toString())
                : Constantes.lsCAD_VACIA);

        // Cadena
        // CADENA ES DIFERENTE EN CFD CON RESPECTOA CFDI
        loReporteGenDto
                .setPsCadenaOriginalCertificado(generaCadenaOriginalCfd(toCfd));

        // Sellodigemisor
        loReporteGenDto.setPsSelloDigitalEmisor(toCfd.getSello());// sello

        // SelloSat
        loReporteGenDto.setPsSelloDigitalSat(lsSelloSat);

        // TIMBRADO
        loReporteGenDto.setPsCertificadoSat(lsNoCertificadoSat);
        loReporteGenDto.setPsFechaCertificadoCFDI(lsFecTimbrado);

        return loReporteGenDto;
    }

    /***
     * Metodo que a partir de un objeto JAXB Retenciones genera un objeto
     * ReporteGenericoDTO que sirve como base para generacion de pdf
     * 
     * @param toCRetenciones
     *            Objeto JAXB comprobante tipo Retenciones
     * 
     * @return ReporteGenericoDTO
     */
    public ReporteGenericoDTO llenaReporteFromRetenciones(
            Retenciones toCRetenciones) {
        ReporteGenericoDTO loReporteGenDto = new ReporteGenericoDTO();
        StringBuilder loStrBuilder = new StringBuilder();

        // Atributos de Timbre Fiscal Digital
        String lsVersion = "";
        String lsUuid = "";
        String lsFecTimbrado = "";
        String lsSelloCfd = "";
        String lsNoCertificadoSat = "";
        String lsSelloSat = "";

        List<Object> laListComp = null;
        if (toCRetenciones.getComplemento() != null) {
            laListComp = toCRetenciones.getComplemento().getAny();
        }
        if (laListComp != null) {
            for (Object loObj : laListComp) {

                if (loObj instanceof ElementNSImpl) {
                    ElementNSImpl loDomElement = (ElementNSImpl) loObj;
                    if (loDomElement.getNodeName().contains(
                            "TimbreFiscalDigital")) {
                        lsVersion = loDomElement.getAttribute("version");
                        lsUuid = loDomElement.getAttribute("UUID");
                        lsFecTimbrado = loDomElement
                                .getAttribute("FecTimbrado");
                        lsSelloCfd = loDomElement.getAttribute("selloCFD");
                        lsNoCertificadoSat = loDomElement
                                .getAttribute("noCertificadoSAT");
                        lsSelloSat = loDomElement.getAttribute("selloSAT");
                        break;
                    }

                }
            }
        }

        // Encabezado
        loReporteGenDto.setPsEncabezado(toCRetenciones.getEmisor()
                .getNomDenRazSocE());
        // Pie de pagina
        loReporteGenDto
                .setPsDescripcionTipoComprobante("ESTE DOCUMENTO ES UNA "
                        + "REPRESENTACIÓN IMPRESA DE UN COMPROBANTE "
                        + "DE RETENCIONES");
        // Direccion, No Aplica
        loReporteGenDto.setPsDireccion(Constantes.lsCAD_VACIA);
        // Rfc
        loReporteGenDto.setPsRfc(toCRetenciones.getEmisor().getRFCEmisor());
        // Lugar expedicion, No Aplica
        loReporteGenDto.setPsLugarExpedicion(Constantes.lsCAD_VACIA);

        // Numerocertificado dig
        loReporteGenDto.setPsNumeroCertificadoDigital(toCRetenciones
                .getNumCert());//
        // Clave cliente
        loReporteGenDto.setPsClaveCliente(Constantes.lsCAD_VACIA);
        // Serie, No Aplica
        loReporteGenDto.setPsSerie(Constantes.lsCAD_VACIA);

        // Numero factura---< Folio
        loReporteGenDto.setPsNumeroFatura(toCRetenciones.getFolioInt());

        // Feha Emision
        loReporteGenDto
                .setPsFechaEmision(toCRetenciones.getFechaExp() != null ? toCRetenciones
                        .getFechaExp().toString() : Constantes.lsCAD_VACIA);

        // Folio fiscal - parece uuid
        loReporteGenDto.setPsFolioFiscal(lsUuid);

        // CLIENTE

        if (toCRetenciones.getReceptor().getNacionalidad()
                .equalsIgnoreCase("Nacional")) {
            // Cliente Nom
            loReporteGenDto.setPsClienteNombre(toCRetenciones.getReceptor()
                    .getNacional().getNomDenRazSocR());
            // Cliente Rfc
            loReporteGenDto.setPsClienteRfc(toCRetenciones.getReceptor()
                    .getNacional().getRFCRecep());
        }

        // No Aplica Domicilio en Retenciones
        // Cliente Calle
        loReporteGenDto.setPsClienteCalle(Constantes.lsCAD_VACIA);
        // Cliente NumeroExterior
        loReporteGenDto.setPsClienteNumeroExterior(Constantes.lsCAD_VACIA);
        // Cliente Numero Interior
        loReporteGenDto.setPsClienteNumeroInterior(Constantes.lsCAD_VACIA);
        // Cliente colonia
        loReporteGenDto.setPsClienteColonia(Constantes.lsCAD_VACIA);
        // Cliente Delegacion
        loReporteGenDto.setPsClienteDelegacion(Constantes.lsCAD_VACIA);
        // Cliente Ciudad
        loReporteGenDto.setPsClienteCiudad(Constantes.lsCAD_VACIA);
        // Cliente estado
        loReporteGenDto.setPsClienteEstado(Constantes.lsCAD_VACIA);
        // Cliente cp
        loReporteGenDto.setPsClienteCodigoPostal(Constantes.lsCAD_VACIA);
        // Metodo pago
        loReporteGenDto.setPsClienteMetodoPago(Constantes.lsCAD_VACIA);
        // Cliente numero cunetapago
        loReporteGenDto.setPsClienteNumeroCuentaPago(Constantes.lsCAD_VACIA);
        // Cliente Regimen Fiscal
        loReporteGenDto.setPsClienteRegimenFiscal(Constantes.lsCAD_VACIA);

        // CONCEPTOS No aplican Conceptos
        List<ConceptoDTO> laConceptosDto = new ArrayList<ConceptoDTO>();
        loReporteGenDto.setPaConceptos(laConceptosDto);

        // IMPORTES
        // Importe Subtotal
        loReporteGenDto.setPsImporteSubtotal(Constantes.lsCAD_VACIA);
        // Importe Total
        loReporteGenDto.setPsImporteTotal(Constantes.lsCAD_VACIA);

        // Importe IVA
        loReporteGenDto.setPsImporteIva(Constantes.lsCAD_VACIA);

        // Compania equivalente
        loReporteGenDto.setPsCompaniaEquivalente(Constantes.lsCAD_VACIA);
        // Importe total letra
        loReporteGenDto.setPsImporteTotalLetra(Constantes.lsCAD_VACIA);
        // Cadena
        loStrBuilder.setLength(0);
        loStrBuilder.append("||").append(lsVersion).append("|").append(lsUuid)
                .append("|").append(lsFecTimbrado).append("|")
                .append(lsSelloCfd).append("|").append(lsNoCertificadoSat)
                .append("||");
        loReporteGenDto.setPsCadenaOriginalCertificado(loStrBuilder.toString());

        // Sellodigemisor
        loReporteGenDto.setPsSelloDigitalEmisor(toCRetenciones.getSello());

        // SelloSat
        loReporteGenDto.setPsSelloDigitalSat(lsSelloSat);

        // TIMBRADO
        loReporteGenDto.setPsCertificadoSat(lsNoCertificadoSat);
        loReporteGenDto.setPsFechaCertificadoCFDI(lsFecTimbrado);

        return loReporteGenDto;
    }

    /**
     * Metodo que borra los archivos procesados viejos
     * 
     * @param tsRutaCarpeta
     *            Ruta de la carpeta donde se borraran archivos
     */
    public void limpiaCarpeta(String tsRutaCarpeta) { // DMAP Comment : Dead Code Detected - The Following Method has no reference limpiaCarpeta

        File[] laArhivos = readDirectoryFileNames(tsRutaCarpeta);
        Set<File> laSetArchivos = new HashSet<File>(Arrays.asList(laArhivos));
        Date ltFecCorte = Utils.obtenerFechaNDiasAntes(new Date(),
                Constantes.liNUMERO_DIAS_LIMPIAR_PROCESADOS);
        for (File loArchivo : laSetArchivos) {
            // Validar que sea archivo
            if (loArchivo.isDirectory()) {
                poLOGGER.info("\nDirectorio\n");
                continue;
            }

            String lsNomArchivo = loArchivo.getName();
            if (lsNomArchivo.toLowerCase().endsWith(".xml")
                    || lsNomArchivo.toLowerCase().endsWith(".pdf")) {
                // Traer la Fec de proceso YYYYmmdd
                poLOGGER.info("*****************************************");
                poLOGGER.info("Nom ARCHIVO: " + lsNomArchivo);
                String lsNomSinExt = FilenameUtils
                        .removeExtension(lsNomArchivo);
                String lsFecProceso = lsNomSinExt.substring(lsNomSinExt
                        .length() - 8);
                poLOGGER.info("Fec DE PROCESO: " + lsFecProceso);

                Date ltFecProceso = Utils.castearFecha(lsFecProceso,
                        Utils.liYYYYMMDD);

                if (ltFecProceso.before(ltFecCorte)) {
                    poLOGGER.info(Utils.formatearFecha(ltFecProceso,
                            Utils.liYYYYMMDD)
                            + " es ANTERIOR a "
                            + Utils.formatearFecha(ltFecCorte, Utils.liYYYYMMDD));
                    // Se borra archivo
                    if (loArchivo.delete()) {
                        poLOGGER.info("BORRADO con exito");
                    }

                } else {
                    poLOGGER.info(Utils.formatearFecha(ltFecProceso,
                            Utils.liYYYYMMDD)
                            + " es POSTERIOR a "
                            + Utils.formatearFecha(ltFecCorte, Utils.liYYYYMMDD));

                }
                poLOGGER.info("*****************************************");
            }

        }

    }

    /***
     * Metodo que extrae el UUID de un compobante CFDI
     * 
     * @param toCfdi
     *            Comprobante Cfdi
     * 
     * @return String UUID
     */
    public String obtenerUuidCfdi(mx.com.televisa.cofidi.cfdi.Comprobante toCfdi) {

        String lsUuid = Constantes.lsCAD_VACIA;
        List<Object> laListComp = toCfdi.getComplemento().getAny();
        if (toCfdi.getComplemento() != null) {
            laListComp = toCfdi.getComplemento().getAny();
        }
        if (laListComp != null) {
            for (Object loObj : laListComp) {

                if (loObj instanceof ElementNSImpl) {
                    ElementNSImpl loDomElement = (ElementNSImpl) loObj;
                    if (loDomElement.getNodeName().contains(
                            "TimbreFiscalDigital")) {
                        lsUuid = loDomElement.getAttribute("UUID");
                        break;

                    }

                }
            }
        }
        return lsUuid;
    }

    /***
     * Metodo que extrae el UUID de un compobante CFDI version 3.3, que para
     * esta version es equivalente al número de factura, o cadena vacia en caso
     * de NO contener el valor correspondiente
     * 
     * @param toCfdi33
     *            Comprobante Cfdi version 3.3
     * 
     * @return String UUID (número de factura)
     */
    private String obtenerUuidCfdi33(
            mx.com.televisa.cofidi.cfdi33.Comprobante toCfdi33) {

        // XXX; ROS, probar y eliminar linea al terminar...

        List<Complemento> laComplemento = toCfdi33.getComplemento();
        if (Utils.isNullOrEmpty(laComplemento)) {
            // Como el complemento es opcional, sino lo contiene se regresa una
            // cadena vacia
            return Constantes.lsCAD_VACIA;
        }

        // Se recorren todos los nodos hasta identificar el UUID
        List<Object> laNodosComplemento = null;
        for (Complemento loComplemento : laComplemento) {
            laNodosComplemento = loComplemento.getAny();
            for (Object loObj : laNodosComplemento) {

                if (loObj instanceof ElementNSImpl) {
                    ElementNSImpl loDomElement = (ElementNSImpl) loObj;
                    if (loDomElement.getNodeName().contains(
                            "TimbreFiscalDigital")) {
                        // El UUID, es el número de factura
                        return loDomElement.getAttribute("UUID");
                    }
                }
            }
        }

        return Constantes.lsCAD_VACIA;
    }
    /**
     * Funcion que retorna el valor de el atributo enviado que este dentro de TimbreFiscalDigital
     * En caso de que no exista el valor regresa cadena vacia
     * @param 
     * 		  toCfdi33
     * @param
     * 	      atributo
     * 
     * */
    
    private String obtenerDetalleTimbreFiscalDigitalCfdi33(
            mx.com.televisa.cofidi.cfdi33.Comprobante toCfdi33, String atributo) {

        // XXX; ROS, probar y eliminar linea al terminar...

        List<Complemento> laComplemento = toCfdi33.getComplemento();
        if (Utils.isNullOrEmpty(laComplemento)) {
            // Como el complemento es opcional, sino lo contiene se regresa una
            // cadena vacia
            return Constantes.lsCAD_VACIA;
        }

        // Se recorren todos los nodos hasta identificar el Atributo
        List<Object> laNodosComplemento = null;
        for (Complemento loComplemento : laComplemento) {
            laNodosComplemento = loComplemento.getAny();
            for (Object loObj : laNodosComplemento) {

                if (loObj instanceof ElementNSImpl) {
                    ElementNSImpl loDomElement = (ElementNSImpl) loObj;
                    if (loDomElement.getNodeName().contains(
                            "TimbreFiscalDigital")) {
                        // El UUID, es el número de factura
                        return loDomElement.getAttribute(atributo);
                    }
                }
            }
        }

        return Constantes.lsCAD_VACIA;
    }


    /***
     * Metodo que extrae el UUID de un compobante tipo Retenciones
     * 
     * @param toRet
     *            Comprobante tipo Retenciones
     * 
     * @return String UUID
     */
    public String obtenerUuidRetenciones(
            mx.com.televisa.cofidi.retenciones.Retenciones toRet) {

        String lsUuid = "";
        List<Object> laLstComp = null;
        if (toRet.getComplemento() != null) {
            laLstComp = toRet.getComplemento().getAny();
        }
        if (laLstComp != null) {
            for (Object loObj : laLstComp) {

                if (loObj instanceof ElementNSImpl) {
                    ElementNSImpl loDomElement = (ElementNSImpl) loObj;
                    if (loDomElement.getNodeName().contains(
                            "TimbreFiscalDigital")) {
                        lsUuid = loDomElement.getAttribute("UUID");
                        break;

                    }

                }
            }
        }
        return lsUuid;
    }

    public String generaCadenaOriginalCfd(
            mx.com.televisa.cofidi.cfd.Comprobante toCfd) {
        StringBuilder loStrBuilder = new StringBuilder();

        loStrBuilder.setLength(0);

        // COMPROBANTE
        loStrBuilder
                .append("||")
                .append(toCfd.getVersion() != null ? toCfd.getVersion()
                        : Constantes.lsCAD_VACIA)
                .append("|")
                .append(toCfd.getSerie() != null ? toCfd.getVersion()
                        : Constantes.lsCAD_VACIA)
                .append("|")
                .append(toCfd.getFolio() != null ? toCfd.getFolio()
                        : Constantes.lsCAD_VACIA)
                .append("|")
                .append(toCfd.getFecha() != null ? toCfd.getFecha().toString()
                        : Constantes.lsCAD_VACIA)
                .append("|")
                .append(toCfd.getNoAprobacion() != null ? toCfd
                        .getNoAprobacion().toString() : Constantes.lsCAD_VACIA)
                .append("|")
                .append(toCfd.getAnoAprobacion() != null ? toCfd
                        .getAnoAprobacion().toString() : Constantes.lsCAD_VACIA)
                .append("|")
                .append(toCfd.getTipoDeComprobante() != null ? toCfd
                        .getTipoDeComprobante() : Constantes.lsCAD_VACIA)
                .append("|")
                .append(toCfd.getFormaDePago() != null ? toCfd.getFormaDePago()
                        : Constantes.lsCAD_VACIA)
                .append("|")
                .append(toCfd.getCondicionesDePago() != null ? toCfd
                        .getCondicionesDePago() : Constantes.lsCAD_VACIA)
                .append("|")
                .append(toCfd.getSubTotal() != null ? toCfd.getSubTotal()
                        .toString() : Constantes.lsCAD_VACIA)
                .append("|")
                .append(toCfd.getDescuento() != null ? toCfd.getDescuento()
                        .toString() : Constantes.lsCAD_VACIA)
                .append("|")
                .append(toCfd.getTotal() != null ? toCfd.getTotal().toString()
                        : Constantes.lsCAD_VACIA)
                .append("|")
                .append(toCfd.getMetodoDePago() != null ? toCfd
                        .getMetodoDePago() : Constantes.lsCAD_VACIA)
                .append("|");

        // EMISOR
        if (toCfd.getEmisor() != null) {
            mx.com.televisa.cofidi.cfd.Comprobante.Emisor loEmisor = toCfd
                    .getEmisor();

            loStrBuilder.append(loEmisor.getRfc()).append("|")
                    .append(loEmisor.getNombre()).append("|")
                    .append(loEmisor.getRfc()).append("|");

            // DOMICILIO FISCAL
            if (loEmisor.getDomicilioFiscal() != null) {
                mx.com.televisa.cofidi.cfd.TUbicacionFiscal loDomicilioFiscal = loEmisor
                        .getDomicilioFiscal();

                loStrBuilder
                        .append(loDomicilioFiscal.getCalle() != null ? loDomicilioFiscal
                                .getCalle() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilioFiscal.getNoExterior() != null ? loDomicilioFiscal
                                .getNoExterior() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilioFiscal.getNoInterior() != null ? loDomicilioFiscal
                                .getNoInterior() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilioFiscal.getColonia() != null ? loDomicilioFiscal
                                .getColonia() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilioFiscal.getLocalidad() != null ? loDomicilioFiscal
                                .getLocalidad() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilioFiscal.getReferencia() != null ? loDomicilioFiscal
                                .getReferencia() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilioFiscal.getMunicipio() != null ? loDomicilioFiscal
                                .getMunicipio() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilioFiscal.getEstado() != null ? loDomicilioFiscal
                                .getEstado() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilioFiscal.getPais() != null ? loDomicilioFiscal
                                .getPais() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilioFiscal.getCodigoPostal() != null ? loDomicilioFiscal
                                .getCodigoPostal() : Constantes.lsCAD_VACIA)
                        .append("|");
            }

        }

        // RECEPTOR
        if (toCfd.getReceptor() != null) {
            mx.com.televisa.cofidi.cfd.Comprobante.Receptor loReceptor = toCfd
                    .getReceptor();

            loStrBuilder.append(loReceptor.getRfc()).append("|")
                    .append(loReceptor.getNombre()).append("|")
                    .append(loReceptor.getRfc()).append("|");

            // DOMICILIO FISCAL
            if (loReceptor.getDomicilio() != null) {
                mx.com.televisa.cofidi.cfd.TUbicacion loDomicilio = loReceptor
                        .getDomicilio();

                loStrBuilder
                        .append(loDomicilio.getCalle() != null ? loDomicilio
                                .getCalle() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilio.getNoExterior() != null ? loDomicilio
                                .getNoExterior() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilio.getNoInterior() != null ? loDomicilio
                                .getNoInterior() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilio.getColonia() != null ? loDomicilio
                                .getColonia() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilio.getLocalidad() != null ? loDomicilio
                                .getLocalidad() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilio.getReferencia() != null ? loDomicilio
                                .getReferencia() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilio.getMunicipio() != null ? loDomicilio
                                .getMunicipio() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilio.getEstado() != null ? loDomicilio
                                .getEstado() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilio.getPais() != null ? loDomicilio
                                .getPais() : Constantes.lsCAD_VACIA)
                        .append("|")
                        .append(loDomicilio.getCodigoPostal() != null ? loDomicilio
                                .getCodigoPostal() : Constantes.lsCAD_VACIA)
                        .append("|");
            }

        }

        // CONCEPTOS
        List<ConceptoDTO> laConceptos = agregarConceptosDtoDeCfd(toCfd);
        for (ConceptoDTO loConceptoDTO : laConceptos) {
            loStrBuilder.append(loConceptoDTO.getPsCantidad()).append("|")
                    .append(loConceptoDTO.getPsUnidad()).append("|")
                    .append(loConceptoDTO.getPsDescripcion()).append("|")
                    .append(loConceptoDTO.getPsPrecioUnitario()).append("|")
                    .append(loConceptoDTO.getPsImporte()).append("|");

        }

        loStrBuilder.append("|");

        return loStrBuilder.toString();
    }

    /**
     * llamada manual a la carga continua realizada en ProcesoSchedule
     */
    @SuppressWarnings("unchecked")
    public void cargaContinua() { // DMAP Comment : Dead Code Detected - The Following Method has no reference cargaContinua
        poLOGGER.info("Cargas.cargaContinua: " + new Date());

        if (Cargas.isPbCargaEnEjecucion()) {
            // Para evitar que se ejecute 2 veces el proceso
            poLOGGER.info("Ya hay un proceso de carga en marcha");
            Utils.agregarMsgWarn("Ya hay un proceso de carga en marcha");
            Cargas.setPbCargaEnEjecucion(false);
            return;
        }

        if (poEntityManager == null || !poEntityManager.isOpen()) {
            poLOGGER.info("entityManager null y/o close");
            // Se indica que NO hay un proceso de carga ejecutandose
            Cargas.setPbCargaEnEjecucion(false);
            // No se puede ejecutar sino hay conexion a la BD
            return;
        }

        // Se indica que comienza el proceso de carga
        Cargas.setPbCargaEnEjecucion(true);

        /**
         * -------------1.- LEER PARAMETROS Ruta raiz Pac activo
         */
        String lsRootPath = null;
        List<XxcofidiPacCtTab> laListPac = null;
        List<XxcofidiOrigenCtTab> laListOrigen = null;
        try {
            /*
             * RUTA RAIZ
             */
            Query loQryHqlRoot = poEntityManager.createNamedQuery(
                    "selParametroById")
                    .setParameter(
                            1,
                            new XxcofidiParametroCtTab(
                                    Constantes.loID_RUTA_RAIZ_CARGA));

            List<XxcofidiParametroCtTab> laListParam;
            laListParam = loQryHqlRoot.setMaxResults(1).getResultList();

            if (!laListParam.isEmpty()) {
                lsRootPath = laListParam.get(0).getValor();
            }

            /*
             * PAC's
             */
            Query loQryHqlPac = poEntityManager.createNamedQuery(
                    "selPacByEstado").setParameter(1,
                    Constantes.loSTS_ACTIVO_OBJ);
            laListPac = new ArrayList<XxcofidiPacCtTab>();
            laListPac = loQryHqlPac.getResultList();

            /*
             * ORIGENES
             */
            laListOrigen = poCommonbd
                    .seleccionarOrigenesByEstado(Constantes.loSTS_ACTIVO_OBJ);

        } catch (Exception e) {
            poLOGGER.error(e);
        }

        if (lsRootPath != null && !laListPac.isEmpty()
                && !laListOrigen.isEmpty()) {

            for (XxcofidiPacCtTab loPac : laListPac) {

                for (XxcofidiOrigenCtTab loOrigen : laListOrigen) {

                    /**
                     * ---------2.- EJECUTAR PROCESO DE CARGA
                     */
                    Cargas loCargas = new Cargas();
                    loCargas.cargaInicialFileMultiPacs(lsRootPath,
                            loPac.getPac(), loOrigen, poEntityManager, 200);

                }

            }
        } else {
            poLOGGER.info("Sin ruta de carga, cargas, cargaContinua()");
        }

        // Al terminar, Se indica que NO hay un proceso de carga ejecutandose
        Cargas.setPbCargaEnEjecucion(false);
    }

    /***
     * Metodo para agregar los conceptos desde un objecto JAXB Comprobante CFDI
     * a un objeto ConceptoDTO para su uso en la generacion del reporte
     * 
     * @param toCfdi
     *            Comprobante CFDI en ojeto jaxb
     * 
     * @return Lista con los conceptos
     */
    public List<ConceptoDTO> agregarConceptosDtoDeCfdi(
            mx.com.televisa.cofidi.cfdi.Comprobante toCfdi) {

        List<ConceptoDTO> laConceptosDto = new ArrayList<ConceptoDTO>();
        for (mx.com.televisa.cofidi.cfdi.Comprobante.Conceptos.Concepto loConcepto : toCfdi
                .getConceptos().getConcepto()) {

            ConceptoDTO loConceptoDto = new ConceptoDTO();

            loConceptoDto.setPsUnidad(loConcepto.getUnidad());
            loConceptoDto
                    .setPsCantidad(loConcepto.getCantidad() != null ? loConcepto
                            .getCantidad().toString() : Constantes.lsCAD_VACIA);
            loConceptoDto.setPsDescripcion(loConcepto.getDescripcion());
            loConceptoDto
                    .setPsImporte(loConcepto.getImporte() != null ? loConcepto
                            .getImporte().toString() : Constantes.lsCAD_VACIA);
            loConceptoDto
                    .setPsPrecioUnitario(loConcepto.getValorUnitario() != null ? loConcepto
                            .getValorUnitario().toString()
                            : Constantes.lsCAD_VACIA);

            laConceptosDto.add(loConceptoDto);
        }
        return laConceptosDto;
    }

    /***
     * Metodo para agregar los conceptos desde un objecto JAXB Comprobante CFD a
     * un objeto ConceptoDTO para su uso en la generacion del reporte
     * 
     * @param toCfd
     *            Comprobante CFD en ojeto jaxb
     * 
     * @return Lista con los conceptos
     */
    public List<ConceptoDTO> agregarConceptosDtoDeCfd(Comprobante toCfd) {

        List<ConceptoDTO> laConceptosDto = new ArrayList<ConceptoDTO>();
        for (Comprobante.Conceptos.Concepto loConcepto : toCfd.getConceptos()
                .getConcepto()) {

            ConceptoDTO loConceptoDto = new ConceptoDTO();

            loConceptoDto.setPsUnidad(loConcepto.getUnidad());
            loConceptoDto
                    .setPsCantidad(loConcepto.getCantidad() != null ? loConcepto
                            .getCantidad().toString() : Constantes.lsCAD_VACIA);
            loConceptoDto.setPsDescripcion(loConcepto.getDescripcion());
            loConceptoDto
                    .setPsImporte(loConcepto.getImporte() != null ? loConcepto
                            .getImporte().toString() : Constantes.lsCAD_VACIA);
            loConceptoDto
                    .setPsPrecioUnitario(loConcepto.getValorUnitario() != null ? loConcepto
                            .getValorUnitario().toString()
                            : Constantes.lsCAD_VACIA);

            laConceptosDto.add(loConceptoDto);
        }
        return laConceptosDto;
    }
/***
 * Metodo para agregar conceptos obtenidos de XML
 * a CFDI 3.3
 * @Param 
 *        toCfdi
 * @return
 * 		   laConceptosDto
 *  		
 */
    
    public List<ConceptoDTO> agregarConceptosDtoDeCfdi33(
            mx.com.televisa.cofidi.cfdi33.Comprobante toCfdi) {

        List<ConceptoDTO> laConceptosDto = new ArrayList<ConceptoDTO>();
        for (mx.com.televisa.cofidi.cfdi33.Comprobante.Conceptos.Concepto loConcepto : toCfdi
                .getConceptos().getConcepto()) {

            ConceptoDTO loConceptoDto = new ConceptoDTO();
            loConceptoDto.setPsClaveProductoServicio(loConcepto
                    .getClaveProdServ());
            loConceptoDto.setPsClaveUnidad(loConcepto.getClaveUnidad());
            loConceptoDto.setPsUnidad(Utils.getValorNoNull(loConcepto
                    .getUnidad()));
            loConceptoDto.setPsDescripcion(loConcepto.getDescripcion());
            String lsInformacionAduanera = "";
            for (InformacionAduanera loInformacionAduanera : loConcepto
                    .getInformacionAduanera()) {
                if (!Utils.isNullOrEmpty(loInformacionAduanera
                        .getNumeroPedimento())) {
                    lsInformacionAduanera += loInformacionAduanera
                            .getNumeroPedimento() + "<br>";
                }
                loConceptoDto.setPsPedimento(Utils
                        .getValorNoNull(lsInformacionAduanera));

                loConceptoDto
                        .setPsCantidad(loConcepto.getCantidad() != null ? loConcepto
                                .getCantidad().toString()
                                : Constantes.lsCAD_VACIA);
                loConceptoDto
                        .setPsPrecioUnitario(loConcepto.getValorUnitario() != null ? loConcepto
                                .getValorUnitario().toString()
                                : Constantes.lsCAD_VACIA);

                loConceptoDto
                        .setPsImporte(loConcepto.getImporte() != null ? loConcepto
                                .getImporte().toString()
                                : Constantes.lsCAD_VACIA);

                laConceptosDto.add(loConceptoDto);
            }
        }
        return laConceptosDto;
    }

    /***
     * Metodo para agregar CFDI Relacionados a CFDI 3.3
     * 
     * @Param toCfdi
     * @return lsCfdiRelacionados
     * 
     */
    public String agregarCfdiRelacionadosCfdi33(
            mx.com.televisa.cofidi.cfdi33.Comprobante toCfdi33) {
        StringBuilder loSBCfdiRelacionados = new StringBuilder("");
        if (toCfdi33.getCfdiRelacionados() != null) {
            for(CfdiRelacionado loCfdiRelacionados : toCfdi33
                    .getCfdiRelacionados().getCfdiRelacionado()) {
                if (!Utils.isNullOrEmpty(loCfdiRelacionados.getUUID())) {
                    loSBCfdiRelacionados.append(loCfdiRelacionados.getUUID());
                    loSBCfdiRelacionados.append("<br>");
                }
            }
        }
        return loSBCfdiRelacionados.toString();
    }

    private void procesarCFDI33(EntityManager toEntityManager,
            File toFileXml, String tsPacName, XxcofidiOrigenCtTab toOrigen,
            File loFilePdf, String tsProcesadosDirPath, String tsFecDelDia) {
        try {
            mx.com.televisa.cofidi.cfdi33.Comprobante loCfdi33 = JaxbUtils
                    .convertXmltoComprobanteCfdi33(toFileXml.getAbsolutePath());

            // Se obtiene el nuevo nombre del archivo version 3.3
            String lsNomNuevo = Utils.getNombreNuevoComprobanteV33(loCfdi33,
                    obtenerUuidCfdi33(loCfdi33), tsFecDelDia);

            // Objetos a mapear
            XxcofidiDocumentoTab loDocXml = new XxcofidiDocumentoTab();
            XxcofidiDocumentoTab loDocPdf = new XxcofidiDocumentoTab();
            XxcofidiFacturaTab loFactura = new XxcofidiFacturaTab();

            /**
             * 3.2.- Mapear Objeto JAXB a Objeto Entity
             */
            loFactura = fillFacturaTabFromCfdi33(loCfdi33, tsPacName,
                    toOrigen.getOrigen());

            /**
             * 3.4- Guardar BLOB xml Si se guarda con exito renombrarlo
             */
            loDocXml.setNomArchivo(lsNomNuevo);
            loDocXml.setTipoArchivo("xml");
            loDocXml.setArchivo(Utils.convertirBlob(toFileXml));

            toEntityManager.persist(loDocXml);
            toEntityManager.flush();
            
            StringBuilder loStrBuilder = new StringBuilder();
            loStrBuilder.append(tsProcesadosDirPath)
                    .append(File.separator).append(lsNomNuevo)
                    .append(".pdf");
            String lsArchivoPdfFinal = loStrBuilder.toString();
            // Validar aqui los parametros de configuracion del origen:
            // procesar XML y PDF o solo XML
            boolean lbPdfGenerado = false;
			if (toOrigen.isProcesarSoloXml()) {
				// Generar por defecto el formato generico v 3.3
				ReporteGenericoDTO loRepGenDto = llenaReporteFromCfdi33(loCfdi33);
				lbPdfGenerado = generarPdf(lsArchivoPdfFinal, loRepGenDto, true);
				if (lbPdfGenerado) {
					loDocPdf.setArchivo(Utils.convertirBlob(lsArchivoPdfFinal));
				}

			} else {
                // Procesar ambos XML y PDF, sino existe el pdf, se tiene
                // generar y guardar en el formato version 3.3
                lbPdfGenerado = loFilePdf.exists();
                if (lbPdfGenerado) {
                    loDocPdf.setArchivo(Utils.convertirBlob(loFilePdf));

                } else {
                    // Generar PDF CFDI version 3.3
                    ReporteGenericoDTO loRepGenDto = llenaReporteFromCfdi33(loCfdi33);

                    lbPdfGenerado = generarPdf(lsArchivoPdfFinal, loRepGenDto,
                            true);
                    if (lbPdfGenerado) {
                        loDocPdf.setArchivo(Utils
                                .convertirBlob(lsArchivoPdfFinal));
                    }
                }
            }
			if (lbPdfGenerado) {
				loDocPdf.setNomArchivo(lsNomNuevo);
				loDocPdf.setTipoArchivo("pdf");

				toEntityManager.persist(loDocPdf);
				toEntityManager.flush();
				// settear el documento resultante
				loFactura.setXxcofidiDocumentoTabByIdDocumentoPdfFk(loDocPdf);
			}

            /**
             * Guardar BLOBS
             */

            // DOCUMENTOS
            loFactura.setXxcofidiDocumentoTabByIdDocumentoXmlFk(loDocXml);

            toEntityManager.persist(loFactura);
            toEntityManager.flush();

            /**
             * Mover Archivos a carpeta procesados
             */
            loStrBuilder.setLength(0);
            loStrBuilder.append(tsProcesadosDirPath).append(File.separator)
                    .append(lsNomNuevo).append(".xml");
            String lsPathXmlMovedFile = loStrBuilder.toString();
            File loMovedFileXml = new File(lsPathXmlMovedFile);

            if (toFileXml.renameTo(loMovedFileXml)) {

                if (loFilePdf.exists()) {
                    loStrBuilder.setLength(0);
                    loStrBuilder.append(tsProcesadosDirPath)
                            .append(File.separator).append(lsNomNuevo)
                            .append(".pdf");
                    String lsPathPdfMovedFile = loStrBuilder.toString();

                    File loMovedFilePdf = new File(lsPathPdfMovedFile);

                    if (loFilePdf.renameTo(loMovedFilePdf)) {
                        // PDF, Movido Correctamente
                    } else {
                        poLOGGER.error("PDF, error al mover: "
                                + lsPathPdfMovedFile);
                    }
                }
            } else {
                poLOGGER.error("XML, error al mover: " + lsPathXmlMovedFile);
            }

            // Al terminar el proceso, registrar en la BD las relaciones del
            // CFDI version 3.3
            RegistroCFDI33 loRegistroCFDI33;
            loRegistroCFDI33 = new RegistroCFDI33(toEntityManager, loFactura,
                    loCfdi33);
            loRegistroCFDI33.registrarCFDI33();

        } catch (Exception e) {
            poLOGGER.error("Error, procesarVersion33(): ", e);
        }
    }

    /***
     * Metodo que a partir de un objeto JAXB Comprobante(cfdi version 3.3)
     * genera un objeto ReporteGenericoDTO que sirve como base para la
     * generacion de pdf generico version 3.3
     * 
     * @param toCfdi33
     *            Objeto JAXB comprobante tipo cfdi version 3.3
     * 
     * @return ReporteGenericoDTO
     */
    public ReporteGenericoDTO llenaReporteFromCfdi33(
            mx.com.televisa.cofidi.cfdi33.Comprobante toCfdi33) {

        ReporteGenericoDTO reporte = new ReporteGenericoDTO();

        reporte.setPsRfc(toCfdi33.getEmisor().getRfc());

        reporte.setPsTipoDocumento(Utils.getTipoComprobanteReporte(toCfdi33
                .getTipoDeComprobante()));// Factura, Nota de Credito o Traslado

        reporte.setPsSerie(toCfdi33.getSerie());
        reporte.setPsFolio(Utils.getValorNoNull(toCfdi33.getFolio()));

        /*
         * Este campo no se encuentra en el reporte, existe el field pero no se
         * pinta en el reporte.
         */
        // UUID = Número de Factura, para la version 3.3
        // reporte.setPsNumeroFatura(obtenerUuidCfdi33(toCfdi));

        // El folio fiscal desaparece, se setea el uuid para el reporte
        reporte.setPsFolioFiscal(obtenerUuidCfdi33(toCfdi33));

        reporte.setPsNumeroCertificadoDigital(toCfdi33.getNoCertificado());

        reporte.setPsFechaEmision(Utils.formatearFecha(toCfdi33.getFecha()
                .toGregorianCalendar().getTime(), Utils.liDD_MMMM_YYYY));

        reporte.setPsLugarExpedicion(toCfdi33.getLugarExpedicion());

        reporte.setPsClienteNombre(toCfdi33.getReceptor().getNombre());

        reporte.setPsClienteRfc(toCfdi33.getReceptor().getRfc());

        reporte.setPsTipoComprobante(toCfdi33.getTipoDeComprobante().value());

        reporte.setPsUsoCfdi(toCfdi33.getReceptor().getUsoCFDI().value());

        reporte.setPsClienteFormaPago(toCfdi33.getFormaPago());

        reporte.setPsClaveConfirmacion(toCfdi33.getConfirmacion());

        reporte.setPsCfdiRelacionado(this.agregarCfdiRelacionadosCfdi33(toCfdi33));

        reporte.setPsTipoDeCambio(Utils.getValorNoNull(toCfdi33.getTipoCambio())
                .toString());

        reporte.setPsImporteTotalLetra(Utils.convertirNumeroALetras(toCfdi33
                .getTotal().toString()));

        reporte.setPsImporteSubtotal(toCfdi33.getSubTotal().toString());

        reporte.setPsImporteTotal(toCfdi33.getTotal().toString());

        reporte.setPsCadenaOriginalCertificado(toCfdi33.getCertificado());

        // Verificar sello emisor
        reporte.setPsSelloDigitalEmisor(toCfdi33.getSello());

        reporte.setPsSelloDigitalSat(obtenerDetalleTimbreFiscalDigitalCfdi33(
                toCfdi33, "SelloSAT"));

        reporte.setPsCertificadoSat(obtenerDetalleTimbreFiscalDigitalCfdi33(
                toCfdi33, "NoCertificadoSAT"));

        reporte.setPsFolioFiscal(obtenerDetalleTimbreFiscalDigitalCfdi33(
                toCfdi33, "UUID"));

        reporte.setPsFechaCertificadoCFDI(obtenerDetalleTimbreFiscalDigitalCfdi33(
                toCfdi33, "FechaTimbrado"));

        // Agregamos detalles al Reporte
        reporte.setPaConceptos(this.agregarConceptosDtoDeCfdi33(toCfdi33));
        // Generamos el codigo QR, se solicito que se quitara el codigo por
        // falta de informacion para generarlo correctamente
//        reporte.setPsStreamCodigoQr(GenerarQr.generaCodigoQr33(reporte));

        return reporte;
    }

    /***
     * Metodo que a partir de un objeto JAXB Comprobante(cfdi) genera un objeto
     * XxcofidiFacturaTab
     * 
     * @param toCfdi33
     *            Objeto JAXB comprobante tipo cfdi
     * 
     * @param tsPac
     *            String con el nombre del PAC
     * 
     * @param tsOrigen
     *            String con el nombre del Origen
     * 
     * @return XxcofidiFacturaTab
     */
    public XxcofidiFacturaTab fillFacturaTabFromCfdi33(
            mx.com.televisa.cofidi.cfdi33.Comprobante toCfdi33, String tsPac,
            String tsOrigen) {

        XxcofidiFacturaTab loFacturaCfdi = new XxcofidiFacturaTab();

        /**
         * Seteo de campos sin Referencia a documentos XML y PDF
         */

        // ESTADO
        loFacturaCfdi.setXxcofidiEstadoCtTab(Constantes.loSTS_ACTIVO_OBJ);

        // CLIENTE TRANSACCIONAL, XXX, ROS, no aplica para v 3.3

        // COMPROBANTE
        loFacturaCfdi.setSerie(Utils.getValorNoNull(toCfdi33.getSerie()));
        loFacturaCfdi.setFolio(Utils.casteaNumero(toCfdi33.getFolio()));

        String lsUuid = obtenerUuidCfdi33(toCfdi33);
        loFacturaCfdi.setUuid(lsUuid);

        loFacturaCfdi.setFecTimbrado(Utils.getValorXMLCalendar(toCfdi33));

        // EMISOR
        loFacturaCfdi.setNomEmisor(Utils.getValorNoNull(toCfdi33.getEmisor()
                .getNombre()));

        loFacturaCfdi.setRfcEmisor(toCfdi33.getEmisor().getRfc());

        // RECEPTOR
        loFacturaCfdi.setNomReceptor(Utils.getValorNoNull(toCfdi33
                .getReceptor().getNombre()));

        loFacturaCfdi.setRfcReceptor(toCfdi33.getReceptor().getRfc());

        // Campos faltantes
        // FECHA EMISION
        loFacturaCfdi.setFecEmision(toCfdi33.getFecha().toGregorianCalendar()
                .getTime());
        // TIPO COMPROBANTE
        loFacturaCfdi.setTipoComprobante(Utils.getValorTipoComprobante(toCfdi33
                .getTipoDeComprobante()));

        // TOTAL, SUBTOTAL, IMPUESTOS
        loFacturaCfdi.setValTotal(toCfdi33.getTotal().toString());
        loFacturaCfdi.setValSubtotal(toCfdi33.getSubTotal().toString());
        if (toCfdi33.getImpuestos() != null) {
            // XXX, ROS, falta hacer pruebas con ejemplos que contengas impuestos

            if (toCfdi33.getImpuestos().getTotalImpuestosTrasladados() != null) {
                loFacturaCfdi.setValImpuesto(toCfdi33.getImpuestos()
                        .getTotalImpuestosTrasladados().toString());

            } else if (toCfdi33.getImpuestos().getTotalImpuestosRetenidos() != null) {
                loFacturaCfdi.setValImpuesto(toCfdi33.getImpuestos()
                        .getTotalImpuestosRetenidos().toString());
            } else {
                loFacturaCfdi.setValImpuesto(Constantes.lsCAD_VACIA);
            }

        }
        // PAC Y ORIGEN
        loFacturaCfdi.setPac(tsPac);
        loFacturaCfdi.setOrigen(tsOrigen);

        return loFacturaCfdi;

    }

    /**
     * Metodo que devuelve el valor de la cuenta predial para un CFDI version
     * 3.3
     * 
     * @param toCfdi33
     *            El CFDI version 3.3
     * @return El valor de la Cuenta predial o cadena vacia sino lo encuentra
     */
    public String getCuentaPredial(
            mx.com.televisa.cofidi.cfdi33.Comprobante toCfdi33) {
        if (!Utils.isNullOrEmpty(toCfdi33.getConceptos().getConcepto())) {
            for (Concepto loConcepto : toCfdi33.getConceptos().getConcepto()) {
                if (loConcepto.getCuentaPredial() != null) {
                    return loConcepto.getCuentaPredial().getNumero();
                }
            }
        }
        return Constantes.lsCAD_VACIA;
    }

}
