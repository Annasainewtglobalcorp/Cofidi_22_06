/*
 * Project: COFIDI
 * 
 * File: XxcofidiUsuarioOrigenTabHome.java
 * 
 * Created on: Junio 07, 2017 at 16:59
 * 
 * Copyright (c) - Televisa- 2017
 */
package mx.com.televisa.cofidi.session;

//Generated 07-jun-2017 16:59:42 by Hibernate Tools 3.4.0.CR1

import java.math.BigDecimal;

import javax.persistence.EntityManager;

import mx.com.televisa.cofidi.entity.XxcofidiOrigenCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioOrigenTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;
import mx.com.televisa.cofidi.utilities.Constantes;

import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase entity para la tabla XXCOFIDI_USUARIO_ORIGEN_TAB
 * 
 * @author ItWeb / Autogenerado por hbm2java
 * 
 * POJO que implementa la api jpa
 * 
 * @version 1.0.0
 * 
 * @date Junio 07, 2017 at 16:59
 */
@Name("xxcofidiUsuarioOrigenTabHome")
public class XxcofidiUsuarioOrigenTabHome extends
        EntityHome<XxcofidiUsuarioOrigenTab> {

    // Variable autogenerada por la herramienta
    private static final long serialVersionUID = 4213565775542828760L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID

    // Metodo autogenerado por la herramienta
    @In(create = true)
    XxcofidiOrigenCtTabHome xxcofidiOrigenCtTabHome;
    // Metodo autogenerado por la herramienta
    @In(create = true)
    XxcofidiUsuarioTabHome xxcofidiUsuarioTabHome;

    // Metodo autogenerado por la herramienta
    public void setXxcofidiUsuarioOrigenTabIdUsuarioOrigenPk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiUsuarioOrigenTabIdUsuarioOrigenPk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiUsuarioOrigenTabIdUsuarioOrigenPk() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getXxcofidiUsuarioOrigenTabIdUsuarioOrigenPk
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiUsuarioOrigenTab createInstance() { // DMAP Comment : Dead Code Detected - The Following Method has no reference createInstance
        XxcofidiUsuarioOrigenTab xxcofidiUsuarioOrigenTab = 
                new XxcofidiUsuarioOrigenTab();
        return xxcofidiUsuarioOrigenTab;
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
        XxcofidiOrigenCtTab xxcofidiOrigenCtTab = xxcofidiOrigenCtTabHome
                .getDefinedInstance();
        if (xxcofidiOrigenCtTab != null) {
            getInstance().setXxcofidiOrigenCtTab(xxcofidiOrigenCtTab);
        }
        XxcofidiUsuarioTab xxcofidiUsuarioTab = xxcofidiUsuarioTabHome
                .getDefinedInstance();
        if (xxcofidiUsuarioTab != null) {
            getInstance().setXxcofidiUsuarioTab(xxcofidiUsuarioTab);
        }
    }

    // Metodo autogenerado por la herramienta
    public boolean isWired() { // DMAP Comment : Dead Code Detected - The Following Method has no reference isWired
        if (getInstance().getXxcofidiOrigenCtTab() == null)
            return false;
        if (getInstance().getXxcofidiUsuarioTab() == null)
            return false;
        return true;
    }

    // Metodo autogenerado por la herramienta
    public XxcofidiUsuarioOrigenTab getDefinedInstance() {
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
