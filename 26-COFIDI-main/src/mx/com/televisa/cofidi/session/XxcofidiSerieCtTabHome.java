/*
 * Project: COFIDI
 * 
 * File: XxcofidiSerieCtTabHome.java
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

import mx.com.televisa.cofidi.entity.XxcofidiEmpOriSerTab;
import mx.com.televisa.cofidi.entity.XxcofidiEmpresaSerieUsuTab;
import mx.com.televisa.cofidi.entity.XxcofidiEstadoCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiSerieCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiSeriesEmpresaTab;
import mx.com.televisa.cofidi.entity.modelos.ModeloConsultaSerie;
import mx.com.televisa.cofidi.utilities.Constantes;
import mx.com.televisa.cofidi.utilities.Utils;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiSerieCtTab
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
@Name("xxcofidiSerieCtTabHome")
@Scope(ScopeType.PAGE)
public class XxcofidiSerieCtTabHome extends EntityHome<XxcofidiSerieCtTab> {

    // Variable autogenerada por la herramienta
    private static final long   serialVersionUID      = 5037792256488872355L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private ModeloConsultaSerie poModeloConsultaSerie = null;
    private String              psSerie;

    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiEstadoCtTabHome     xxcofidiEstadoCtTabHome;

    @In(value = "#{entityManager}")
    private EntityManager       poEntityManager;

    // Metodo autogenerado por la herramienta
    public void setXxcofidiSerieCtTabIdSeriePk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiSerieCtTabIdSeriePk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiSerieCtTabIdSeriePk() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getXxcofidiSerieCtTabIdSeriePk
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiSerieCtTab createInstance() {
        XxcofidiSerieCtTab xxcofidiSerieCtTab = new XxcofidiSerieCtTab();
        return xxcofidiSerieCtTab;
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
    public XxcofidiSerieCtTab getDefinedInstance() {
        return isIdDefined() ? getInstance() : null;
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiSeriesEmpresaTab> getXxcofidiSeriesEmpresaTabs() {
        return getInstance() == null ?
                null : new ArrayList<XxcofidiSeriesEmpresaTab>(getInstance()
                        .getXxcofidiSeriesEmpresaTabs());
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiEmpresaSerieUsuTab> getXxcofidiEmpresaSerieUsuTabs() {
        return getInstance() == null ?
                null : new ArrayList<XxcofidiEmpresaSerieUsuTab>(getInstance()
                        .getXxcofidiEmpresaSerieUsuTabs());
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiEmpOriSerTab> getXxcofidiEmpOriSerTabs() {
        return getInstance() == null ?
                null : new ArrayList<XxcofidiEmpOriSerTab>(getInstance()
                        .getXxcofidiEmpOriSerTabs());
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

    /***
     * Metodo getter del objeto ModeloConsultaOrigen
     * 
     * @return
     *         ModeloConsultaOrigen
     */
    public ModeloConsultaSerie getModeloConsSerie() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getModeloConsSerie
        return poModeloConsultaSerie;
    }

    /***
     * Metodo getter de la cadena Serie
     * 
     * @return
     *         String
     */
    public String getSerie() {
        return psSerie;
    }

    /***
     * Metodo setter de la cadena Serie
     * 
     * @param serie
     */
    public void setSerie(String serie) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setSerie
        this.psSerie = serie;
    }

    /**
     * Devuelve la lista de las Series del query que recibe
     * 
     * @param tsQuery
     *            Query
     * 
     * @return Lista de Series
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiSerieCtTab> getListaSeries(String tsQuery) {
        Query loQuery = poEntityManager.createQuery(tsQuery);
        List<XxcofidiSerieCtTab> laSeries = loQuery.getResultList();
        return laSeries;
    }

    /**
     * Se crea el query que se le pasa a la función listaSerie,
     * y con el resultado se llena el modelo
     * 
     * Se utiliza la variable privada psSerie como filtro en el query
     * 
     * @return Cadena vacía
     */
    public String buscarSerie() {
        StringBuilder loSBQuery = new StringBuilder(
                "from XxcofidiSerieCtTab f where f.xxcofidiEstadoCtTab=1");

        if (!Utils.isNullOrEmpty(getSerie())) {
            info("Realizando busqueda de series: " + getSerie());
            // filtrar el n�mero de serie
            loSBQuery.append(" and upper(f.serie) like '%");
            loSBQuery.append(Utils.formatearCadena(getSerie()));
            loSBQuery.append("%'");
        }
        loSBQuery.append(" order by f.serie");
        poModeloConsultaSerie = new ModeloConsultaSerie(
                this.getListaSeries(loSBQuery
                        .toString()));

        info("Series encontradas : " + poModeloConsultaSerie.getRowCount());
        return Constantes.lsCAD_VACIA;
    }

    /**
     * Se persiste la nueva instancia con estado igual a activo
     * Se limpia la instancia y se vuelve a llenar el modelo
     * 
     * @return Cadena con el nombre de la página para recargarla
     */
    public String altaSerie() { // DMAP Comment : Dead Code Detected - The Following Method has no reference altaSerie
        info("altaSerie: " + getInstance().getSerie());
        getInstance().setXxcofidiEstadoCtTab(Constantes.loSTS_ACTIVO_OBJ);

        try {
            // Buscar serie repetida
            if (this.poEntityManager.createNamedQuery("selectSerieBySerie")
                    .setParameter("serie", instance.getSerie())
                    .setMaxResults(1).getResultList().size() > 0) {
                Utils.agregarMsgError("No puede repetirse la serie. Ya existe: "
                        + getInstance().getSerie());
                return Constantes.lsCAD_VACIA;
            } else {
                this.persist();
                Utils.agregarMsgInfo("Registro guardado correctamente");
            }

        } catch (Exception e) {
            Utils.agregarMsgError("Error al dar de alta la serie, "
                    + "\nFavor de intentar más tarde.");
            error("Error al dar de alta la serie", e);
        }
        limpiarInstancia();
        buscarSerie();

        return "/Pantallas/Catalogos/CatalogoSeries.seam";
    }

    /**
     * Se cambia el estado a baja de la instancia que recibe
     * 
     * @param toSerie
     *            Instancia
     * 
     * @return Cadena vacía
     */
    public String eliminarSerie(XxcofidiSerieCtTab toSerie) { // DMAP Comment : Dead Code Detected - The Following Method has no reference eliminarSerie
        info("eliminarSerie: " + toSerie.getIdSeriePk());
        toSerie.setXxcofidiEstadoCtTab(Constantes.loSTS_BAJA_OBJ);

        try {
            this.update();
            Utils.agregarMsgInfo("Registro eliminado correctamente");
        } catch (Exception e) {
            error("Error al eliminar la serie", e);
        }
        buscarSerie();

        return Constantes.lsCAD_VACIA;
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
