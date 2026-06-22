/*
 * Project: COFIDI
 * 
 * File: XxcofidiPaginacionCtTabHome.java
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

import mx.com.televisa.cofidi.entity.XxcofidiPaginacionCtTab;
import mx.com.televisa.cofidi.entity.modelos.ModeloConsultaPaginacion;
import mx.com.televisa.cofidi.utilities.Constantes;
import mx.com.televisa.cofidi.utilities.Utils;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiPaginacionCtTab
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
@Name("xxcofidiPaginacionCtTabHome")
@Scope(ScopeType.PAGE)
public class XxcofidiPaginacionCtTabHome extends
        EntityHome<XxcofidiPaginacionCtTab> {

    // Variable autogenerada por la herramienta
    private static final long        serialVersionUID           = 158803930421810275L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private ModeloConsultaPaginacion poModeloConsultaPaginacion = null;

    @In(value = "#{entityManager}")
    private EntityManager            poEntityManager;

    // Metodo autogenerado por la herramienta
    public void setXxcofidiPaginacionCtTabIdPaginacionPk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiPaginacionCtTabIdPaginacionPk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiPaginacionCtTabIdPaginacionPk() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getXxcofidiPaginacionCtTabIdPaginacionPk
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiPaginacionCtTab createInstance() {
        XxcofidiPaginacionCtTab xxcofidiPaginacionCtTab =
            new XxcofidiPaginacionCtTab();
        return xxcofidiPaginacionCtTab;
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
    public XxcofidiPaginacionCtTab getDefinedInstance() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getDefinedInstance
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
    public ModeloConsultaPaginacion getModeloConsPaginacion() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getModeloConsPaginacion
        // Se llena el modelo si es nulo
        if (poModeloConsultaPaginacion == null)
            buscarPaginacion();
        return poModeloConsultaPaginacion;
    }

    /**
     * Devuelve la lista de las Paginas del query que recibe
     * 
     * @param tsQuery
     *            Query
     * 
     * @return Lista de Paginas
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiPaginacionCtTab> getListaPaginas(String tsQuery) {
        Query loQuery = poEntityManager.createQuery(tsQuery);
        List<XxcofidiPaginacionCtTab> laPaginacion = loQuery.getResultList();
        return laPaginacion;
    }

    /**
     * Se crea el query que se le pasa a la función listaPaginas,
     * y con el resultado se llena el modelo
     * 
     * @return Cadena vacía
     */
    public String buscarPaginacion() {
        poModeloConsultaPaginacion = new ModeloConsultaPaginacion(
                this.getListaPaginas("from XxcofidiPaginacionCtTab f "
                        + "order by f.pagina"));

        info("Paginas encontradas : "
                + poModeloConsultaPaginacion.getRowCount());
        return Constantes.lsCAD_VACIA;
    }

    /**
     * Se actualiza la instancia
     * 
     * @return Cadena con el nombre de la página para recargarla
     */
    public String editarPagina() { // DMAP Comment : Dead Code Detected - The Following Method has no reference editarPagina
        info("editarPagina: " + getInstance().getIdPaginacionPk());

        try {
            this.update();
            Utils.agregarMsgInfo("Registro editado correctamente");
        } catch (Exception e) {
            error("Error al editar la pagina", e);
        }
        limpiarInstancia();
        buscarPaginacion();

        return "/Pantallas/Catalogos/CatalogoPaginacion.seam";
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
