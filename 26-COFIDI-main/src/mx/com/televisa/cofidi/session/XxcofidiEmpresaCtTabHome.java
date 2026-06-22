/*
 * Project: COFIDI
 * 
 * File: XxcofidiEmpresaCtTabHome.java
 * 
 * Created on: Marzo 20, 2015 at 16:59
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.session;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import mx.com.televisa.cofidi.commonbd.Commonbd;
import mx.com.televisa.cofidi.entity.XxcofidiEmpOriSerTab;
import mx.com.televisa.cofidi.entity.XxcofidiEmpresaCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiEmpresaSerieUsuTab;
import mx.com.televisa.cofidi.entity.XxcofidiEstadoCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiOrigenCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiSerieCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiSeriesEmpresaTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuOriEmpTab;
import mx.com.televisa.cofidi.entity.modelos.ModeloConsultaOrigen;
import mx.com.televisa.cofidi.entity.modelos.ModeloConsultaSerie;
import mx.com.televisa.cofidi.entity.modelos.ModeloEmpresa;
import mx.com.televisa.cofidi.utilities.Constantes;
import mx.com.televisa.cofidi.utilities.Utils;

import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiEmpresaCtTab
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
@Name("xxcofidiEmpresaCtTabHome")
public class XxcofidiEmpresaCtTabHome extends EntityHome<XxcofidiEmpresaCtTab> {

    // Variable autogenerada por la herramienta
    private static final long         serialVersionUID = 7660150702624703124L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID

    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiEstadoCtTabHome           xxcofidiEstadoCtTabHome;

    @In(value = "#{commonbd}")
    Commonbd                          commonbd;
    @In(value = "#{entityManager}")
    private EntityManager             poEntityManager;

    private ModeloEmpresa             poModeloEmpresa  = null;
    private ModeloConsultaSerie       poModeloSerie    = null;
    private ModeloConsultaOrigen      poModeloOrigen   = null;
    private String                    psRfc;
    private int                       piTipoEmpresa;
    private List<XxcofidiOrigenCtTab> paOrigenesSelecc = new ArrayList<XxcofidiOrigenCtTab>(
                                                               0);
    private List<XxcofidiSerieCtTab>  paSeriesSelecc   = new ArrayList<XxcofidiSerieCtTab>(
                                                               0);

    // Metodo autogenerado por la herramienta
    public void setXxcofidiEmpresaCtTabIdEmpresaPk(BigDecimal id) {
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiEmpresaCtTabIdEmpresaPk() {
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiEmpresaCtTab createInstance() {
        XxcofidiEmpresaCtTab xxcofidiEmpresaCtTab = new XxcofidiEmpresaCtTab();
        return xxcofidiEmpresaCtTab;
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
        XxcofidiEstadoCtTab xxcofidiEstadoCtTab = xxcofidiEstadoCtTabHome
                .getDefinedInstance();
        if (xxcofidiEstadoCtTab != null) {
            getInstance().setXxcofidiEstadoCtTab(xxcofidiEstadoCtTab);
        }
    }

    // Metodo autogenerado por la herramienta
    public boolean isWired() { // DMAP Comment : Dead Code Detected - The Following Method has no reference isWired
        if (getInstance().getXxcofidiEstadoCtTab() == null)
            return false;
        return true;
    }

    // Metodo autogenerado por la herramienta
    public XxcofidiEmpresaCtTab getDefinedInstance() {
        return isIdDefined() ? getInstance() : null;
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiSeriesEmpresaTab> getXxcofidiSeriesEmpresaTabs() {
        return getInstance() == null ?
                null : new ArrayList<XxcofidiSeriesEmpresaTab>(getInstance()
                        .getXxcofidiSeriesEmpresaTabs());
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiUsuOriEmpTab> getXxcofidiUsuOriEmpTabs() {
        return getInstance() == null ?
                null : new ArrayList<XxcofidiUsuOriEmpTab>(getInstance()
                        .getXxcofidiUsuOriEmpTabs());
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiEmpOriSerTab> getXxcofidiEmpOriSerTabs() {
        return getInstance() == null ?
                null : new ArrayList<XxcofidiEmpOriSerTab>(getInstance()
                        .getXxcofidiEmpOriSerTabs());
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiEmpresaSerieUsuTab> getXxcofidiEmpresaSerieUsuTabs() {
        return getInstance() == null ?
                null : new ArrayList<XxcofidiEmpresaSerieUsuTab>(getInstance()
                        .getXxcofidiEmpresaSerieUsuTabs());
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

    /***
     * Metodo getter del objeto rfc
     * 
     * @return
     *         String
     */
    public String getRfc() {
        return psRfc;
    }

    /***
     * Metodo setter del objeto rfc
     * 
     * @param rfc
     */
    public void setRfc(String rfc) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setRfc
        this.psRfc = rfc;
    }

    /***
     * Metodo getter del objeto tipoEmpresa
     * 
     * @return
     *         int
     */
    public int getTipoEmpresa() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getTipoEmpresa
        return piTipoEmpresa;
    }

    /***
     * Metodo setter del objeto tipoEmpresa
     * 
     * @param tipoEmpresa
     */
    public void setTipoEmpresa(int tipoEmpresa) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setTipoEmpresa
        this.piTipoEmpresa = tipoEmpresa;
    }

    /***
     * Metodo getter de la lista de objetos XxcofidiEmpresaCtTab
     * 
     * @return
     *         List<XxcofidiEmpresaCtTab>
     */
    public List<XxcofidiOrigenCtTab> getOrigenesSelecc() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getOrigenesSelecc
        return paOrigenesSelecc;
    }

    /***
     * Metodo setter de la lista de objetos XxcofidiOrigenCtTab
     * 
     * @param origenesSelecc
     */
    public void setOrigenesSelecc(List<XxcofidiOrigenCtTab> origenesSelecc) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setOrigenesSelecc
        this.paOrigenesSelecc = origenesSelecc;
    }

    /***
     * Metodo getter de la lista de objetos XxcofidiSerieCtTab
     * 
     * @return
     *         List<XxcofidiSerieCtTab>
     */
    public List<XxcofidiSerieCtTab> getSeriesSelecc() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getSeriesSelecc
        return paSeriesSelecc;
    }

    /***
     * Metodo setter de la lista de objetos XxcofidiSerieCtTab
     * 
     * @param seriesSelecc
     */
    public void setSeriesSelecc(List<XxcofidiSerieCtTab> seriesSelecc) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setSeriesSelecc
        this.paSeriesSelecc = seriesSelecc;
    }

    /***
     * Metodo getter del objeto ModeloEmpresa
     * 
     * @return
     *         ModeloEmpresa
     */
    public ModeloEmpresa getModeloEmpresa() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getModeloEmpresa
        return poModeloEmpresa;
    }

    /***
     * Metodo getter del objeto ModeloConsultaSerie
     * 
     * @return
     *         ModeloConsultaSerie
     */
    public ModeloConsultaSerie getModeloSerie() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getModeloSerie
        if (poModeloSerie == null) {
            poModeloSerie = new ModeloConsultaSerie(commonbd.seleccionarSeries());
        }
        return poModeloSerie;
    }

    /***
     * Metodo getter del objeto ModeloConsultaOrigen
     * 
     * @return
     *         ModeloConsultaOrigen
     */
    public ModeloConsultaOrigen getModeloOrigen() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getModeloOrigen
        if (poModeloOrigen == null) {
            poModeloOrigen = new ModeloConsultaOrigen(commonbd.seleccionarOrigenes());
        }
        return poModeloOrigen;
    }

    /**
     * Se crea el query que se le pasa a la función listaEmpresas,
     * y con el resultado se llena el modelo
     * 
     * Se utiliza la variable privada psSerie como filtro en el query
     * 
     * @return Cadena vacía
     */
    public String buscarEmpresas() {
        StringBuilder loSBQuery = new StringBuilder(
                "from XxcofidiEmpresaCtTab e where e.xxcofidiEstadoCtTab=1");

        if (!Utils.isNullOrEmpty(getRfc())) {
            info("Realizando busqueda de series: " + getRfc());
            // filtrar por rfc
            loSBQuery.append(" and upper(e.rfc) like '");
            loSBQuery.append(Utils.formatearCadena(getRfc()));
            loSBQuery.append("%'");
        }

        loSBQuery.append(" order by e.nomEmpresa");

        poModeloEmpresa = new ModeloEmpresa(
                getListaEmpresas(loSBQuery.toString()));

        info("Empresas encontradas : " + poModeloEmpresa.getRowCount());
        return Constantes.lsCAD_VACIA;
    }

    /**
     * Devuelve la lista de las Empresas del query que recibe
     * 
     * @param tsQuery
     *            Query
     * 
     * @return Lista de Empresas
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiEmpresaCtTab> getListaEmpresas(String tsQuery) {
        Query loQuery = poEntityManager.createQuery(tsQuery);
        List<XxcofidiEmpresaCtTab> laEmpresas = loQuery.getResultList();
        return laEmpresas;
    }

    /**
     * Se persiste la nueva instancia con estado igual a activo
     * Se limpia la instancia y se vuelve a llenar el modelo
     * 
     * @return Cadena con el nombre de la página para recargarla
     */
    public String altaEmpresa() { // DMAP Comment : Dead Code Detected - The Following Method has no reference altaEmpresa

        info("altaEmpresa: " + getInstance().getRfc());

        if (paOrigenesSelecc.isEmpty()) {
            Utils.agregarMsgError("Debe seleccionar por lo menos un origen");
            return Constantes.lsCAD_VACIA;
        }

        if (getXxcofidiEmpresaCtTabIdEmpresaPk() != null) {
            return actualizarEmpresa();
        }

        try {
            getInstance().setXxcofidiEstadoCtTab(Constantes.loSTS_ACTIVO_OBJ);

            String lsRespuestaPersistencia = this.persist();

            // Relacion Empresa-Origen-Serie
            XxcofidiEmpOriSerTab loEmpOriSer = null;
            if (Constantes.lsPERSISTED.equals(lsRespuestaPersistencia)) {
                for(XxcofidiOrigenCtTab loOrigen : paOrigenesSelecc) {
                    if (paSeriesSelecc.isEmpty()) {
                        loEmpOriSer = new XxcofidiEmpOriSerTab();
                        loEmpOriSer.setXxcofidiEmpresaCtTab(getInstance());
                        loEmpOriSer.setXxcofidiOrigenCtTab(loOrigen);
                        loEmpOriSer.setXxcofidiSerieCtTab(null);
                        poEntityManager.persist(loEmpOriSer);
                        poEntityManager.flush();
                    } else {
                        for(XxcofidiSerieCtTab loSerie : paSeriesSelecc) {
                            loEmpOriSer = new XxcofidiEmpOriSerTab();
                            loEmpOriSer.setXxcofidiEmpresaCtTab(getInstance());
                            loEmpOriSer.setXxcofidiOrigenCtTab(loOrigen);
                            loEmpOriSer.setXxcofidiSerieCtTab(loSerie);
                            poEntityManager.persist(loEmpOriSer);
                            poEntityManager.flush();
                        }
                    }
                }
                Utils.agregarMsgInfo("Registro guardado correctamente");
            } else {
                Utils.agregarMsgError("Error al dar de alta la Empresa, \n"
                        + "Favor de intentar más tarde.");
            }

        } catch (Exception e) {
            Utils.agregarMsgError("Error al dar de alta la Empresa, \n"
                    + "Favor de intentar más tarde.");
            error("Error al dar de alta la Empresa", e);
        }
        limpiarInstancias();

        buscarEmpresas();

        return "/Pantallas/Catalogos/CatalogoEmpresa.seam";
    }

    /**
     * Se cambia el estado a baja de la instancia que recibe
     * 
     * @param toEmpresa
     *            Instancia
     * 
     * @return Cadena vacía
     */
    public String eliminarEmpresa(XxcofidiEmpresaCtTab toEmpresa) { // DMAP Comment : Dead Code Detected - The Following Method has no reference eliminarEmpresa

        info("eliminarEmpresa: " + toEmpresa.getIdEmpresaPk());

        toEmpresa.setXxcofidiEstadoCtTab(Constantes.loSTS_BAJA_OBJ);

        try {
            this.update();
            Utils.agregarMsgInfo("Registro eliminado correctamente");
        } catch (Exception e) {
            error("Error al eliminar la Empresa", e);
        }

        buscarEmpresas();

        return Constantes.lsCAD_VACIA;
    }

    /**
     * Lee de la base de datos los origenes y series relacionadas a la empresa
     */
    public void leerOrigenesSeriesEmpresa(XxcofidiEmpresaCtTab toEmpresa) { // DMAP Comment : Dead Code Detected - The Following Method has no reference leerOrigenesSeriesEmpresa
        setInstance(toEmpresa);
        setXxcofidiEmpresaCtTabIdEmpresaPk(toEmpresa.getIdEmpresaPk());
        paOrigenesSelecc = commonbd.seleccionarOrigenesEmpresa(toEmpresa);
        paSeriesSelecc = commonbd.seleccionarSeriesEmpresa(toEmpresa);

        info("origenesSelecc: " + paOrigenesSelecc.size());
        info("seriesSelecc: " + paSeriesSelecc.size());
    }

    /**
     * Se actualiza la instancia
     * 
     * @return Cadena con el nombre de la página para recargarla
     */
    private String actualizarEmpresa() {

        info("actualizarEmpresa: " + getInstance().getIdEmpresaPk());

        try {

            // Para eliminar los registros que se modificaron (se quitaron
            // origenes y/o series a la empresa)
            int liAfectados = poEntityManager.createNamedQuery("delEmpOriSer")
                    .setParameter("emp", getInstance()).executeUpdate();

            info("Registros eliminados en la actualizacion de empresas: "
                    + liAfectados);

            String lsRespuestaActualizados = this.update();

            // Relacion Empresa-Origen-Serie
            XxcofidiEmpOriSerTab loEmpOriSer = null;
            if (Constantes.lsUPDATED.equals(lsRespuestaActualizados)) {
                for(XxcofidiOrigenCtTab loOrigen : paOrigenesSelecc) {
                    if (paSeriesSelecc.isEmpty()) {
                        loEmpOriSer = new XxcofidiEmpOriSerTab();
                        loEmpOriSer.setXxcofidiEmpresaCtTab(getInstance());
                        loEmpOriSer.setXxcofidiOrigenCtTab(loOrigen);
                        loEmpOriSer.setXxcofidiSerieCtTab(null);
                        poEntityManager.persist(loEmpOriSer);
                        poEntityManager.flush();
                    } else {
                        for(XxcofidiSerieCtTab loSerie : paSeriesSelecc) {
                            loEmpOriSer = new XxcofidiEmpOriSerTab();
                            loEmpOriSer.setXxcofidiEmpresaCtTab(getInstance());
                            loEmpOriSer.setXxcofidiOrigenCtTab(loOrigen);
                            loEmpOriSer.setXxcofidiSerieCtTab(loSerie);
                            poEntityManager.persist(loEmpOriSer);
                            poEntityManager.flush();
                        }
                    }
                }
                Utils.agregarMsgInfo("Registro actualizado correctamente");
            } else {
                Utils.agregarMsgError("Error al actualizar la Empresa, \n"
                        + "Favor de intentar más tarde.");
            }

        } catch (Exception e) {
            Utils.agregarMsgError("Error al actualizar la Empresa, \n"
                    + "Favor de intentar más tarde.");
            error("Error al actualizar la Empresa", e);
        }
        limpiarInstancias();

        buscarEmpresas();

        return "/Pantallas/Catalogos/CatalogoEmpresa.seam";
    }

    /**
     * Metodo para limpiar las instancias
     */
    public void limpiarInstancias() {
        limpiarInstancia();
        paOrigenesSelecc = new ArrayList<XxcofidiOrigenCtTab>(0);
        paSeriesSelecc = new ArrayList<XxcofidiSerieCtTab>(0);
    }

    /**
     * Se limpia la instancia
     */
    public void limpiarInstancia() {
        clearDirty();
        clearInstance();
        setInstance(createInstance());
    }

}
