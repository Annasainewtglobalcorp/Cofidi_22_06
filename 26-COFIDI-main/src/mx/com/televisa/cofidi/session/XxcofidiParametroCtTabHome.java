/*
 * Project: COFIDI
 * 
 * File: XxcofidiParametroCtTabHome.java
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

import mx.com.televisa.cofidi.entity.XxcofidiParametroCtTab;
import mx.com.televisa.cofidi.entity.modelos.ModeloConsultaParametro;
import mx.com.televisa.cofidi.utilities.Constantes;
import mx.com.televisa.cofidi.utilities.Utils;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiParametroCtTab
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
@Name("xxcofidiParametroCtTabHome")
@Scope(ScopeType.PAGE)
public class XxcofidiParametroCtTabHome extends
        EntityHome<XxcofidiParametroCtTab> {

    // Variable autogenerada por la herramienta
    private static final long       serialVersionUID          = 6447766941859662544L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private ModeloConsultaParametro poModeloConsultaParametro = null;

    @In(value = "#{entityManager}")
    private EntityManager           poEntityManager;

    // Metodo autogenerado por la herramienta
    public void setXxcofidiParametroCtTabIdParametroPk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiParametroCtTabIdParametroPk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiParametroCtTabIdParametroPk() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getXxcofidiParametroCtTabIdParametroPk
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiParametroCtTab createInstance() {
        XxcofidiParametroCtTab xxcofidiParametroCtTab =
            new XxcofidiParametroCtTab();
        return xxcofidiParametroCtTab;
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
    }

    // Metodo autogenerado por la herramienta
    public boolean isWired() { // DMAP Comment : Dead Code Detected - The Following Method has no reference isWired
        return true;
    }

    // Metodo autogenerado por la herramienta
    public XxcofidiParametroCtTab getDefinedInstance() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getDefinedInstance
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
    public ModeloConsultaParametro getModeloConsParametro() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getModeloConsParametro
        // Se llena el modelo si es nulo
        if (poModeloConsultaParametro == null)
            buscarParametro();
        return poModeloConsultaParametro;
    }

    /**
     * Devuelve la lista de las Parametros del query que recibe
     * 
     * @param tsQuery
     *            Query
     * 
     * @return Lista de Parametros
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiParametroCtTab> getListaParametro(String tsQuery) {
        Query loQuery = poEntityManager.createQuery(tsQuery);
        List<XxcofidiParametroCtTab> laParametro = loQuery.getResultList();
        return laParametro;
    }

    /**
     * Se crea el query que se le pasa a la función listaParametro,
     * y con el resultado se llena el modelo
     * 
     * @return Cadena vacía
     */
    public String buscarParametro() {
        poModeloConsultaParametro = new ModeloConsultaParametro(
                this.getListaParametro("from XxcofidiParametroCtTab f "
                        + "order by f.idParametroPk"));

        info("Parametros encontrados : "
                + poModeloConsultaParametro.getRowCount());
        return Constantes.lsCAD_VACIA;
    }

    /**
     * Se actualiza la instancia
     * 
     * @return Cadena con el nombre de la página para recargarla
     */
    public String editarParametro() { // DMAP Comment : Dead Code Detected - The Following Method has no reference editarParametro
        info("editarParametro: " + getInstance().getIdParametroPk());

        try {
            this.update();
            Utils.agregarMsgInfo("Registro editado correctamente");
        } catch (Exception e) {
            error("Error al editar el parametro", e);
        }
        limpiarInstancia();
        buscarParametro();

        return "/Pantallas/Catalogos/CatalogoParametros.seam";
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
