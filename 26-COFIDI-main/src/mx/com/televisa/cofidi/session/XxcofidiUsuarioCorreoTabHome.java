/*
 * Project: COFIDI
 * 
 * File: XxcofidiUsuarioCorreoTabHome.java
 * 
 * Created on: Marzo 20, 2015 at 16:59
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.session;

import java.math.BigDecimal;

import javax.persistence.EntityManager;

import mx.com.televisa.cofidi.commonbd.Commonbd;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioCorreoTab;
import mx.com.televisa.cofidi.entity.modelos.ModeloConsultaUsuarioCorreo;
import mx.com.televisa.cofidi.utilities.Constantes;
import mx.com.televisa.cofidi.utilities.EncryptUtil;
import mx.com.televisa.cofidi.utilities.Utils;

import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiUsuarioCorreoTab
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
@Name("xxcofidiUsuarioCorreoTabHome")
public class XxcofidiUsuarioCorreoTabHome extends
        EntityHome<XxcofidiUsuarioCorreoTab> {

    // Variable autogenerada por la herramienta
    private static final long           serialVersionUID              = -7962153559179229530L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private ModeloConsultaUsuarioCorreo poModeloConsultaUsuarioCorreo = null;

    @In(value = "#{entityManager}")
    private EntityManager               poEntityManager; // DMAP Comment : Dead Code Detected - The Following Field has no reference poEntityManager
    @In(value = "#{commonbd}")
    private Commonbd                    poCommonbd;

    private String                      psClave;

    // Metodo autogenerado por la herramienta
    public void setXxcofidiUsuarioCorreoTabIdUsuarioCorreoPk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiUsuarioCorreoTabIdUsuarioCorreoPk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiUsuarioCorreoTabIdUsuarioCorreoPk() {
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiUsuarioCorreoTab createInstance() {
        XxcofidiUsuarioCorreoTab xxcofidiUsuarioCorreoTab =
            new XxcofidiUsuarioCorreoTab();
        return xxcofidiUsuarioCorreoTab;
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
    public XxcofidiUsuarioCorreoTab getDefinedInstance() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getDefinedInstance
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
    public ModeloConsultaUsuarioCorreo getModeloConsUsuarioCorreo() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getModeloConsUsuarioCorreo
        // Se llena el modelo si es nulo
        if (poModeloConsultaUsuarioCorreo == null)
            buscarUsuarioCorreo();
        return poModeloConsultaUsuarioCorreo;
    }

    /**
     * Se crea el query que se le pasa a la función listaUsuariosCorreo,
     * y con el resultado se llena el modelo
     * 
     * @return Cadena vacía
     */
    public String buscarUsuarioCorreo() {
        poModeloConsultaUsuarioCorreo = new ModeloConsultaUsuarioCorreo(
                poCommonbd.seleccionarUsuariosCorreo());

        return Constantes.lsCAD_VACIA;
    }

    /**
     * Se persiste la nueva instancia con estado igual a activo
     * Se limpia la instancia y se vuelve a llenar el modelo
     * 
     * @return Cadena con el nombre de la página para recargarla
     */
    public String altaUsuarioCorreo() { // DMAP Comment : Dead Code Detected - The Following Method has no reference altaUsuarioCorreo
        info("altaUsuarioCorreo: " + getInstance().getNomUsuarioCorreo());

        getInstance().setCveUsuarioCorreo(
                EncryptUtil.encriptarContrasenia(getClave()));
        if (getXxcofidiUsuarioCorreoTabIdUsuarioCorreoPk() != null) {
            return actualizarUsuarioCorreo();
        }
        try {
            String lsRespuesta = this.persist();
            if (Constantes.lsPERSISTED.equals(lsRespuesta)) {
                Utils.agregarMsgInfo("Registro guardado correctamente");
            } else {
                Utils.agregarMsgError("Error al dar de alta el usuario, "
                        + "\nFavor de intentar más tarde.");
            }
        } catch (Exception e) {
            Utils.agregarMsgError("Error al dar de alta el usuario, "
                    + "\nFavor de intentar más tarde.");
            error("Error al dar de alta el usuario", e);
        }
        limpiarInstancia();
        buscarUsuarioCorreo();

        return "/Pantallas/Catalogos/CatalogoUsuarioCorreo.seam";
    }

    /**
     * Se actualiza la instancia
     * 
     * @return Cadena con el nombre de la página para recargarla
     */
    private String actualizarUsuarioCorreo() {
        info("Id:" + getInstance().getIdUsuarioCorreoPk());

        try {
            String lsRespuesta = this.update();
            if (Constantes.lsUPDATED.equals(lsRespuesta)) {
                Utils.agregarMsgInfo("Registro actualizado correctamente");
            } else {
                Utils.agregarMsgError("Error al actualizar el usuario, "
                        + "\nFavor de intentar más tarde.");
            }
        } catch (Exception e) {
            Utils.agregarMsgError("Error al actualizar el usuario, "
                    + "\nFavor de intentar más tarde.");
            error("Error al actualizar el usuario", e);
        }
        limpiarInstancia();
        buscarUsuarioCorreo();

        return "/Pantallas/Catalogos/CatalogoUsuarioCorreo.seam";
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
    public void colocaInstancia(XxcofidiUsuarioCorreoTab toInstanciaNueva) { // DMAP Comment : Dead Code Detected - The Following Method has no reference colocaInstancia
        setInstance(toInstanciaNueva);
        if (toInstanciaNueva != null) {
            setId(toInstanciaNueva.getIdUsuarioCorreoPk());
            setClave(EncryptUtil.desencriptarContrasenia(getInstance()
                    .getCveUsuarioCorreo()));
        }
    }

    // Getter's y Setter's autogenerados por la herramienta
    public String getClave() {
        return psClave;
    }

    public void setClave(String psClave) {
        this.psClave = psClave;
    }

}
