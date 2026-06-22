/*
 * Project: COFIDI
 * 
 * File: XxcofidiRolCtTabHome.java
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

import mx.com.televisa.cofidi.entity.XxcofidiRolCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;
import mx.com.televisa.cofidi.utilities.Constantes;

import org.jboss.seam.annotations.Name;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiRolCtTab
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
@Name("xxcofidiRolCtTabHome")
public class XxcofidiRolCtTabHome extends EntityHome<XxcofidiRolCtTab> {

    // Variable autogenerada por la herramienta
    private static final long serialVersionUID = 7834885828998623540L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID

    // Metodo autogenerado por la herramienta
    public void setXxcofidiRolCtTabIdRolPk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiRolCtTabIdRolPk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiRolCtTabIdRolPk() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getXxcofidiRolCtTabIdRolPk
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiRolCtTab createInstance() { // DMAP Comment : Dead Code Detected - The Following Method has no reference createInstance
        XxcofidiRolCtTab xxcofidiRolCtTab = new XxcofidiRolCtTab();
        return xxcofidiRolCtTab;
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
    public XxcofidiRolCtTab getDefinedInstance() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getDefinedInstance
        return isIdDefined() ? getInstance() : null;
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiUsuarioTab> getXxcofidiUsuarioTabs() {
        return getInstance() == null ?
                null : new ArrayList<XxcofidiUsuarioTab>(getInstance()
                        .getXxcofidiUsuarioTabs());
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
