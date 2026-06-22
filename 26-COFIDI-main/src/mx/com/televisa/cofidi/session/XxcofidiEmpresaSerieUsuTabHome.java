/*
 * Project: COFIDI
 * 
 * File: XxcofidiEmpresaSerieUsuTabHome.java
 * 
 * Created on: Marzo 20, 2015 at 16:59
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.session;

import java.math.BigDecimal;

import javax.persistence.EntityManager;

import mx.com.televisa.cofidi.entity.XxcofidiEmpresaCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiEmpresaSerieUsuTab;
import mx.com.televisa.cofidi.entity.XxcofidiSerieCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;
import mx.com.televisa.cofidi.utilities.Constantes;

import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiEmpresaSerieUsuTab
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
@Name("xxcofidiEmpresaSerieUsuTabHome")
public class XxcofidiEmpresaSerieUsuTabHome extends
        EntityHome<XxcofidiEmpresaSerieUsuTab> {

    // Variable autogenerada por la herramienta
    private static final long serialVersionUID = 2463705716756817513L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID

    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiEmpresaCtTabHome  xxcofidiEmpresaCtTabHome;
    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiSerieCtTabHome    xxcofidiSerieCtTabHome;
    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiUsuarioTabHome    xxcofidiUsuarioTabHome;

    // Metodo autogenerado por la herramienta
    public void setXxcofidiEmpresaSerieUsuTabIdEmpresaSerieUsuPk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiEmpresaSerieUsuTabIdEmpresaSerieUsuPk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiEmpresaSerieUsuTabIdEmpresaSerieUsuPk() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getXxcofidiEmpresaSerieUsuTabIdEmpresaSerieUsuPk
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiEmpresaSerieUsuTab createInstance() { // DMAP Comment : Dead Code Detected - The Following Method has no reference createInstance
        XxcofidiEmpresaSerieUsuTab xxcofidiEmpresaSerieUsuTab =
            new XxcofidiEmpresaSerieUsuTab();
        return xxcofidiEmpresaSerieUsuTab;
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
        XxcofidiEmpresaCtTab xxcofidiEmpresaCtTab = xxcofidiEmpresaCtTabHome
                .getDefinedInstance();
        if (xxcofidiEmpresaCtTab != null) {
            getInstance().setXxcofidiEmpresaCtTab(xxcofidiEmpresaCtTab);
        }
        XxcofidiSerieCtTab xxcofidiSerieCtTab = xxcofidiSerieCtTabHome
                .getDefinedInstance();
        if (xxcofidiSerieCtTab != null) {
            getInstance().setXxcofidiSerieCtTab(xxcofidiSerieCtTab);
        }
        XxcofidiUsuarioTab xxcofidiUsuarioTab = xxcofidiUsuarioTabHome
                .getDefinedInstance();
        if (xxcofidiUsuarioTab != null) {
            getInstance().setXxcofidiUsuarioTab(xxcofidiUsuarioTab);
        }
    }

    // Metodo autogenerado por la herramienta
    public boolean isWired() { // DMAP Comment : Dead Code Detected - The Following Method has no reference isWired
        if (getInstance().getXxcofidiEmpresaCtTab() == null)
            return false;
        if (getInstance().getXxcofidiSerieCtTab() == null)
            return false;
        if (getInstance().getXxcofidiUsuarioTab() == null)
            return false;
        return true;
    }

    // Metodo autogenerado por la herramienta
    public XxcofidiEmpresaSerieUsuTab getDefinedInstance() {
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

}
