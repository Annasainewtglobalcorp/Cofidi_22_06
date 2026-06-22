/*
 * Project: COFIDI
 * 
 * File: XxcofidiPacCtTabHome.java
 * 
 * Created on: Marzo 20, 2015 at 16:59
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.session;

import java.math.BigDecimal;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import mx.com.televisa.cofidi.entity.XxcofidiEstadoCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiPacCtTab;
import mx.com.televisa.cofidi.entity.modelos.ModeloConsultaPAC;
import mx.com.televisa.cofidi.utilities.Constantes;
import mx.com.televisa.cofidi.utilities.Utils;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiPacCtTab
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
@Name("xxcofidiPacCtTabHome")
@Scope(ScopeType.PAGE)
public class XxcofidiPacCtTabHome extends EntityHome<XxcofidiPacCtTab> {

    // Variable autogenerada por la herramienta
    private static final long serialVersionUID    = 914357310249749449L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private ModeloConsultaPAC poModeloConsultaPAC = null;
    private String            psPac;

    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiEstadoCtTabHome   xxcofidiEstadoCtTabHome;

    @In(value = "#{entityManager}")
    private EntityManager     poEntityManager;

    // Metodo autogenerado por la herramienta
    public void setXxcofidiPacCtTabIdPacPk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiPacCtTabIdPacPk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiPacCtTabIdPacPk() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getXxcofidiPacCtTabIdPacPk
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiPacCtTab createInstance() {
        XxcofidiPacCtTab xxcofidiPacCtTab = new XxcofidiPacCtTab();
        return xxcofidiPacCtTab;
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
        return true;
    }

    // Metodo autogenerado por la herramienta
    public XxcofidiPacCtTab getDefinedInstance() {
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

    /**
     * getters y setters de las variables privadas
     */
    public ModeloConsultaPAC getModeloConsPAC() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getModeloConsPAC
        return poModeloConsultaPAC;
    }

    public String getPac() {
        return psPac;
    }

    public void setPac(String pac) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPac
        this.psPac = pac;
    }

    /**
     * Devuelve la lista de las Pacs del query que recibe
     * 
     * @param tsQuery
     *            Query
     * 
     * @return Lista de Pacs
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiPacCtTab> getListaPac(String tsQuery) {
        Query loQuery = poEntityManager.createQuery(tsQuery);
        List<XxcofidiPacCtTab> laPacs = loQuery.getResultList();
        return laPacs;
    }

    /**
     * Se crea el query que se le pasa a la función listaPac,
     * y con el resultado se llena el modelo
     * 
     * Se utiliza la variable privada psPac como filtro en el query
     * 
     * @return Cadena vacía
     */
    public String buscarPac() {
        StringBuilder loQuery = new StringBuilder(
                "from XxcofidiPacCtTab f where f.xxcofidiEstadoCtTab=1");

        if (!Utils.isNullOrEmpty(getPac())) {
            info("Realizando busqueda de pacs: " + getPac());
            // filtrar pac
            loQuery.append(" and upper(f.pac) like '%");
            loQuery.append(Utils.formatearCadena(getPac()));
            loQuery.append("%'");
        }
        loQuery.append(" order by f.pac");

        poModeloConsultaPAC = new ModeloConsultaPAC(this.getListaPac(loQuery
                .toString()));

        info("PACS encontradas : " + poModeloConsultaPAC.getRowCount());
        return Constantes.lsCAD_VACIA;
    }

    /**
     * Se persiste la nueva instancia con estado igual a activo
     * Se limpia la instancia y se vuelve a llenar el modelo
     * 
     * @return Cadena con el nombre de la página para recargarla
     */
    public String altaPAC() { // DMAP Comment : Dead Code Detected - The Following Method has no reference altaPAC
        info("altaPAC: " + instance.getPac());
        instance.setXxcofidiEstadoCtTab(Constantes.loSTS_ACTIVO_OBJ);

        try {
            this.persist();
            Utils.agregarMsgInfo("Registro guardado correctamente");

        } catch (Exception e) {
            Utils.agregarMsgError("Error al dar de alta la PAC, "
                    + "\nFavor de intentar más tarde.");
            error("Error al dar de alta la PAC", e);
        }
        limpiarInstancia();
        buscarPac();

        return "/Pantallas/Catalogos/CatalogoPACS.seam";
    }

    /**
     * Se cambia el estado a baja de la instancia que recibe
     * 
     * @param toPac
     *            Instancia
     * 
     * @return Cadena vacía
     */
    public String eliminarPAC(XxcofidiPacCtTab toPac) { // DMAP Comment : Dead Code Detected - The Following Method has no reference eliminarPAC
        info("eliminarPAC: " + toPac.getIdPacPk());
        toPac.setXxcofidiEstadoCtTab(Constantes.loSTS_BAJA_OBJ);

        try {
            update();
            Utils.agregarMsgInfo("Registro eliminado correctamente");
        } catch (Exception e) {
            error("Error al eliminar la PAC", e);
        }
        buscarPac();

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
