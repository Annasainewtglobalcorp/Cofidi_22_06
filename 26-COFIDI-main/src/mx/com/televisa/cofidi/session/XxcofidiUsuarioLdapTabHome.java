/*
 * Project: COFIDI
 * 
 * File: XxcofidiUsuarioLdapTabHome.java
 * 
 * Created on: Marzo 20, 2015 at 16:59
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.session;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import mx.com.televisa.cofidi.commonbd.Commonbd;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioLdapTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;
import mx.com.televisa.cofidi.entity.modelos.ModeloConsultaUsuarioLDAP;
import mx.com.televisa.cofidi.utilities.Constantes;
import mx.com.televisa.cofidi.utilities.EncryptUtil;
import mx.com.televisa.cofidi.utilities.Utils;

import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiUsuarioLdapTab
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
@Name("xxcofidiUsuarioLdapTabHome")
public class XxcofidiUsuarioLdapTabHome extends
        EntityHome<XxcofidiUsuarioLdapTab> {

    // Variable autogenerada por la herramienta
    private static final long         serialVersionUID            = -6068281638210187123L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private ModeloConsultaUsuarioLDAP poModeloConsultaUsuarioLDAP = null;

    @In(value = "#{entityManager}")
    private EntityManager             poEntityManager;
    @In(value = "#{commonbd}")
    private Commonbd                  poCommonbd;
    @In(value = "#{usr}")
    private XxcofidiUsuarioTab        poUsuarioSession;

    private String                    psClave;

    // Metodo autogenerado por la herramienta
    public void setXxcofidiUsuarioLdapTabIdUsuarioLdapPk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiUsuarioLdapTabIdUsuarioLdapPk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiUsuarioLdapTabIdUsuarioLdapPk() {
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiUsuarioLdapTab createInstance() {
        XxcofidiUsuarioLdapTab xxcofidiUsuarioLdapTab =
            new XxcofidiUsuarioLdapTab();
        return xxcofidiUsuarioLdapTab;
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
    public XxcofidiUsuarioLdapTab getDefinedInstance() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getDefinedInstance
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
    public ModeloConsultaUsuarioLDAP getModeloConsUsuarioLDAP() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getModeloConsUsuarioLDAP
        // Se llena el modelo si es nulo
        if (poModeloConsultaUsuarioLDAP == null) {
            buscarUsuarioLdap();
        }
        return poModeloConsultaUsuarioLDAP;
    }

    /**
     * Se crea el query que se le pasa a la función listaUsuariosLdap,
     * y con el resultado se llena el modelo
     * 
     * @return Cadena vacía
     */
    public String buscarUsuarioLdap() {
        poModeloConsultaUsuarioLDAP = new ModeloConsultaUsuarioLDAP(
                poCommonbd.seleccionarUsuariosLdap());

        return Constantes.lsCAD_VACIA;
    }

    /**
     * Se persiste la nueva instancia con estado igual a activo
     * Se limpia la instancia y se vuelve a llenar el modelo
     * 
     * @return Cadena con el nombre de la página para recargarla
     */
    public String altaUsuarioLdap() { // DMAP Comment : Dead Code Detected - The Following Method has no reference altaUsuarioLdap
        info("altaUsuarioLdap: " + getInstance().getNomUsuarioLdap());

        getInstance().setCveUsuarioLdap(
                EncryptUtil.encriptarContrasenia(getClave()));
        if (getXxcofidiUsuarioLdapTabIdUsuarioLdapPk() != null) {
            return actualizarUsuarioLdap();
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
        buscarUsuarioLdap();

        return "/Pantallas/Catalogos/CatalogoUsuarioLDAP.seam";
    }

    /**
     * Se actualiza la instancia
     * 
     * @return Cadena con el nombre de la página para recargarla
     */
    private String actualizarUsuarioLdap() {
        info("actualizarUsuarioLdap: " + getInstance().getIdUsuarioLdapPk());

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
        buscarUsuarioLdap();

        return "/Pantallas/Catalogos/CatalogoUsuarioLDAP.seam";
    }

    /**
     * Se limpia la instancia
     */
    public void limpiarInstancia() {
        setClave(Constantes.lsCAD_VACIA);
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
    public void colocaInstancia(XxcofidiUsuarioLdapTab toInstanciaNueva) { // DMAP Comment : Dead Code Detected - The Following Method has no reference colocaInstancia
        setInstance(toInstanciaNueva);
        if (toInstanciaNueva != null) {
            setId(toInstanciaNueva.getIdUsuarioLdapPk());
            setClave(EncryptUtil.desencriptarContrasenia(getInstance()
                    .getCveUsuarioLdap()));
        }
    }

    /**
     * Desbloquea a todos los usuarios con rol administrador de usuarios y
     * administrador de sistema
     */
    public String desbloquearAdmins() { // DMAP Comment : Dead Code Detected - The Following Method has no reference desbloquearAdmins
        try {
            Query poQryReset = poEntityManager
                    .createNamedQuery("updResetUsrAdmin");
            poQryReset.setParameter("sts", Constantes.loSTS_ACTIVO_OBJ);
            poQryReset.setParameter("fum", new Date());

            int liAfectados = poQryReset.executeUpdate();

            String lsMsg = "Se han reseteado '" + liAfectados
                    + "' usuarios administradores";
            Utils.agregarMensaje(lsMsg, Utils.liINFO);
            lsMsg += ", por el usuario: " + poUsuarioSession.getUserName();
            info(lsMsg);
        } catch (Exception e) {
            error("Error al resetear los usuarios Adminitradores", e);
        }

        return Constantes.lsCAD_VACIA;
    }

    // Getter's y Setter's autogenerados por la herramienta
    public String getClave() {
        return psClave;
    }

    public void setClave(String psClave) {
        this.psClave = psClave;
    }

}
