/**
 * Project: COFIDI
 * 
 * File: Utils.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.utilities;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.sql.rowset.serial.SerialBlob;
import javax.sql.rowset.serial.SerialException;

import mx.com.televisa.cofidi.cfdi33.CTipoDeComprobante;
import mx.com.televisa.cofidi.dto.ConsultaDTO;
import mx.com.televisa.cofidi.entity.XxcofidiDocumentoTab;
import mx.com.televisa.cofidi.entity.XxcofidiOrigenCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;
import mx.com.televisa.cofidi.utilities.Constantes.TipoComprobanteConst;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.faces.FacesMessages;
import org.jboss.seam.international.StatusMessage;
import org.jboss.seam.international.StatusMessages;

import com.google.common.io.Files;
import com.lowagie.text.DocumentException;
import com.lowagie.text.pdf.PdfCopyFields;
import com.lowagie.text.pdf.PdfReader;

/**
 * Clase en la que se tienen un conjunto de utilerias necesarias para realizar
 * tareas comunes en todo el proceso, tales como formateo de cantidades y fechas
 * y funciones particulares.
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
@Name("utils")
@Scope(ScopeType.APPLICATION)
public class Utils implements Serializable {

    // Variable autogenerada por la herramienta
    private static final long    serialVersionUID = -6632312052944995755L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger  poLOGGER         = Logger.getLogger(
                                                          Utils.class);
    private static DecimalFormat poFormatoMoneda  = new DecimalFormat();

    static {
        poFormatoMoneda.setMaximumFractionDigits(2);
        poFormatoMoneda.setMinimumFractionDigits(2);
        poFormatoMoneda.setGroupingUsed(false);
        poFormatoMoneda.setRoundingMode(RoundingMode.DOWN);
    }

    // Constructor de la clase
    public Utils() {
    }

    // Contantes para el control de los tipos de mensajes
    public static final int                 liINFO                = 0;
    public static final int                 liWARN                = 1;
    public static final int                 liERROR               = 2;
    public static final int                 liFATAL               = 3;

    // Constantes para determinar el formato de la fecha
    /** Para transformar fecha en el formato "dd-MM-yyyy", ej. 29-01-2013 */
    public static final Integer             liDD_MM_YYYY          = new Integer( // DMAP Comment : Dead Code Detected - The Following Field has no reference liDD_MM_YYYY
                                                                          0);
    /** Para transformar fecha en el formato "yyyy-MM-dd", ej. 2013-01-29 */
    public static final Integer             liYYYY_MM_DD          = new Integer( // DMAP Comment : Dead Code Detected - The Following Field has no reference liYYYY_MM_DD
                                                                          1);
    /** Para transformar fecha en el formato "dd MMMM yyyy" ej. 29-Enero-2013 */
    public static final Integer             liDD_MMMM_YYYY        = new Integer( // DMAP Comment : Dead Code Detected - The Following Field has no reference liDD_MMMM_YYYY
                                                                          2);
    /** Para transformar fecha en el formato "dd/MM/yyyy", ej. 29/01/2013 */
    public static final Integer             liDD_MM_YYYY_2        = new Integer( // DMAP Comment : Dead Code Detected - The Following Field has no reference liDD_MM_YYYY_2
                                                                          3);
    /** Para transformar fecha en el formato "yyyyMMdd", ej. 20130129 */
    public static final Integer             liYYYYMMDD            = new Integer( // DMAP Comment : Dead Code Detected - The Following Field has no reference liYYYYMMDD
                                                                          4);
    /**
     * Para transformar fecha en el formato "MM/yyyy", ej. 01/2013 para Enero
     * 2013
     */
    public static final Integer             liMM_YYYY             = new Integer( // DMAP Comment : Dead Code Detected - The Following Field has no reference liMM_YYYY
                                                                          5);
    public static final Integer             liDD_MM_YYYY_HHMMSS   = new Integer( // DMAP Comment : Dead Code Detected - The Following Field has no reference liDD_MM_YYYY_HHMMSS
                                                                          6);
    public static final Integer             liYYYY_DD_MM          = new Integer( // DMAP Comment : Dead Code Detected - The Following Field has no reference liYYYY_DD_MM
                                                                          7);
    public static final Integer             liYYYY_MM_dd_T_HHMMSS = new Integer( // DMAP Comment : Dead Code Detected - The Following Field has no reference liYYYY_MM_dd_T_HHMMSS
                                                                          8);

    /**
     * Arreglo que contiene todos los formatos de fechas manejados por los
     * metodos internos
     */
    private static final SimpleDateFormat[] paSdf                 = {
            new SimpleDateFormat("dd-MM-yyyy"),
            new SimpleDateFormat("yyyy-MM-dd"),
            new SimpleDateFormat("dd-MMMM-yyyy"),
            new SimpleDateFormat("dd/MM/yyyy"),
            new SimpleDateFormat("yyyyMMdd"), new SimpleDateFormat("MM/yyyy"),
            new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"),
            new SimpleDateFormat("yyyy-dd-MM"),
            new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss")        };

    /**
     * Trasforma una fecha (java.util.Date) al formato indicado, los valores son
     * los siguiente:<br/>
     * <ul>
     * <li>0 = "dd-MM-yyyy"</li>
     * <li>1 = "yyyy-MM-dd"</li>
     * <li>2 = "dd MMM yyyy"</li>
     * <li>3 = "dd/MM/yyyy"</li>
     * <li>4 = "yyyyMMdd"</li>
     * <li>5 = "MM/yyyy"</li>
     * </ul>
     * 
     * @param ttFecha
     *            La fecha que se desea tranformar
     * @param tiFormato
     *            El formato de fecha deseado
     * @return La fecha en cadena con el formato deseado
     */
    public static String formatearFecha(Date ttFecha, int tiFormato) { // DMAP Comment : Dead Code Detected - The Following Method has no reference formatearFecha
        if (ttFecha == null)
            return Constantes.lsCAD_VACIA;
        return paSdf[tiFormato].format(ttFecha);
    }

    /**
     * Trasforma cadena fecha con el formato indicado en un objeto
     * java.util.Date, los valores son los siguiente:<br/>
     * <ul>
     * <li>0 = "dd-MM-yyyy"</li>
     * <li>1 = "yyyy-MM-dd"</li>
     * <li>2 = "dd MMM yyyy"</li>
     * <li>3 = "dd/MM/yyyy"</li>
     * <li>4 = "yyyyMMdd"</li>
     * <li>5 = "MM/yyyy"</li>
     * </ul>
     * 
     * @param ttFecha
     *            La fecha que se desea tranformar
     * @param tiFormato
     *            formato de fecha deseado
     * @return La fecha transformada o la fecha del dia en caso de error
     */
    public static Date castearFecha(String ttFecha, int tiFormato) { // DMAP Comment : Dead Code Detected - The Following Method has no reference castearFecha
        Date ltFechaDate = null;
        if (isNullOrEmpty(ttFecha)) {
            return ltFechaDate;
        }
        try {
            ltFechaDate = paSdf[tiFormato].parse(ttFecha);
        } catch (ParseException e) {
            ltFechaDate = new Date();
        }
        return ltFechaDate;
    }

    /**
     * Metodo que regresa una fecha N dias hacia atras apartir de la fecha dada
     * como parametro
     * 
     * @param tsFecha
     *            Fecha base a partir dela que se restan los dias especificados
     * @param tiDiasAntes
     *            Numero de dias a restar a la fecha base
     * @return Fecha (Date) N dias antes
     */
    public static Date obtenerFechaNDiasAntes(Date tsFecha, int tiDiasAntes) { // DMAP Comment : Dead Code Detected - The Following Method has no reference obtenerFechaNDiasAntes
        Date ltFechaAnterior = null;

        Calendar loCalendar = Calendar.getInstance();
        loCalendar.setTime(tsFecha);
        loCalendar.add(Calendar.DATE, -tiDiasAntes);

        ltFechaAnterior = loCalendar.getTime();
        return ltFechaAnterior;
    }

    /**
     * Metodo utilizado para agregar mensajes al contexto
     * 
     * @param tsMensaje
     *            Mensaje que sera mostrado, por defecto sera de información
     * @param tiTipo
     *            Nivel de Severidad del mensaje, Ejemplo:
     *            <ul>
     *            <li>Utils.INFO = Informacion</li>
     *            <li>Utils.WARN = Warning/Alerta</li>
     *            <li>Utils.ERROR = Error</li>
     *            <li>Utils.FATAL = Error Fatal</li>
     *            </ul>
     */
    public static void agregarMensaje(String tsMensaje, int tiTipo) { // DMAP Comment : Dead Code Detected - The Following Method has no reference agregarMensaje
        switch (tiTipo) {
        case liINFO:
            agregarMsgInfo(tsMensaje);
            break;
        case liWARN:
            agregarMsgWarn(tsMensaje);
            break;
        case liERROR:
            agregarMsgError(tsMensaje);
            break;
        case liFATAL:
            agregarMsgFatal(tsMensaje);
            break;
        default:
            agregarMsgInfo(tsMensaje);
            break;
        }
    }

    /**
     * Agrega un mensaje al contexto
     * 
     * @param tsMensaje
     *            Mensaje que sera agregado
     * @param tiTipo
     *            Especifica el tipo de mensaje que sera mostrado
     * @param tiIdComponente
     *            Identificador del componente en pantalla al que pertenece el
     *            mensaje
     */
    public static void agregarMensaje(String tsMensaje, int tiTipo, // DMAP Comment : Dead Code Detected - The Following Method has no reference agregarMensaje
            String tiIdComponente) {
        switch (tiTipo) {
        case liINFO:
            FacesMessages.instance().addToControl(tiIdComponente,
                    StatusMessage.Severity.INFO, tiIdComponente, tsMensaje);
            break;
        case liWARN:
            FacesMessages.instance().addToControl(tiIdComponente,
                    StatusMessage.Severity.WARN, tiIdComponente, tsMensaje);
            break;
        case liERROR:
            FacesMessages.instance().addToControl(tiIdComponente,
                    StatusMessage.Severity.ERROR, tiIdComponente, tsMensaje);
            break;
        case liFATAL:
            FacesMessages.instance().addToControl(tiIdComponente,
                    StatusMessage.Severity.FATAL, tiIdComponente, tsMensaje);
            break;
        default:
            FacesMessages.instance().addToControl(tiIdComponente,
                    StatusMessage.Severity.INFO, tiIdComponente, tsMensaje);
            break;
        }
    }

    /**
     * Limpia todos los mensajes del contexto
     */
    public static void limpiarMensajes() { // DMAP Comment : Dead Code Detected - The Following Method has no reference limpiarMensajes
        FacesMessages.instance().clear();
        FacesMessages.instance().clearGlobalMessages();
        StatusMessages.instance().clear();
        StatusMessages.instance().clearGlobalMessages();
    }

    /**
     * Agrega un mensaje de informacion
     * 
     * @param tsMensaje
     *            Mensaje que sera mostrado
     */
    public static void agregarMsgInfo(String tsMensaje) {
        StatusMessages.instance().addFromResourceBundleOrDefault(
                StatusMessage.Severity.INFO, tsMensaje, tsMensaje,
                new Object[0]);
    }

    /**
     * Agrega un mensaje de alerta/warning
     * 
     * @param tsMensaje
     *            Mensaje que sera mostrado
     */
    public static void agregarMsgWarn(String tsMensaje) {
        StatusMessages.instance().addFromResourceBundleOrDefault(
                StatusMessage.Severity.WARN, tsMensaje, tsMensaje,
                new Object[0]);
    }

    /**
     * Agrega un mensaje de error
     * 
     * @param tsMensaje
     *            Mensaje que sera mostrado
     */
    public static void agregarMsgError(String tsMensaje) {
        StatusMessages.instance().addFromResourceBundleOrDefault(
                StatusMessage.Severity.ERROR, tsMensaje, tsMensaje,
                new Object[0]);
    }

    /**
     * Agrega un mensaje de error fatal
     * 
     * @param tsMensaje
     *            Mensaje que sera mostrado
     */
    public static void agregarMsgFatal(String tsMensaje) {
        StatusMessages.instance().addFromResourceBundleOrDefault(
                StatusMessage.Severity.FATAL, tsMensaje, tsMensaje,
                new Object[0]);
    }

    /**
     * Devuelve el nombre completo de un usuario
     * 
     * @param toUsuario
     *            El usuario que se quiere tener el nombre completo
     * @return una cadena con el nombre y apellidos
     */
    public static final String getNombreCompleto(XxcofidiUsuarioTab toUsuario) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getNombreCompleto
        if (toUsuario == null) {
            return Constantes.lsCAD_VACIA;
        }
        StringBuilder loSb = new StringBuilder(toUsuario.getNomUsuario());
        if (toUsuario.getApPaterno() != null) {
            loSb.append(" ");
            loSb.append(toUsuario.getApPaterno());
        }
        if (toUsuario.getApMaterno() != null) {
            loSb.append(" ");
            loSb.append(toUsuario.getApMaterno());
        }
        return loSb.toString();
    }

    /**
     * Cierra un stream o recurso de cualquier tipo
     * 
     * @param toRecurso
     *            Recurso que se desea cerrar
     */
    public static void cerrarRecurso(Closeable toRecurso) { // DMAP Comment : Dead Code Detected - The Following Method has no reference cerrarRecurso
        if (toRecurso != null) {
            try {
                toRecurso.close();
            } catch (IOException e) {
            }
        }
    }

    /**
     * Método utilizado para unir varios arhivos PDF en uno sólo
     * 
     * @param laDocumentos
     *            Lista de documentos que se tienen que unir
     * 
     * @return Los archivos unidos en formato byte[]
     */
    public static byte[] unirPdf(List<XxcofidiDocumentoTab> laDocumentos) { // DMAP Comment : Dead Code Detected - The Following Method has no reference unirPdf

        ByteArrayOutputStream loBaos = new ByteArrayOutputStream();
        try {
            poLOGGER.info("unirPdf() ");

            PdfCopyFields loPdfCopyField = new PdfCopyFields(loBaos);

            byte[] laBlobPdf = null;
            for (XxcofidiDocumentoTab loDocumento : laDocumentos) {
                laBlobPdf = getBlobAsBytes(loDocumento);
                if (laBlobPdf != null) {
                    loPdfCopyField.addDocument(new PdfReader(laBlobPdf));
                }
            }

            loPdfCopyField.close();

        } catch (FileNotFoundException e) {
            poLOGGER.error("FileNotFoundException: ", e);
        } catch (IOException e) {
            poLOGGER.error("IOException: ", e);
        } catch (DocumentException e) {
            poLOGGER.error("DocumentException: ", e);
        }
        return loBaos == null ? null : loBaos.toByteArray();
    }

    /**
     * Devuelve el nombre completo que deberia llevar un archivo
     * 
     * @param toDocumento
     *            Documento de donde se obtiene la informacion
     * 
     * @return El nombre del archivo con extension
     */
    private static String getNombreArchivo(XxcofidiDocumentoTab toDocumento) {
        StringBuilder loSbNombre = null;
        if (toDocumento != null && toDocumento.getNomArchivo() != null) {
            loSbNombre = new StringBuilder(toDocumento.getNomArchivo());
        } else {
            loSbNombre = new StringBuilder("Generico_" + getRandomString(10));
        }
        loSbNombre.append(Constantes.lsPUNTO);
        loSbNombre.append(toDocumento.getTipoArchivo());
        return loSbNombre.toString();
    }

    /**
     * Método utilizado para agregar varios arhivos a un ZIP
     * 
     * @param taDocumentos
     *            Lista de documentos que se tienen que unir
     * 
     * @return Los archivos unidos en formato byte[]
     */
    public static byte[] unirZip(List<XxcofidiDocumentoTab> taDocumentos) { // DMAP Comment : Dead Code Detected - The Following Method has no reference unirZip
        ByteArrayOutputStream loBaos = new ByteArrayOutputStream();
        try {
            poLOGGER.info("unirZip() ");

            ZipOutputStream loZos = new ZipOutputStream(loBaos);

            byte[] laBlobZip = null;
            for (XxcofidiDocumentoTab loDocumento : taDocumentos) {
                laBlobZip = getBlobAsBytes(loDocumento);
                if (laBlobZip != null) {
                    loZos.putNextEntry(new ZipEntry(
                            getNombreArchivo(loDocumento)));
                    loZos.write(laBlobZip);
                    loZos.closeEntry();
                }
            }

            loZos.close();
        } catch (FileNotFoundException e) {
            poLOGGER.error("FileNotFoundException: ", e);
        } catch (IOException e) {
            poLOGGER.error("IOException: ", e);
        }
        return loBaos == null ? null : loBaos.toByteArray();
    }

    /**
     * Método utilizado para unir varios arhivos Xml en uno sólo
     * 
     * @param taDocumentos
     *            Lista de documentos que se tienen que unir
     * 
     * @return Los archivos unidos en formato byte[]
     */
    public static byte[] unirXml(List<XxcofidiDocumentoTab> taDocumentos) { // DMAP Comment : Dead Code Detected - The Following Method has no reference unirXml
        ByteArrayOutputStream loBaos = new ByteArrayOutputStream();
        try {
            poLOGGER.info("unirXml() ");

            byte[] laBlobXml = null;
            for (XxcofidiDocumentoTab loDocumento : taDocumentos) {
                laBlobXml = getBlobAsBytes(loDocumento);
                if (laBlobXml != null) {
                    loBaos.write(laBlobXml);
                }
            }
            poLOGGER.info("baos.size(): " + loBaos.size());

        } catch (FileNotFoundException e) {
            poLOGGER.error("FileNotFoundException: ", e);
        } catch (IOException e) {
            poLOGGER.error("IOException: ", e);
        }
        return loBaos == null ? null : loBaos.toByteArray();
    }

    /**
     * Valida si una cadena es nula o vacia
     * 
     * @param tsCadena
     *            Cadena a validar
     * @return true si la cadena apunta a null o esta vacia, false en caso
     *         contrario
     */
    public static boolean isNullOrEmpty(String tsCadena) {
        return tsCadena == null || tsCadena.isEmpty();
    }

    /**
     * Valida si una lista es nula o vacia
     * 
     * @param taLista
     *            Lista a validar
     * @return true si la lista apunta a null o esta vacia, false en caso
     *         contrario
     */
    @SuppressWarnings("rawtypes")
    public static boolean isNullOrEmpty(List taLista) {
        return taLista == null || taLista.isEmpty();
    }

    /**
     * Valida que una cadena contenga un número que sea diferente de nullo y
     * mayor a cero
     * 
     * @param tsNumero
     *            El número a validar
     * @return
     */
    public static boolean isNumeroValido(String tsNumero) { // DMAP Comment : Dead Code Detected - The Following Method has no reference isNumeroValido
        if (isNullOrEmpty(tsNumero)) {
            return false;
        }
        if (StringUtils.containsOnly(tsNumero, Constantes.lsNUMERO_ENTERO)) {
            return true;
        }
        return false;
    }

    /**
     * Eliminalos espacios al inicio y final de una cadena y la devuelve en
     * mayusculas
     * 
     * @param tsCadena
     *            Cadena a transformar
     * @return La cadena sin espacios y en mayusculas
     */
    public static String formatearCadena(String tsCadena) { // DMAP Comment : Dead Code Detected - The Following Method has no reference formatearCadena
        return tsCadena.trim().toUpperCase();
    }

    /**
     * Metodo que genera un arreglo de bytes a partir de un Documento
     * especificado
     * 
     * @param toDocumento
     *            Documento de donde se obtiene el blob
     * 
     * @return El contenido del archivo en formato de arreglo de bytes
     */
    public static byte[] getBlobAsBytes(XxcofidiDocumentoTab toDocumento) {
        byte[] laBlobAsBytes = null;
        try {
            laBlobAsBytes = toDocumento.getArchivo().getBytes(1,
                    (int) toDocumento.getArchivo().length());
        } catch (SQLException e) {
            poLOGGER.error("Error al convertir el blob a byte[]", e);
        }
        return laBlobAsBytes;
    }

    /**
     * Genera una cadena alfanumerica aleatoria
     * 
     * @param tiLonguitud
     *            longitud de la cadena
     * @return
     */
    public static String getRandomString(int tiLonguitud) {
        if (tiLonguitud > 0) {
            return RandomStringUtils.randomAlphanumeric(tiLonguitud);
        } else {
            return RandomStringUtils.randomAlphanumeric(5);
        }
    }

    /**
     * Metodo que castea las fechas inicial y final para poder realizar
     * correctamente un filtro Between
     * 
     * @param toConsultaDto
     *            Objeto de transporte que contiene las fechas
     */
    public static final void castearFechasBetween(ConsultaDTO toConsultaDto) { // DMAP Comment : Dead Code Detected - The Following Method has no reference castearFechasBetween
        Calendar loHoy = Calendar.getInstance();
        loHoy.setTime(toConsultaDto.getFechaInicial());
        loHoy.set(Calendar.HOUR_OF_DAY, 0);
        loHoy.set(Calendar.MINUTE, 0);
        loHoy.set(Calendar.SECOND, 0);
        loHoy.set(Calendar.MILLISECOND, 0);

        toConsultaDto.setFechaInicial(loHoy.getTime());

        loHoy.setTime(toConsultaDto.getFechaFinal());
        loHoy.set(Calendar.HOUR_OF_DAY, 23);
        loHoy.set(Calendar.MINUTE, 59);
        loHoy.set(Calendar.SECOND, 59);
        loHoy.set(Calendar.MILLISECOND, 999);

        toConsultaDto.setFechaFinal(loHoy.getTime());
    }

    private static final String[] paUNIDADES = { "", "UN ", "DOS ", "TRES ",
                                             "CUATRO ", "CINCO ", "SEIS ",
                                             "SIETE ", "OCHO ", "NUEVE ",
                                             "DIEZ ",
                                             "ONCE ", "DOCE ", "TRECE ",
                                             "CATORCE ", "QUINCE ",
                                             "DIECISEIS",
                                             "DIECISIETE", "DIECIOCHO",
                                             "DIECINUEVE", "VEINTE" };

    private static final String[] paDECENAS  = { "VENTI", "TREINTA ",
                                             "CUARENTA ",
                                             "CINCUENTA ", "SESENTA ",
                                             "SETENTA ", "OCHENTA ",
                                             "NOVENTA ",
                                             "CIEN " };

    private static final String[] paCENTENAS = { "CIENTO ", "DOSCIENTOS ",
                                             "TRESCIENTOS ", "CUATROCIENTOS ",
                                             "QUINIENTOS ", "SEISCIENTOS ",
                                             "SETECIENTOS ", "OCHOCIENTOS ",
                                             "NOVECIENTOS " };

    /**
     * Convierte a letras un numero de la forma 123,456.32
     * 
     * @param tsNumero
     *            Numero en representacion texto
     * @throws NumberFormatException
     *             Si valor del numero no es valido (fuera de rango o )
     * @return Numero en letras
     */
    public static String convertirNumeroALetras(String tsNumero)
            throws NumberFormatException {
        return convertirNumeroALetras(Double.parseDouble(tsNumero));
    }

    /**
     * Convierte un numero en representacion numerica a uno en representacion de
     * texto. El numero es valido si esta entre 0 y 999'999.999
     * 
     * @param number
     *            Numero a convertir
     * @return Numero convertido a texto
     * @throws NumberFormatException
     *             Si el numero esta fuera del rango
     */
    public static String convertirNumeroALetras(double tdNumeroDouble)
            throws NumberFormatException {

        StringBuilder loNumeroLetras = new StringBuilder();

        // formateamos el numero
        String lsNumeroDoubleFormateado = poFormatoMoneda
                .format(tdNumeroDouble);

        // Validar separador de decimales
        lsNumeroDoubleFormateado = lsNumeroDoubleFormateado
                .replaceAll(",", ".");

        tdNumeroDouble = Double.parseDouble(lsNumeroDoubleFormateado);

        // Validamos que sea un numero legal
        if (tdNumeroDouble >= 1000000000) {
            throw new NumberFormatException(
                    "El numero es mayor o igual a 1000000000, "
                            + "no es posible convertirlo");
        }

        if (tdNumeroDouble < 0) {
            throw new NumberFormatException("El numero debe ser positivo");
        }
        String laDividirNumero[] = lsNumeroDoubleFormateado.replace('.', '#')
                .split("#");

        // Descompone el trio de millones
        int liMillon = Integer.parseInt(String.valueOf(obtenerDigitosHasta(
                laDividirNumero[0], 8))
                + String.valueOf(obtenerDigitosHasta(laDividirNumero[0], 7))
                + String.valueOf(obtenerDigitosHasta(laDividirNumero[0], 6)));
        if (liMillon == 1) {
            loNumeroLetras.append("UN MILLON ");
        } else if (liMillon > 1) {
            loNumeroLetras.append(convertirNumero(String.valueOf(liMillon))
                    + "MILLONES ");
        }

        // Descompone el trio de miles
        int liMiles = Integer.parseInt(String.valueOf(obtenerDigitosHasta(
                laDividirNumero[0], 5))
                + String.valueOf(obtenerDigitosHasta(laDividirNumero[0], 4))
                + String.valueOf(obtenerDigitosHasta(laDividirNumero[0], 3)));
        if (liMiles == 1) {
            loNumeroLetras.append("MIL ");
        } else if (liMiles > 1) {
            loNumeroLetras.append(convertirNumero(String.valueOf(liMiles))
                    + "MIL ");
        }

        // Descompone el ultimo trio de unidades
        int liCientos = Integer.parseInt(String.valueOf(obtenerDigitosHasta(
                laDividirNumero[0], 2))
                + String.valueOf(obtenerDigitosHasta(laDividirNumero[0], 1))
                + String.valueOf(obtenerDigitosHasta(laDividirNumero[0], 0)));
        if (liCientos == 1) {
            loNumeroLetras.append("UN");
        }

        if (liMillon + liMiles + liCientos == 0) {
            loNumeroLetras.append("CERO");
        }
        if (liCientos > 1) {
            loNumeroLetras.append(convertirNumero(String.valueOf(liCientos)));
        }

        loNumeroLetras.append("PESOS");

        // Descompone los centavos
        int liCentavos = Integer.parseInt(String.valueOf(obtenerDigitosHasta(
                laDividirNumero[1], 2))
                + String.valueOf(obtenerDigitosHasta(laDividirNumero[1], 1))
                + String.valueOf(obtenerDigitosHasta(laDividirNumero[1], 0)));

        if (liCentavos == 1) {
            loNumeroLetras.append(" CON UN CENTAVO");
        } else if (liCentavos > 1) {
            loNumeroLetras.append(" CON "
                    + convertirNumero(String.valueOf(liCentavos)) + "CENTAVOS");
        }
        return loNumeroLetras.toString();
    }

    /**
     * Convierte los trios de numeros que componen las unidades, las decenas y
     * las centenas del numero.
     * 
     * @param tsNumero
     *            Numero a convetir en digitos
     * @return Numero convertido en letras
     */
    private static String convertirNumero(String tsNumero) {

        if (tsNumero.length() > 3) {
            throw new NumberFormatException(
                    "La longitud maxima debe ser 3 digitos");
        }

        // Caso especial con el 100
        if (tsNumero.equals("100")) {
            return "CIEN";
        }

        StringBuilder loNumeroLetras = new StringBuilder();
        if (obtenerDigitosHasta(tsNumero, 2) != 0)
            loNumeroLetras
                    .append(paCENTENAS[obtenerDigitosHasta(tsNumero, 2) - 1]);

        int liDecenas = Integer.parseInt(String.valueOf(obtenerDigitosHasta(
                tsNumero, 1))
                + String.valueOf(obtenerDigitosHasta(tsNumero, 0)));

        if (liDecenas <= 20)
            loNumeroLetras.append(paUNIDADES[liDecenas]);
        else if (liDecenas > 30 && obtenerDigitosHasta(tsNumero, 0) != 0)
            loNumeroLetras
                    .append(paDECENAS[obtenerDigitosHasta(tsNumero, 1) - 2]
                            + "Y "
                            + paUNIDADES[obtenerDigitosHasta(tsNumero, 0)]);
        else
            loNumeroLetras
                    .append(paDECENAS[obtenerDigitosHasta(tsNumero, 1) - 2]
                            + paUNIDADES[obtenerDigitosHasta(tsNumero, 0)]);

        return loNumeroLetras.toString();
    }

    /**
     * Retorna el digito numerico en la posicion indicada de derecha a izquierda
     * 
     * @param tsNumero
     *            Cadena en la cual se busca el digito
     * @param tiPosicion
     *            Posicion de derecha a izquierda a retornar
     * @return Digito ubicado en la posicion indicada
     */
    private static int obtenerDigitosHasta(String tsNumero, int tiPosicion) {
        if (tsNumero.length() > tiPosicion && tiPosicion >= 0)
            return tsNumero.charAt(tsNumero.length() - tiPosicion - 1) - 48;
        return 0;
    }

    /**
     * Metodo que valida si un boleano es true o false y lo convierte en SI o NO
     * segun sea el caso
     * 
     * @param tbCampo
     *            Campo a validar
     * 
     * @return Una cadena vacia si el campo es null, SI en caso de ser true y NO
     *         en caso de ser false
     */
    public static String validarSiNO(Boolean tbCampo) { // DMAP Comment : Dead Code Detected - The Following Method has no reference validarSiNO
        if (tbCampo == null) {
            return Constantes.lsCAD_VACIA;
        }
        if (tbCampo) {
            return Constantes.lsSI;
        }
        return Constantes.lsNO;
    }

    /**
     * Convierte un cadena a numero Big Decimal
     * 
     * @param tsCadena
     *            Cadena a transformar
     * 
     * @return 0 en caso de error o el valor de la cadena en un objeto Big
     *         Decimal
     */
    public static BigDecimal casteaNumero(String tsCadena) { // DMAP Comment : Dead Code Detected - The Following Method has no reference casteaNumero
        if (isNullOrEmpty(tsCadena)) {
            return BigDecimal.ZERO;
        }
        BigDecimal loValor = BigDecimal.ZERO;
        try {
            loValor = new BigDecimal(tsCadena);
        } catch (Exception e) {
        }
        return loValor;
    }

    /**
     * Valida si una cadena es nula devuelve cadena vacia sino devuelve su valor
     * 
     * @param taLista
     *            Lista a validar
     * @return true si la lista apunta a null o esta vacia, false en caso
     *         contrario
     */
    public static String getValorNoNull(String tsCadena) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getValorNoNull
        return tsCadena != null ? tsCadena : Constantes.lsCAD_VACIA;
    }

    /**
     * Valida si unn BigDecimal es nulo, en caso de que sea nulo devuelve 0 sino
     * devuelve su valor
     * 
     **/
    public static BigDecimal getValorNoNull(BigDecimal toNumero) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getValorNoNull
        return toNumero != null ? toNumero : BigDecimal.ZERO;
    }

    /**
     * Obtiene el valor de la fecha de u comprobante CFDI version 3.3
     * 
     * @param toCfdi33
     *            fecha java.util.Date o null en caso de no traer informacion
     * @return
     */
    public static java.util.Date getValorXMLCalendar( // DMAP Comment : Dead Code Detected - The Following Method has no reference getValorXMLCalendar
            mx.com.televisa.cofidi.cfdi33.Comprobante toCfdi33) {
        return toCfdi33.getFecha() != null ? toCfdi33.getFecha()
                .toGregorianCalendar().getTime() : null;
    }

    /**
     * Devuelve el valor del tipo de comprobante de acuerdo al identificador
     * especificado:<br/>
     * <ul>
     * <li>I = ingreso</li>
     * <li>E = egreso</li>
     * <li>T = traslado</li>
     * <li>N = Nomina (No aplica por ahora)</li>
     * <li>P = pago</li>
     * </ul>
     * 
     * @param CTipoDeComprobante
     *            Enumeracion con los tipos de CFDI 3.3
     * @return
     */
    public static String getValorTipoComprobante(
            CTipoDeComprobante toTipoComprobante) {

        String lsValor = toTipoComprobante.value();

        return getValorTipoComprobante(lsValor);
    }

    /**
     * Devuelve el valor del tipo de comprobante de acuerdo al identificador
     * especificado:<br/>
     * <ul>
     * <li>I = ingreso</li>
     * <li>E = egreso</li>
     * <li>T = traslado</li>
     * <li>N = Nomina (No aplica por ahora)</li>
     * <li>P = pago</li>
     * </ul>
     * 
     * @param tsTipoComprobante
     * @return
     */
    public static String getValorTipoComprobante(String tsTipoComprobante) {
        if (TipoComprobanteConst.lsCOMPROBANTE_INGRESO
                .equalsIgnoreCase(tsTipoComprobante)) {
            return TipoComprobanteConst.lsCOMPROBANTE_INGRESO_DESC;
        } else if (TipoComprobanteConst.lsCOMPROBANTE_EGRESO
                .equalsIgnoreCase(tsTipoComprobante)) {
            return TipoComprobanteConst.lsCOMPROBANTE_EGRESO_DESC;

        } else if (TipoComprobanteConst.lsCOMPROBANTE_TRASLADO
                .equalsIgnoreCase(tsTipoComprobante)) {
            return TipoComprobanteConst.lsCOMPROBANTE_TRASLADO_DESC;

        } else if (TipoComprobanteConst.lsCOMPROBANTE_PAGO
                .equalsIgnoreCase(tsTipoComprobante)) {
            return TipoComprobanteConst.lsCOMPROBANTE_PAGO_DESC;
        }
        return Constantes.lsCAD_VACIA;
    }

    /**
     * Convierte un archivo pasado como String a un objeto blob
     * 
     * @param lsRutaArchivo
     *            Path o ruta del archivo a convertir
     * @return La representacion del archivo en java.sql.Blob
     * @throws IOException
     * @throws SerialException
     * @throws SQLException
     */
    public static java.sql.Blob convertirBlob(String lsRutaArchivo) // DMAP Comment : Dead Code Detected - The Following Method has no reference convertirBlob
            throws IOException, SerialException, SQLException {

        File loPdfGenerado = new File(lsRutaArchivo);
        byte[] laPdfData = Files.toByteArray(loPdfGenerado);
        java.sql.Blob loBlob = new SerialBlob(laPdfData);

        return loBlob;
    }

    /**
     * Convierte un archivo pasado como File a un objeto blob
     * 
     * @param loArchivo
     *            Archivo a convertir
     * @return La representacion del archivo en java.sql.Blob
     * @throws IOException
     * @throws SerialException
     * @throws SQLException
     */
    public static java.sql.Blob convertirBlob(File loArchivo) // DMAP Comment : Dead Code Detected - The Following Method has no reference convertirBlob
            throws IOException, SerialException, SQLException {

        byte[] laPdfData = Files.toByteArray(loArchivo);
        java.sql.Blob loBlob = new SerialBlob(laPdfData);

        return loBlob;
    }

    /**
     * Devuelve el nombre del comprobante de acuerdo al tipo, regla que aplica
     * solo para la generacion del pdf generico de la version 3.3 de CFDI,
     * cadena vacia sino es valido
     * 
     * @param toTipoComprobante
     *            Tipo de comprobante (I, E, T, P)
     * @return
     */
    public static String getTipoComprobanteReporte( // DMAP Comment : Dead Code Detected - The Following Method has no reference getTipoComprobanteReporte
            CTipoDeComprobante toTipoComprobante) {

        String lsTipoComprobante = toTipoComprobante.value();

        if (TipoComprobanteConst.lsCOMPROBANTE_INGRESO
                .equalsIgnoreCase(lsTipoComprobante)) {
            return "FACTURA:";
        } else if (TipoComprobanteConst.lsCOMPROBANTE_EGRESO
                .equalsIgnoreCase(lsTipoComprobante)) {
            return "NOTA DE CREDITO:";
        } else if (TipoComprobanteConst.lsCOMPROBANTE_TRASLADO
                .equalsIgnoreCase(lsTipoComprobante)) {
            return "TRASLADO:";
        } else if (TipoComprobanteConst.lsCOMPROBANTE_PAGO
                .equalsIgnoreCase(lsTipoComprobante)) {
            return "PAGO:";

        }

        return Constantes.lsCAD_VACIA;
    }

    /**
     * Devuelve el nombre nuevo de un comprobante version 3
     * 
     * @param loCfdi
     *            Comprobante version 3
     * @param tsUUID
     *            Campo necesario para formar el nombre
     * @param lsFecDelDia
     *            Fecha del dia
     * @return
     */
    public static String getNombreNuevoComprobanteV32( // DMAP Comment : Dead Code Detected - The Following Method has no reference getNombreNuevoComprobanteV32
            mx.com.televisa.cofidi.cfdi.Comprobante loCfdi, String tsUUID,
            String lsFecDelDia) {

        // Cadena para renombrar
        /**
         * Para CFDI son attributos requeridos RFC de Emisor y Receptor Fec-Fec
         * y hora de expediciion del comprobante fiscal en la forma
         * aaaa-mm-ddThh:mm:ss NoCertificado
         * CFDI+rfcEmisor+rfcReceptor+moCertificado+ FecExpedicion+FecProcesado
         */
        StringBuilder loSBNombre = new StringBuilder();
        loSBNombre.append(loCfdi.getEmisor().getRfc()).append("_")
                .append(loCfdi.getSerie()).append("_")
                .append(loCfdi.getFolio()).append("_")
                .append(loCfdi.getReceptor().getRfc()).append("_")
                .append(tsUUID).append("_").append(Utils.getRandomString(5))
                .append("_").append(lsFecDelDia);
        String lsNomNuevo = loSBNombre.toString();
        lsNomNuevo = lsNomNuevo.replaceAll(":", "-");

        return lsNomNuevo;
    }

    /**
     * Devuelve el nombre nuevo de un comprobante version 2
     * 
     * @param loCfd
     *            Comprobante version 2
     * @param tsUUID
     *            Campo necesario para formar el nombre
     * @param lsFecDelDia
     *            Fecha del dia
     * @return
     */
    public static String getNombreNuevoComprobanteV2( // DMAP Comment : Dead Code Detected - The Following Method has no reference getNombreNuevoComprobanteV2
            mx.com.televisa.cofidi.cfd.Comprobante loCfd, String lsFecDelDia) {

        // Cadena para renombrar
        /**
         * Para CFD son attributos requeridos RFC de Emisor y Receptor Fec-Fec y
         * hora de expediciion del comprobante fiscal en la forma
         * aaaa-mm-ddThh:mm:ss Folio CFD+rfcEmisor+rfcReceptor+noCertificado+
         * FecExpedicion +FecProcesado
         */

        StringBuilder loSBNombre = new StringBuilder();
        loSBNombre.append(loCfd.getEmisor().getRfc()).append("_")
                .append(loCfd.getSerie()).append("_").append(loCfd.getFolio())
                .append("_").append(loCfd.getReceptor().getRfc()).append("_")
                .append("").append("_").append(Utils.getRandomString(5))
                .append("_").append(lsFecDelDia);
        String lsNomNuevo = loSBNombre.toString();
        lsNomNuevo = lsNomNuevo.replaceAll(":", "-");

        return lsNomNuevo;
    }

    /**
     * Devuelve el nombre nuevo de un comprobante version 2
     * 
     * @param loCfd
     *            Comprobante version 2
     * @param tsUUID
     *            Campo necesario para formar el nombre
     * @param lsFecDelDia
     *            Fecha del dia
     * @return
     */
    public static String getNombreNuevoRetenciones( // DMAP Comment : Dead Code Detected - The Following Method has no reference getNombreNuevoRetenciones
            mx.com.televisa.cofidi.retenciones.Retenciones toCRet,
            String tsUUID, String lsFecDelDia) {

        // Cadena para renombrar
        /**
         * Para CFD son attributos requeridos RFC de Emisor y Receptor Fec-Fec y
         * hora de expediciion del comprobante fiscal en la forma
         * aaaa-mm-ddThh:mm:ss Folio CFDI+rfcEmisor+rfcReceptor+moCertificado+
         * FecExpedicion+FecProcesado
         */

        StringBuilder loSBNombre = new StringBuilder();
        loSBNombre
                .append(toCRet.getEmisor().getRFCEmisor())
                .append("_")
                .append("")
                .append("_")
                .append(toCRet.getFolioInt())
                .append("_")
                .append((toCRet.getReceptor().getNacional() != null ? toCRet
                        .getReceptor().getNacional().getRFCRecep() : ""))
                .append("_").append(tsUUID).append("_")
                .append(Utils.getRandomString(5)).append("_")
                .append(lsFecDelDia);
        String lsNomNuevo = loSBNombre.toString();
        lsNomNuevo = lsNomNuevo.replaceAll(":", "-");

        return lsNomNuevo;
    }

    /**
     * Devuelve el nombre nuevo de un comprobante version 3.3
     * 
     * @param loCfdi33
     *            Comprobante version 3.3
     * @param tsUUID
     *            Campo necesario para formar el nombre
     * @param lsFecDelDia
     *            Fecha del dia
     * @return
     */
    public static String getNombreNuevoComprobanteV33( // DMAP Comment : Dead Code Detected - The Following Method has no reference getNombreNuevoComprobanteV33
            mx.com.televisa.cofidi.cfdi33.Comprobante loCfdi33, String tsUUID,
            String lsFecDelDia) {

        StringBuilder loSBNombre = new StringBuilder();
        loSBNombre.append(loCfdi33.getEmisor().getRfc()).append("_")
                .append(loCfdi33.getSerie()).append("_")
                .append(loCfdi33.getFolio()).append("_")
                .append(loCfdi33.getReceptor().getRfc()).append("_")
                // .append(obtenerUuidCfdi(loCfdi33))
                .append("_").append(Utils.getRandomString(5));
        // .append("_").append(lsFecDelDia);
        String lsNomNuevo = loSBNombre.toString();
        lsNomNuevo = lsNomNuevo.replaceAll(":", "-");

        return lsNomNuevo;
    }

    /**
     * Genera la carpeta especificada, metodo utilizado para asegurar que exista
     * el directorio '\PROCESADOS' en la carga continua
     * 
     * @param tsCarpeta
     *            Carpeta/Directorio que se desea crear en el filte system
     * @return true si se genero correctamente, false en caso contrario
     */
    public static boolean crearCarpeta(String tsCarpeta) { // DMAP Comment : Dead Code Detected - The Following Method has no reference crearCarpeta
        try {
            File loCarpetaACrear = new File(tsCarpeta);
            loCarpetaACrear.mkdirs();
        } catch (Exception e) {
            poLOGGER.error("Error al generar la carpeta: " + tsCarpeta, e);
            return false;
        }
        return true;
    }

    /**
     * Verifica que la lista de origenes contenga el origen especificado
     * 
     * @param taOrigenesActualesUsuario
     *            Lista de origenes
     * @param toOrigenSelecc
     *            Origen a verificar
     * 
     * @return true si se encuentra el origen especificado, false sino se
     *         encuentra
     */
    public static boolean isContieneOrigen( // DMAP Comment : Dead Code Detected - The Following Method has no reference isContieneOrigen
            List<XxcofidiOrigenCtTab> taOrigenesActualesUsuario,
            XxcofidiOrigenCtTab toOrigenSelecc) {
        for (XxcofidiOrigenCtTab loOrigenActual : taOrigenesActualesUsuario) {
            if (loOrigenActual.getIdOrigenPk() == toOrigenSelecc
                    .getIdOrigenPk()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Verifica y elimina los registros duplicados de la lista pasada como
     * argumento
     * 
     * @param taListaConDuplicados
     *            Lista que puede contener elementos duplicados
     * 
     * @return Lista con elementos unicos
     */
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public static List eliminarDuplicados(List taListaConDuplicados) { // DMAP Comment : Dead Code Detected - The Following Method has no reference eliminarDuplicados
        Set taListaSinDuplicados = new HashSet(taListaConDuplicados);
        return new ArrayList(taListaSinDuplicados);
    }

}
