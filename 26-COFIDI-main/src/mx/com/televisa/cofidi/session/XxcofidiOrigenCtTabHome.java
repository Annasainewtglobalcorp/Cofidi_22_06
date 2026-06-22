/*
 * Project: COFIDI
 * 
 * File: XxcofidiOrigenCtTabHome.java
 * 
 * Created on: Junio 07, 2017 at 16:59
 * 
 * Copyright (c) - Televisa- 2017
 */
package mx.com.televisa.cofidi.session;

import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import mx.com.televisa.cofidi.entity.XxcofidiEstadoCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiOrigenCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiPacCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiParametroCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuOriEmpTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioOrigenTab;
import mx.com.televisa.cofidi.entity.modelos.ModeloConsultaOrigen;
import mx.com.televisa.cofidi.utilities.Constantes;
import mx.com.televisa.cofidi.utilities.Utils;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiOrigenCtTab
 * 
 * @author ItWeb / Autogenerado por hbm2java
 * 
 * Implementacion de la clase Home de Seam para manejar las operaciones de
 * persistencia
 * 
 * @version 1.0.0
 * 
 * @date Junio 07, 2017 at 16:59
 */
@Name("xxcofidiOrigenCtTabHome")
@Scope(ScopeType.PAGE)
public class XxcofidiOrigenCtTabHome extends EntityHome<XxcofidiOrigenCtTab> {

    // Variable autogenerada por la herramienta
    private static final long    serialVersionUID       = 6409446907158757260L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private ModeloConsultaOrigen poModeloConsultaOrigen = null;
    private String               psOrigen;

    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiEstadoCtTabHome      xxcofidiEstadoCtTabHome;

    @In(value = "#{entityManager}")
    private EntityManager        poEntityManager;

    // Metodo autogenerado por la herramienta
    public void setXxcofidiOrigenCtTabIdOrigenPk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiOrigenCtTabIdOrigenPk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiOrigenCtTabIdOrigenPk() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getXxcofidiOrigenCtTabIdOrigenPk
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiOrigenCtTab createInstance() {
        XxcofidiOrigenCtTab xxcofidiOrigenCtTab = new XxcofidiOrigenCtTab();
        return xxcofidiOrigenCtTab;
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
    public XxcofidiOrigenCtTab getDefinedInstance() {
        return isIdDefined() ? getInstance() : null;
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiUsuOriEmpTab> getXxcofidiUsuOriEmpTabs() {
        return getInstance() == null ?
                null : new ArrayList<XxcofidiUsuOriEmpTab>(getInstance()
                        .getXxcofidiUsuOriEmpTabs());
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiUsuarioOrigenTab> getXxcofidiUsuarioOrigenTabs() {
        return getInstance() == null ? null
                : new ArrayList<XxcofidiUsuarioOrigenTab>(getInstance()
                        .getXxcofidiUsuarioOrigenTabs());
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
    public ModeloConsultaOrigen getModeloConsOrigen() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getModeloConsOrigen
        return poModeloConsultaOrigen;
    }

    public String getOrigen() {
        return psOrigen;
    }

    public void setOrigen(String tsOrigen) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setOrigen
        this.psOrigen = tsOrigen;
    }

    /**
     * Devuelve la lista de los Origenes del query que recibe
     * 
     * @param tsQuery
     *            Query
     * 
     * @return Lista de Origenes
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiOrigenCtTab> getListaOrigenes(String tsQuery) {
        Query loQuery = poEntityManager.createQuery(tsQuery);
        List<XxcofidiOrigenCtTab> laOrigenes = loQuery.getResultList();
        return laOrigenes;
    }

    /**
     * Se crea el query que se le pasa a la función listaOrigenes,
     * y con el resultado se llena el modelo
     * 
     * Se utiliza la variable privada psOrigen como filtro en el query
     * 
     * @return Cadena vacía
     */
    public String buscarOrigen() {
        StringBuilder loSBQuery = new StringBuilder(
                "from XxcofidiOrigenCtTab f where f.xxcofidiEstadoCtTab=1");

        if (!Utils.isNullOrEmpty(getOrigen())) {
            info("Realizando busqueda de origenes: " + getOrigen());
            // filtrar el n�mero de origen
            loSBQuery.append(" and upper(f.origen) like '%");
            loSBQuery.append(Utils.formatearCadena(getOrigen()));
            loSBQuery.append("%'");
        }
        loSBQuery.append(" order by f.origen");
        poModeloConsultaOrigen = new ModeloConsultaOrigen(
                this.getListaOrigenes(loSBQuery
                        .toString()));

        info("Origenes encontrados : " + poModeloConsultaOrigen.getRowCount());
        return Constantes.lsCAD_VACIA;
    }

    /**
     * Se persiste la nueva instancia con estado igual a activo
     * Se limpia la instancia y se vuelve a llenar el modelo
     * 
     * @return Cadena con el nombre de la página para recargarla
     */
    public String altaOrigen() { // DMAP Comment : Dead Code Detected - The Following Method has no reference altaOrigen
        info("altaOrigen: " + getInstance().getOrigen());
        getInstance().setXxcofidiEstadoCtTab(Constantes.loSTS_ACTIVO_OBJ);

        try {
            this.persist();
            Utils.agregarMsgInfo("Registro guardado correctamente");

        } catch (Exception e) {
            Utils.agregarMsgError("Error al dar de alta el origen, "
                    + "\nFavor de intentar más tarde.");
            error("Error al dar de alta el origen", e);
        }
        generarCarpetas(getInstance());
        limpiarInstancia();
        buscarOrigen();

        return "/Pantallas/Catalogos/CatalogoOrigenes.seam";
    }

    /**
     * Se cambia el estado a baja de la instancia que recibe
     * 
     * @param toOrigen
     *            Instancia
     * 
     * @return Cadena vacía
     */
    public String eliminarOrigen(XxcofidiOrigenCtTab toOrigen) { // DMAP Comment : Dead Code Detected - The Following Method has no reference eliminarOrigen
        info("eliminarOrigen: " + toOrigen.getIdOrigenPk());
        toOrigen.setXxcofidiEstadoCtTab(Constantes.loSTS_BAJA_OBJ);

        try {
            this.update();
            Utils.agregarMsgInfo("Registro eliminado correctamente");
        } catch (Exception e) {
            error("Error al eliminar origen", e);
        }
        buscarOrigen();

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

    /**
     * Coloca la instancia en la clase controladora
     * 
     * @param toInstanciaNueva
     *            Nuevo valor de la instancia
     */
    public void colocaInstancia(XxcofidiOrigenCtTab toInstanciaNueva) { // DMAP Comment : Dead Code Detected - The Following Method has no reference colocaInstancia
        this.clearDirty();
        this.clearInstance();
        setInstance(toInstanciaNueva);
        if (toInstanciaNueva != null) {
            setId(toInstanciaNueva.getIdOrigenPk());
        }
    }

    /**
     * Genera el conjunto de directorios de acuerdo a la regla: ROOT_PATH + PAC
     * + ORIGEN
     * 
     * @param toOrigen
     *            Origen del que se desea generar su directorio
     */
    @SuppressWarnings("unchecked")
    public void generarCarpetas(XxcofidiOrigenCtTab toOrigen) {

        XxcofidiParametroCtTab loParamRootFile = null;
        loParamRootFile = (XxcofidiParametroCtTab) poEntityManager
                .createNamedQuery("selParametroById")
                .setParameter(
                        1,
                        new XxcofidiParametroCtTab(
                                Constantes.loID_RUTA_RAIZ_CARGA))
                .getSingleResult();

        List<XxcofidiPacCtTab> paPacs = poEntityManager
                .createNamedQuery("selPacByEstado")
                .setParameter(1, Constantes.loSTS_ACTIVO_OBJ).getResultList();

        String lsRootFile = loParamRootFile.getValor();
        StringBuilder loSB = null;
        File loCarpeta = null;
        for (XxcofidiPacCtTab loPac : paPacs) {
            loSB = new StringBuilder(lsRootFile);
            loSB.append(loPac.getPac());
            loSB.append(File.separator);
            loSB.append(toOrigen.getOrigen());

            loCarpeta = new File(loSB.toString());
            try {
                if (!loCarpeta.exists()) {
                    boolean lbCreado = loCarpeta.mkdirs();
                    if (!lbCreado) {
                        Utils.agregarMsgError("Error al generar la carpeta: "
                                + loSB.toString());
                    }
                }
            } catch (Exception e) {
                error("Error al generar carpeta, origen: "
                        + toOrigen.getOrigen(), e);
                Utils.agregarMsgError("Error al generar la carpeta: "
                        + loSB.toString());
            }
        }
        Utils.agregarMsgInfo("Carpetas generadas correctamente");
    }

}
