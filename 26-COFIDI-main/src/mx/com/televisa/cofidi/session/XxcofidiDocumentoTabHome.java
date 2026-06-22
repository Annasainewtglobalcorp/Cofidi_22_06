/*
 * Project: COFIDI
 * 
 * File: XxcofidiDocumentoTabHome.java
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

import mx.com.televisa.cofidi.entity.XxcofidiDocumentoTab;
import mx.com.televisa.cofidi.entity.XxcofidiFacturaTab;
import mx.com.televisa.cofidi.utilities.Constantes;

import org.jboss.seam.annotations.Name;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiDocumentoTab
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
@Name("xxcofidiDocumentoTabHome")
public class XxcofidiDocumentoTabHome extends EntityHome<XxcofidiDocumentoTab> {

    // Variable autogenerada por la herramienta
    private static final long serialVersionUID = 2312586884363048773L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID

    // Metodo autogenerado por la herramienta
    public void setXxcofidiDocumentoTabDocumentoPk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiDocumentoTabDocumentoPk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiDocumentoTabIdDocumentoPk() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getXxcofidiDocumentoTabIdDocumentoPk
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiDocumentoTab createInstance() { // DMAP Comment : Dead Code Detected - The Following Method has no reference createInstance
        XxcofidiDocumentoTab xxcofidiDocumentoTab = new XxcofidiDocumentoTab();
        return xxcofidiDocumentoTab;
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
    public XxcofidiDocumentoTab getDefinedInstance() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getDefinedInstance
        return isIdDefined() ? getInstance() : null;
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiFacturaTab> getXxcofidiFacturaTabsForIdDocumentoPdfFk() {
        return getInstance() == null ?
                null : new ArrayList<XxcofidiFacturaTab>(getInstance()
                        .getXxcofidiFacturaTabsForIdDocumentoPdfFk());
    }

    public List<XxcofidiFacturaTab> getXxcofidiFacturaTabsForIdDocumentoXmlFk() {
        return getInstance() == null ?
                null : new ArrayList<XxcofidiFacturaTab>(getInstance()
                        .getXxcofidiFacturaTabsForIdDocumentoXmlFk());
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
