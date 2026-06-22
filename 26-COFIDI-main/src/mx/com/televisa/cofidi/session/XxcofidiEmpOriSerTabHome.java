/*
 * Project: COFIDI
 * 
 * File: XxcofidiEmpOriSerTabHome.java
 * 
 * Created on: Marzo 20, 2015 at 16:59
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.session;

import java.math.BigDecimal;

import javax.persistence.EntityManager;

import mx.com.televisa.cofidi.entity.XxcofidiEmpOriSerTab;
import mx.com.televisa.cofidi.entity.XxcofidiEmpresaCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiOrigenCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiSerieCtTab;
import mx.com.televisa.cofidi.utilities.Constantes;

import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiEmpOriSerTab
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
@Name("xxcofidiEmpOriSerTabHome")
public class XxcofidiEmpOriSerTabHome extends EntityHome<XxcofidiEmpOriSerTab> {

    // Variable autogenerada por la herramienta
    private static final long serialVersionUID = -7428096815932899026L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID

    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiEmpresaCtTabHome  xxcofidiEmpresaCtTabHome;
    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiOrigenCtTabHome   xxcofidiOrigenCtTabHome;
    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiSerieCtTabHome    xxcofidiSerieCtTabHome;

    // Metodo autogenerado por la herramienta
    public void setXxcofidiEmpOriSerTabIdEmpOriSerPk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiEmpOriSerTabIdEmpOriSerPk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiEmpOriSerTabIdEmpOriSerPk() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getXxcofidiEmpOriSerTabIdEmpOriSerPk
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiEmpOriSerTab createInstance() { // DMAP Comment : Dead Code Detected - The Following Method has no reference createInstance
        XxcofidiEmpOriSerTab xxcofidiEmpOriSerTab = new XxcofidiEmpOriSerTab();
        return xxcofidiEmpOriSerTab;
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
        XxcofidiOrigenCtTab xxcofidiOrigenCtTab = xxcofidiOrigenCtTabHome
                .getDefinedInstance();
        if (xxcofidiOrigenCtTab != null) {
            getInstance().setXxcofidiOrigenCtTab(xxcofidiOrigenCtTab);
        }
        XxcofidiSerieCtTab xxcofidiSerieCtTab = xxcofidiSerieCtTabHome
                .getDefinedInstance();
        if (xxcofidiSerieCtTab != null) {
            getInstance().setXxcofidiSerieCtTab(xxcofidiSerieCtTab);
        }
    }

    // Metodo autogenerado por la herramienta
    public boolean isWired() { // DMAP Comment : Dead Code Detected - The Following Method has no reference isWired
        if (getInstance().getXxcofidiEmpresaCtTab() == null)
            return false;
        if (getInstance().getXxcofidiOrigenCtTab() == null)
            return false;
        return true;
    }

    // Metodo autogenerado por la herramienta
    public XxcofidiEmpOriSerTab getDefinedInstance() {
        return isIdDefined() ? getInstance() : null;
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

}
