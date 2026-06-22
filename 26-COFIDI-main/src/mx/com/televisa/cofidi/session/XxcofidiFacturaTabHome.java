 /* This application remediation was done for embedded Oracle SQL to make it compatible with PostgreSQL with Newt DMAP Version: v2026.05.0.2_v8.6.0.9 on Date: 22-Jun-2026 */
/*
 * Project: COFIDI
 * 
 * File: XxcofidiFacturaTabHome.java
 * 
 * Created on: Marzo 20, 2015 at 16:59
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.session;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import javax.faces.context.FacesContext;
import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.servlet.http.HttpServletResponse;

import mx.com.televisa.cofidi.commonbd.Bitacorabd;
import mx.com.televisa.cofidi.commonbd.Commonbd;
import mx.com.televisa.cofidi.dto.ConsultaDTO;
import mx.com.televisa.cofidi.entity.XxcofidiCfdiConceptoTab;
import mx.com.televisa.cofidi.entity.XxcofidiCfdiEmisorRecepTab;
import mx.com.televisa.cofidi.entity.XxcofidiCfdiImpuestoConTab;
import mx.com.televisa.cofidi.entity.XxcofidiCfdiPagoTab;
import mx.com.televisa.cofidi.entity.XxcofidiCfdiRelacionadoTab;
import mx.com.televisa.cofidi.entity.XxcofidiDocumentoTab;
import mx.com.televisa.cofidi.entity.XxcofidiEstadoCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiFacturaTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;
import mx.com.televisa.cofidi.entity.modelos.ModeloConsultaFactura;
import mx.com.televisa.cofidi.utilities.Constantes;
import mx.com.televisa.cofidi.utilities.Reporte;
import mx.com.televisa.cofidi.utilities.Utils;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiFacturaTab
 * 
 * @author ItWeb / Autogenerado por hbm2java
 * 
 * Implementacion de la clase Home de Seam para manejar las operaciones de
 * persistencia
 * 
 * @version 1.0.0
 * 
 * @date Marzo 20, 2015 at 16:59
 */
@Name("xxcofidiFacturaTabHome")
@Scope(ScopeType.PAGE)
public class XxcofidiFacturaTabHome extends EntityHome<XxcofidiFacturaTab> {

    // Variable autogenerada por la herramienta
    private static final long serialVersionUID = 1619427263373118274L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID

    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiDocumentoTabHome xxcofidiDocumentoTabHome;
    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiEstadoCtTabHome xxcofidiEstadoCtTabHome;

    @In(value = "#{commonbd}")
    private Commonbd poCommonbd;
    @In(value = "#{entityManager}")
    private EntityManager poEntityManager;
    @In(value = "#{usr}")
    private XxcofidiUsuarioTab poUsuarioSession;
    @In(value = "#{paOrigenUsr}")
    private List<String> paOrigenUsr;

    private ConsultaDTO poDto = new ConsultaDTO();
    private ModeloConsultaFactura poModeloConsFact = null;
    private List<XxcofidiFacturaTab> paFacturasSelecc = new ArrayList<XxcofidiFacturaTab>(
            0);
    private List<XxcofidiCfdiRelacionadoTab> paDocRelFac = null;

    // Metodo autogenerado por la herramienta
    public void setXxcofidiFacturaTabIdFacturaPk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiFacturaTabIdFacturaPk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiFacturaTabIdFacturaPk() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getXxcofidiFacturaTabIdFacturaPk
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiFacturaTab createInstance() { // DMAP Comment : Dead Code Detected - The Following Method has no reference createInstance
        XxcofidiFacturaTab xxcofidiFacturaTab = new XxcofidiFacturaTab();
        return xxcofidiFacturaTab;
    }

    // Metodo autogenerado por la herramienta
    public void load() { // DMAP Comment : Dead Code Detected - The Following Method has no reference load
        if (isIdDefined()) {
            wire();
        }
    }

    // Metodo autogenerado por la herramienta
    public void wire() {
        getInstance();
        XxcofidiDocumentoTab xxcofidiDocumentoTabByIdDocumentoXmlFk = xxcofidiDocumentoTabHome
                .getDefinedInstance();
        if (xxcofidiDocumentoTabByIdDocumentoXmlFk != null) {
            getInstance().setXxcofidiDocumentoTabByIdDocumentoXmlFk(
                    xxcofidiDocumentoTabByIdDocumentoXmlFk);
        }
        XxcofidiEstadoCtTab xxcofidiEstadoCtTab = xxcofidiEstadoCtTabHome
                .getDefinedInstance();
        if (xxcofidiEstadoCtTab != null) {
            getInstance().setXxcofidiEstadoCtTab(xxcofidiEstadoCtTab);
        }
        XxcofidiDocumentoTab xxcofidiDocumentoTabByIdDocumentoPdfFk = xxcofidiDocumentoTabHome
                .getDefinedInstance();
        if (xxcofidiDocumentoTabByIdDocumentoPdfFk != null) {
            getInstance().setXxcofidiDocumentoTabByIdDocumentoPdfFk(
                    xxcofidiDocumentoTabByIdDocumentoPdfFk);
        }
    }

    // Metodo autogenerado por la herramienta
    public boolean isWired() { // DMAP Comment : Dead Code Detected - The Following Method has no reference isWired
        if (getInstance().getXxcofidiEstadoCtTab() == null)
            return false;
        return true;
    }

    // Metodo autogenerado por la herramienta
    public XxcofidiFacturaTab getDefinedInstance() {
        return isIdDefined() ? getInstance() : null;
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected void initDefaultMessages() { // DMAP Comment : Dead Code Detected - The Following Method has no reference initDefaultMessages
        Expressions loExpressions = new Expressions();
        if (this.getCreatedMessage() == null) {
            this.setCreatedMessage(loExpressions
                    .createValueExpression(Constantes.lsCAD_VACIA));
        }
        if (this.getUpdatedMessage() == null) {
            this.setUpdatedMessage(loExpressions
                    .createValueExpression(Constantes.lsCAD_VACIA));
        }
        if (this.getDeletedMessage() == null)
            this.setDeletedMessage(loExpressions
                    .createValueExpression(Constantes.lsCAD_VACIA));
    }

    // Metodo autogenerado por la herramienta
    @Override
    public EntityManager getPersistenceContext() {
        if (!super.getPersistenceContext().isOpen()) {
            super.setPersistenceContext(null);
        }
        return super.getPersistenceContext();
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiCfdiPagoTab> getXxcofidiCfdiPagoTabs() {
        return getInstance() == null ? null
                : new ArrayList<XxcofidiCfdiPagoTab>(getInstance()
                        .getXxcofidiCfdiPagoTabs());
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiCfdiEmisorRecepTab> getXxcofidiCfdiEmisorRecepTabs() {
        return getInstance() == null ? null
                : new ArrayList<XxcofidiCfdiEmisorRecepTab>(getInstance()
                        .getXxcofidiCfdiEmisorRecepTabs());
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiCfdiConceptoTab> getXxcofidiCfdiConceptoTabs() {
        return getInstance() == null ? null
                : new ArrayList<XxcofidiCfdiConceptoTab>(getInstance()
                        .getXxcofidiCfdiConceptoTabs());
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiCfdiImpuestoConTab> getXxcofidiCfdiImpuestoConTabs() {
        return getInstance() == null ? null
                : new ArrayList<XxcofidiCfdiImpuestoConTab>(getInstance()
                        .getXxcofidiCfdiImpuestoConTabs());
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiCfdiRelacionadoTab> getXxcofidiCfdiRelacionadoTabs() {
        return getInstance() == null ? null
                : new ArrayList<XxcofidiCfdiRelacionadoTab>(getInstance()
                        .getXxcofidiCfdiRelacionadoTabs());
    }

    /***
     * Metodo getter del objeto ConsultaDTO
     * 
     * @return ConsultaDTO
     */
    public ConsultaDTO getDto() {
        return poDto;
    }

    /***
     * Metodo getter del objeto ModeloConsultaFactura
     * 
     * @return ModeloConsultaFactura
     */
    public ModeloConsultaFactura getModeloConsFact() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getModeloConsFact
        return poModeloConsFact;
    }

    /***
     * Metodo getter de la lista de objetos XxcofidiFacturaTab
     * 
     * @return List<XxcofidiFacturaTab>
     */
    public List<XxcofidiFacturaTab> getFacturasSelecc() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getFacturasSelecc
        return paFacturasSelecc;
    }

    /***
     * Metodo setter de la lista de objetos XxcofidiFacturaTab
     * 
     */
    public void setFacturasSelecc(List<XxcofidiFacturaTab> facturasSelecc) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setFacturasSelecc
        this.paFacturasSelecc = facturasSelecc;
    }

    /***
     * Metodo getter de la lista de objetos paDocRelFac
     * 
     * @return List<DocRelFacDTO>
     */
    public List<XxcofidiCfdiRelacionadoTab> getDocRelFac() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getDocRelFac
        if (paDocRelFac == null && getInstance().getIdFacturaPk() != null
                && getInstance().getIdFacturaPk().longValue() > 0) {
            // XXX, ROS, Verificar que se traiga la informacion correcta y
            // completa
            paDocRelFac = poCommonbd.seleccionarCFDIRelByFactura(getInstance());
        }
        return paDocRelFac;
    }

    /***
     * Metodo setter de la lista de objetos paDocRelFac
     * 
     */
    public void setDocRelFac(List<XxcofidiCfdiRelacionadoTab> paDocRelFac) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setDocRelFac
        this.paDocRelFac = paDocRelFac;
    }

    public void colocaInstancia(XxcofidiFacturaTab toFactura) { // DMAP Comment : Dead Code Detected - The Following Method has no reference colocaInstancia
        info("colocaInstancia(): " + toFactura);
        setInstance(toFactura);
    }

    @SuppressWarnings("unchecked")
    /**
     * Genera la lista de facturas que seran mostradas en pantalla
     * 
     * @param tsHqlQuery Consulta HQL formada con los filtros capturados
     *  
     * @param tbFiltrarFechas Indica si se agregaron o no las fechas a la 
     * consulta
     * 
     * @return
     */
    public List<XxcofidiFacturaTab> getListaFacturas(String tsHqlQuery,
            boolean tbFiltrarFechas) {
        try {
/**
DMAP TAG: Query converted but found same: Identifier98
DMAP ConvertedQuery - select count(distinct f)  /*tsHqlQuery*/DMAP_VAR
**/

/**
DMAP TAG: Query converted but found same: Identifier97
DMAP ConvertedQuery - select count(distinct f)  /*tsHqlQuery*/DMAP_VAR
**/

            Query loQryCount = poEntityManager
                    .createQuery("select count(distinct f) " + tsHqlQuery);

            if (tbFiltrarFechas) {
                loQryCount.setParameter(1, poDto.getFechaInicial());
                loQryCount.setParameter(2, poDto.getFechaFinal());
            }
            poDto.setTotalRegistros(((Long) loQryCount.getSingleResult()));
        } catch (Exception e) {
            error("Error al lanzar el count()", e);
        }
        info("dto.getTotalRegistros(): " + poDto.getTotalRegistros());

        // Inicio, Calculo de las paginas
        poDto.getPaginasGeneradas().clear();
        List<XxcofidiFacturaTab> laFacturas = new ArrayList<XxcofidiFacturaTab>(
                0);
        if (poDto.getTotalRegistros() > 0) {
            info("dto.getPaginaActual(): " + poDto.getPaginaActual());
            if (poDto.getPaginaActual() == null) {
                poDto.setPaginaActual(1);
            }

            int liNumeroPaginas = (int) (poDto.getTotalRegistros() / poDto
                    .getRegistrosPorPagina());
            if ((poDto.getTotalRegistros() % poDto.getRegistrosPorPagina()) != 0) {
                liNumeroPaginas++;
            }

            for (int liPagina = 0; liPagina < liNumeroPaginas; liPagina++) {
                poDto.getPaginasGeneradas().add(liPagina + 1);
            }
            if (poDto.getPaginaActual() > liNumeroPaginas) {
                poDto.setPaginaActual(liNumeroPaginas);
            }

/**
DMAP TAG: Query converted but found same: Identifier96
DMAP ConvertedQuery - select distinct (f)  /*tsHqlQuery*/DMAP_VAR
**/

/**
DMAP TAG: Query converted but found same: Identifier95
DMAP ConvertedQuery - select distinct (f)  /*tsHqlQuery*/DMAP_VAR
**/

            Query loQryConsulta = poEntityManager
                    .createQuery("select distinct (f) " + tsHqlQuery);

            if (tbFiltrarFechas) {
                loQryConsulta.setParameter(1, poDto.getFechaInicial());
                loQryConsulta.setParameter(2, poDto.getFechaFinal());
            }

            if (poDto.getPaginaActual() == 1) {
                laFacturas = loQryConsulta.setMaxResults(
                        poDto.getRegistrosPorPagina()).getResultList();
            } else {
                poDto.setPaginaActual(poDto.getPaginaActual() - 1);

                laFacturas = loQryConsulta
                        .setFirstResult(
                                poDto.getPaginaActual()
                                        * poDto.getRegistrosPorPagina())
                        .setMaxResults(poDto.getRegistrosPorPagina())
                        .getResultList();

                poDto.setPaginaActual(poDto.getPaginaActual() + 1);
            }

            info("Facturas Encontradas: " + laFacturas.size());

        } // Fin, Calculo de las paginas

        return laFacturas;
    }

    /**
     * Realiza la búsqueda de facturas
     * 
     * @return
     */
    public String buscarFacturas() {
        info("Realizando busqueda de facturas");
        // Tambien se valida en Front-end, no deja llegar aqui(doble validación)
        if (Utils.isNullOrEmpty(paOrigenUsr)) {
            Utils.agregarMsgError("¡Su perfil aun no tiene empresas asignadas!");
            return Constantes.lsCAD_VACIA;
        }

        Object laHqlQuery[] = getConsultaFacturas();

        poModeloConsFact = new ModeloConsultaFactura(getListaFacturas(
                Constantes.lsCAD_VACIA + laHqlQuery[1],
                Boolean.valueOf(Constantes.lsCAD_VACIA + laHqlQuery[0])));

        paFacturasSelecc = new ArrayList<XxcofidiFacturaTab>();

        return Constantes.lsCAD_VACIA;
    }

    /**
     * Elimina la factura especificada (modifica el estado a baja)
     * 
     * @param toFactura
     *            Factura que se desea eliminar
     * 
     * @return
     */
    public String eliminarFactura(XxcofidiFacturaTab toFactura) { // DMAP Comment : Dead Code Detected - The Following Method has no reference eliminarFactura

        info("eliminarFactura: " + toFactura.getFolio());

        toFactura.setXxcofidiEstadoCtTab(Constantes.loSTS_BAJA_OBJ);

        try {
            poEntityManager.merge(toFactura);
            poEntityManager.flush();

            Utils.agregarMsgInfo("Registro eliminado correctamente");

            // Insertar evento en bitacora
            Bitacorabd loBitacora = new Bitacorabd();
            loBitacora.insertarEventoBitacora(
                    Constantes.lsEVENTO_ELIMINAR_FACTURA, poUsuarioSession,
                    poEntityManager);

        } catch (Exception e) {
            error("Error al eliminar la factura", e);
        }

        buscarFacturas();

        return Constantes.lsCAD_VACIA;
    }

    /**
     * Elimina las facturas seleccionadas en pantalla (modifica su estado a
     * baja)
     * 
     * @return
     */
    public String eliminarFacturas() { // DMAP Comment : Dead Code Detected - The Following Method has no reference eliminarFacturas

        if (paFacturasSelecc == null || paFacturasSelecc.isEmpty()) {
            Utils.agregarMsgWarn("Necesita seleccionar al menos un registro "
                    + "para poder eliminar");
            return Constantes.lsCAD_VACIA;
        }

        info("eliminarFacturas: " + paFacturasSelecc.size());

        try {
            for (XxcofidiFacturaTab loFactura : paFacturasSelecc) {
                loFactura.setXxcofidiEstadoCtTab(Constantes.loSTS_BAJA_OBJ);
                poEntityManager.merge(loFactura);
                poEntityManager.flush();
            }
            Utils.agregarMsgInfo("Se han eliminado " + paFacturasSelecc.size()
                    + " registros correctamente");
            paFacturasSelecc = new ArrayList<XxcofidiFacturaTab>();

            // Insertar evento en bitacora
            Bitacorabd loBitacora = new Bitacorabd();
            loBitacora.insertarEventoBitacora(
                    Constantes.lsEVENTO_ELIMINAR_MULTIPLES_FACTURAS,
                    poUsuarioSession, poEntityManager);

        } catch (Exception e) {
            error("Error al eliminar multiples facturas", e);
        }

        buscarFacturas();

        return Constantes.lsCAD_VACIA;
    }

    /**
     * Descarga de un documento relacionado a la factura seleccionada
     * 
     * @param toIdDocumento
     *            Identificador del documento que se desea descargar
     * 
     * @return
     */
    public String descargarDocumento(BigDecimal toIdDocumento) { // DMAP Comment : Dead Code Detected - The Following Method has no reference descargarDocumento

        info("descargarDocumento, toIdDocumento: " + toIdDocumento);

        XxcofidiDocumentoTab loDocumento = poCommonbd
                .seleccionarDocById(toIdDocumento);

        if (loDocumento == null || loDocumento.getArchivo() == null) {
            Utils.agregarMsgError("Error en el documento, se encuentra "
                    + "vacio o no tiene un formato válido");
        } else {
            lanzarDocumento(Utils.getBlobAsBytes(loDocumento),
                    loDocumento.getTipoArchivo(), loDocumento.getNomArchivo());

            // INSERTAR EN BITACORA
            Bitacorabd loBitacora = new Bitacorabd();
            loBitacora.insertarEventoBitacora(
                    Constantes.lsEVENTO_DESCARGAR_FACTURA, poUsuarioSession,
                    poEntityManager);
        }

        return Constantes.lsCAD_VACIA;
    }

    /**
     * Envia a pantalla un documento especificado
     * 
     * @param taDocBytes
     *            El documento en formato arreglo de bytes
     * @param tsTipo
     *            El tipo de archivo a enviar (extension)
     * @param tsNombre
     *            El nombre con el que sera lanzado el archivo
     * @return
     */
    private String lanzarDocumento(byte[] taDocBytes, String tsTipo,
            String tsNombre) {

        info("Descargando documento: " + tsNombre);

        FacesContext loContexto = null;
        OutputStream loOuputStream = null;
        try {
            loContexto = FacesContext.getCurrentInstance();
            HttpServletResponse loResponse = (HttpServletResponse) loContexto
                    .getExternalContext().getResponse();

            loOuputStream = loResponse.getOutputStream();

            // Para reporte en PDF
            if ("pdf".contains(tsTipo)) {
                loResponse.setContentType("application/pdf");
                loResponse.setHeader("Content-Disposition",
                        "attachment; filename=" + tsNombre + ".pdf");
            } else if ("xml".contains(tsTipo)) {
                // Para formato XML
                loResponse.setContentType("text/xml");
                loResponse.setHeader("Content-Disposition",
                        "attachment; filename=" + tsNombre + ".xml");
            } else if ("zip".contains(tsTipo)) {
                // Para formato ZIP
                loResponse.setContentType("application/zip");
                loResponse.setHeader("Content-Disposition",
                        "attachment; filename=" + tsNombre + ".zip");
            }

            loOuputStream.write(taDocBytes);

            loOuputStream.flush();
            loContexto.responseComplete();

            info("Ok, Descarga documento: " + tsNombre);

            return Constantes.lsCAD_VACIA;
        } catch (IOException e) {
            error("Error al Descargar documento: ", e);
            Utils.agregarMsgError("Error al Descargar documento");
        } catch (Throwable e) {
            error("Error desconocido al Descargar documento: ", e);
            Utils.agregarMsgError("Error desconocido al Descargar documento");
        } finally {
            Utils.cerrarRecurso(loOuputStream);
        }
        return Constantes.lsCAD_VACIA;
    }

    /**
     * Descargar varios documentos segun las opciones seleccionadas en pantalla
     * 
     * @param tbIsPDF
     *            Indica si es en formato pdf (true) o xml (false)
     * @return
     */
    public String descargarDocumentos(boolean tbIsPDF) { // DMAP Comment : Dead Code Detected - The Following Method has no reference descargarDocumentos

        try {
            info("FormatoExportacion: " + poDto.getFormatoExportacion());
            info("tbIsPDF: " + tbIsPDF);

            if (paFacturasSelecc == null || paFacturasSelecc.isEmpty()) {
                Utils.agregarMsgWarn("Necesita seleccionar al menos un "
                        + "registro para poder realizar la descarga");
                return Constantes.lsCAD_VACIA;
            }

            byte[] laArchivoBytes = null;
            List<BigDecimal> laIdDoc = new LinkedList<BigDecimal>();

            if (tbIsPDF) {
                // unificar PDF's
                for (XxcofidiFacturaTab loFactura : paFacturasSelecc) {
                    if (loFactura.getXxcofidiDocumentoTabByIdDocumentoPdfFk() != null
                            && loFactura
                                    .getXxcofidiDocumentoTabByIdDocumentoPdfFk()
                                    .getIdDocumentoPk() != null) {
                        laIdDoc.add(loFactura
                                .getXxcofidiDocumentoTabByIdDocumentoPdfFk()
                                .getIdDocumentoPk());
                    }
                }
            } else {
                // unificar XML's
                for (XxcofidiFacturaTab loFactura : paFacturasSelecc) {
                    if (loFactura.getXxcofidiDocumentoTabByIdDocumentoXmlFk() != null
                            && loFactura
                                    .getXxcofidiDocumentoTabByIdDocumentoXmlFk()
                                    .getIdDocumentoPk() != null) {
                        laIdDoc.add(loFactura
                                .getXxcofidiDocumentoTabByIdDocumentoXmlFk()
                                .getIdDocumentoPk());
                    }
                }
            }

            if (laIdDoc.isEmpty()) {
                Utils.agregarMsgWarn("No se pudo generar el documento "
                        + "solicitado, \nFavor de validar que se encuentren "
                        + "disponibles los archivos seleccionados");
            } else {
                List<XxcofidiDocumentoTab> laDocs = poCommonbd
                        .seleccionarDocsFact(laIdDoc, tbIsPDF);

                String lsTipoArchivo = null;
                String lsNombreArchivo = null;
                if (poDto.getFormatoExportacion() == 0) {
                    // formato ZIP
                    lsTipoArchivo = "zip";
                    lsNombreArchivo = "facturasZip";

                    laArchivoBytes = Utils.unirZip(laDocs);

                } else {
                    // formato archivo unificado
                    if (tbIsPDF) {
                        // unificar PDF's
                        lsTipoArchivo = "pdf";
                        lsNombreArchivo = "facturasPdf";

                        laArchivoBytes = Utils.unirPdf(laDocs);

                    } else {
                        // unificar XML's
                        lsTipoArchivo = "xml";
                        lsNombreArchivo = "facturasXml";

                        laArchivoBytes = Utils.unirXml(laDocs);

                    }
                }

                if (laArchivoBytes != null) {
                    lanzarDocumento(laArchivoBytes, lsTipoArchivo,
                            lsNombreArchivo);

                    // INSERTAR A BITACORA
                    Bitacorabd loBitacora = new Bitacorabd();
                    loBitacora.insertarEventoBitacora(
                            Constantes.lsEVENTO_DESCARGAR_MULTIPLES_FACTURAS,
                            poUsuarioSession, poEntityManager);

                }
            }
        } catch (Throwable e) {
            error("Error desconocido al Descargar documento: ", e);
            Utils.agregarMsgError("Error desconocido al Descargar documento");
        }
        return Constantes.lsCAD_VACIA;
    }

    /**
     * Metodo que se encarga de formar la consulta HQL para la consulta de
     * facturas y para el reporte
     * 
     * @return Arreglo de objetos, con la consulta hql y una bandera para
     *         indicar si se filtran o no las fechas
     */
    private Object[] getConsultaFacturas() {

        Object[] laRes = { Boolean.FALSE, null };
        StringBuilder loSbQry = new StringBuilder(
                "FROM XxcofidiUsuOriEmpTab uoe, XxcofidiEmpOriSerTab eos,");
        loSbQry.append(" XxcofidiFacturaTab f, XxcofidiOrigenCtTab o ");
        loSbQry.append("WHERE f.xxcofidiEstadoCtTab=1 AND f.origen='");
        loSbQry.append(getDto().getOrigen());
        loSbQry.append("' AND uoe.xxcofidiUsuarioTab=");
        loSbQry.append(poUsuarioSession.getIdUsuarioPk());
        loSbQry.append(" AND eos.xxcofidiOrigenCtTab=uoe.xxcofidiOrigenCtTab");

        // Para diferenciar el origen de tipo Emisor/Receptor
        // Se elimina esta restriccion porque al ser N origenes ya no aplica
//        if (getDto().getOrigenSeleccion().getTipo()) {
//            // Para emisor, se filtra el rfc del emisor
//            loSbQry.append(" and uoe.xxcofidiEmpresaCtTab.rfc=f.rfcEmisor");
//        } else {
//            // Para receptor, se filtra el rfc del receptor
//            loSbQry.append(" and uoe.xxcofidiEmpresaCtTab.rfc=f.rfcReceptor");
//        }
        if (!Utils.isNullOrEmpty(poDto.getNombreEmisor())) {
            // filtrar el nombre del emisor
            loSbQry.append(" and upper(f.nomEmisor) like '%");
            loSbQry.append(Utils.formatearCadena(poDto.getNombreEmisor()));
            loSbQry.append("%'");
        }
        if (!Utils.isNullOrEmpty(poDto.getRfcEmisor())) {
            // filtrar el rfc del emisor
            loSbQry.append(" and upper(f.rfcEmisor) like '");
            loSbQry.append(Utils.formatearCadena(poDto.getRfcEmisor()));
            loSbQry.append("%'");
        }

        if (!Utils.isNullOrEmpty(poDto.getNombreReceptor())) {
            // filtrar el nombre del receptor
            loSbQry.append(" and upper(f.nomReceptor) like '%");
            loSbQry.append(Utils.formatearCadena(poDto.getNombreReceptor()));
            loSbQry.append("%'");
        }
        if (!Utils.isNullOrEmpty(poDto.getRfcReceptor())) {
            // filtrar el rfc del receptor
            loSbQry.append(" and upper(f.rfcReceptor) like '");
            loSbQry.append(Utils.formatearCadena(poDto.getRfcReceptor()));
            loSbQry.append("%'");
        }

        if (!Utils.isNullOrEmpty(poDto.getClienteTrans())) {
            // filtrar el cliente transaccional (código interno del cliente)
            loSbQry.append(" and upper(f.clienteTransaccional) like '");
            loSbQry.append(Utils.formatearCadena(poDto.getClienteTrans()));
            loSbQry.append("%'");
        }

        if (!Utils.isNullOrEmpty(poDto.getUuid())) {
            // filtrar el uuid (folio fiscal del SAT)
            loSbQry.append(" and upper(f.uuid) like '");
            loSbQry.append(Utils.formatearCadena(poDto.getUuid()));
            loSbQry.append("%'");
        }

        if (!Utils.isNullOrEmpty(poDto.getSerie())) {
            // filtrar el numero de serie
            loSbQry.append(" and upper(f.serie) like '");
            loSbQry.append(Utils.formatearCadena(poDto.getSerie()));
            loSbQry.append("%'");
        }

        // Para folio Alfanumerico
        if (getDto().getOrigenSeleccion() != null
                && !getDto().getOrigenSeleccion().isFolioNumerico()
                && !Utils.isNullOrEmpty(poDto.getFolio())) {
            // Filtrar el folio alfanumerico
            loSbQry.append(" and upper(f.folioAlfanumerico) like '%");
            loSbQry.append(Utils.formatearCadena(poDto.getFolio()));
            loSbQry.append("%'");
        }

        // Para folio Numerico
        if (getDto().getOrigenSeleccion() != null
                && getDto().getOrigenSeleccion().isFolioNumerico()) {
            boolean lbFolioInicial = false;
            boolean lbFolioFinal = false;
            if (!Utils.isNullOrEmpty(poDto.getFolioInicial())) {
                lbFolioInicial = Utils.isNumeroValido(poDto.getFolioInicial());
                if (!lbFolioInicial) {
                    Utils.agregarMensaje("El valor debe ser un número entero",
                            Utils.liERROR, "txtFolioInicial");
                }
            }
            if (!Utils.isNullOrEmpty(poDto.getFolioFinal())) {
                lbFolioFinal = Utils.isNumeroValido(poDto.getFolioFinal());
                if (!lbFolioFinal) {
                    Utils.agregarMensaje("El valor debe ser un número entero",
                            Utils.liERROR, "txtFolioFinal");
                }
            }

            if (lbFolioInicial && lbFolioFinal) {
                if (Long.parseLong(poDto.getFolioInicial()) <= Long
                        .parseLong(poDto.getFolioFinal())
                        && Long.parseLong(poDto.getFolioFinal()) > 0) {
                    // filtrar el rango de folios
                    loSbQry.append(" and f.folio between ");
                    loSbQry.append(poDto.getFolioInicial());
                    loSbQry.append(" and ");
                    loSbQry.append(poDto.getFolioFinal());
                } else {
                    if (Long.parseLong(poDto.getFolioInicial()) > 0
                            && Long.parseLong(poDto.getFolioFinal()) > 0) {
                        Utils.agregarMensaje(
                                "El rango de folios no es válido, el Folio Final"
                                        + " debe ser mayor al Folio Inicial",
                                Utils.liWARN, "txtFolioInicial");
                    }
                }
            }
        }

        if (poDto.getFechaInicial() != null && poDto.getFechaFinal() != null) {
            if (poDto.getFechaInicial().before(poDto.getFechaFinal())
                    || poDto.getFechaInicial().equals(poDto.getFechaFinal())) {
                // filtrar el rango de fechas de timbrado
                loSbQry.append(" and f.fecTimbrado between ?1 and ?2");
                Utils.castearFechasBetween(poDto);
                laRes[0] = true;
            } else {
                Utils.agregarMensaje(
                        "El rango de fechas no es válido, la Fecha Final debe"
                                + " ser mayor a la Fecha Inicial",
                        Utils.liWARN, "fechaInicial");

            }
        }

        loSbQry.append(" order by f.folio");
        laRes[1] = loSbQry.toString();
        return laRes;
    }

    @SuppressWarnings("unchecked")
    /**
     * Metodo encargado de lanzar a la pantalla el reporte de facturas
     * 
     * @return
     */
    public String lanzarReporteFacturas() { // DMAP Comment : Dead Code Detected - The Following Method has no reference lanzarReporteFacturas

        List<XxcofidiFacturaTab> laFacturas = new ArrayList<XxcofidiFacturaTab>(
                0);

        Object[] laHqlQuery = getConsultaFacturas();

/**
DMAP TAG: Query converted: Identifier94
DMAP ConvertedQuery - select distinct (f) 
**/

/**
DMAP TAG: Query converted: Identifier93
DMAP ConvertedQuery - select distinct (f) 
**/

        Query loQryCount = poEntityManager.createQuery("select distinct (f) "
                + laHqlQuery[1]);

        if (laHqlQuery[0].equals(Boolean.TRUE)) {
            loQryCount.setParameter(1, poDto.getFechaInicial());
            loQryCount.setParameter(2, poDto.getFechaFinal());
        }
        laFacturas = loQryCount.getResultList();
        Reporte loReporte = new Reporte();
        loReporte.generarReporteFacturas(laFacturas);

        return Constantes.lsCAD_VACIA;
    }

    /**
     * Setea el origen por defecto, en el caso de que solo tenga uno asignado
     * 
     * @return
     */
    public String colocarOrigenDefecto() { // DMAP Comment : Dead Code Detected - The Following Method has no reference colocarOrigenDefecto
        // Se setea la descripcion
        getDto().setOrigen(paOrigenUsr.get(0));

        // Se realiza la busqueda del objeto por medio de su descripcion
        getDto().setOrigenSeleccion(
                poCommonbd.seleccionarOrigenByOrigen(getDto().getOrigen()));

        return Constantes.lsCAD_VACIA;
    }

    /**
     * Realiza la descarga del documento seleccionado
     * 
     */
    public String descargarDocumentoRelacionado( // DMAP Comment : Dead Code Detected - The Following Method has no reference descargarDocumentoRelacionado
            XxcofidiCfdiRelacionadoTab toDocRel) {
        info("descargarDocumentoRelacionado(): " + toDocRel);

        Utils.agregarMsgInfo("Aqui se debe descargar el documento: "
                + toDocRel.getUuid());

        List<XxcofidiFacturaTab> laFacturasUuid = poCommonbd
                .seleccionarFacturaByUUID(toDocRel.getUuid());

        info("descargarDocumentoRelacionado(): " + laFacturasUuid.size());

        List<XxcofidiDocumentoTab> laDocumentos;
        laDocumentos = new ArrayList<XxcofidiDocumentoTab>();
        for (XxcofidiFacturaTab loFactura : laFacturasUuid) {
            if (loFactura.getXxcofidiDocumentoTabByIdDocumentoPdfFk() != null
                    && loFactura.getXxcofidiDocumentoTabByIdDocumentoPdfFk()
                            .getIdDocumentoPk() != null) {
                laDocumentos.add(loFactura
                        .getXxcofidiDocumentoTabByIdDocumentoPdfFk());
            }
            if (loFactura.getXxcofidiDocumentoTabByIdDocumentoXmlFk() != null
                    && loFactura.getXxcofidiDocumentoTabByIdDocumentoXmlFk()
                            .getIdDocumentoPk() != null) {
                laDocumentos.add(loFactura
                        .getXxcofidiDocumentoTabByIdDocumentoXmlFk());
            }
        }

        if (laDocumentos.isEmpty()) {
            Utils.agregarMsgInfo("No se Encontraron documentos cargados para el UUID: '"
                    + toDocRel.getUuid() + "'");
            return Constantes.lsCAD_VACIA;
        }

        return lanzarDocumento(Utils.unirZip(laDocumentos), "zip",
                "DocumentosRelacionados");
    }

}
