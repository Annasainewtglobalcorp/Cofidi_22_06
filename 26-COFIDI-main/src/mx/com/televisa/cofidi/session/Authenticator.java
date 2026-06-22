/**
 * Project: COFIDI
 * 
 * File: Authenticator.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.session;

import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;

import mx.com.televisa.cofidi.commonbd.Bitacorabd;
import mx.com.televisa.cofidi.commonbd.Commonbd;
import mx.com.televisa.cofidi.entity.XxcofidiParametroCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioLdapTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioLoginTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;
import mx.com.televisa.cofidi.ldap.LDAP;
import mx.com.televisa.cofidi.utilities.Constantes;
import mx.com.televisa.cofidi.utilities.EncryptUtil;
import mx.com.televisa.cofidi.utilities.SessionListener;
import mx.com.televisa.cofidi.utilities.Utils;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Logger;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Observer;
import org.jboss.seam.annotations.Out;
import org.jboss.seam.log.Log;
import org.jboss.seam.security.Credentials;
import org.jboss.seam.security.Identity;

/**
 * Clase autogenerada por la herramienta como parte de la seguridad,
 * utilizada para validar las credenciales del sistema (login)
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
@Name("authenticator")
public class Authenticator {

    // Variable autogenerada por la herramienta
    @Logger
    private Log                log;

    // Variable autogenerada por la herramienta
    @In(required = false)
    @Out(required = false, scope = ScopeType.SESSION)
    private XxcofidiUsuarioTab usr          = null;
    @In(required = false)
    @Out(required = false, scope = ScopeType.SESSION)
    private List<String>       paOrigenUsr  = null;
    // Variable autogenerada por la herramienta
    @In
    private Identity           identity;
    // Variable autogenerada por la herramienta
    @In
    private Credentials        credentials;

    @In(value = "#{commonbd}")
    private Commonbd           poCommonbd;
    @In(value = "#{entityManager}")
    private EntityManager      poEntityManager;
    private boolean            pbLoginAdmin = false;

    @Observer(Identity.EVENT_POST_AUTHENTICATE)
    public void despues() { // DMAP Comment : Dead Code Detected - The Following Method has no reference despues
        if (!SessionListener.validarSesion(usr.getIdUsuarioPk().intValue())) {
            Utils.agregarMsgFatal("El usuario ya cuenta con una sesión activa, "
                    + "sólo se permite una sesion a la vez");
            identity.unAuthenticate();
        } else {
            // Descomentar para validar el tiempo de inactividad de la sesion
            // ServletContexts instance = ServletContexts.getInstance();
            // HttpServletRequest request = instance.getRequest();
            // HttpSession session = request.getSession();
            // session.setMaxInactiveInterval(4);
        }
    }

    // Metodo generado automaticamente.
    /**
     * Se encarga de validar las credenciales de acceso del usuario (login)
     * 
     * @return true si el usuario acceso correctamente al sistema, false en caso
     *         contrario
     */
    public boolean authenticate() { // DMAP Comment : Dead Code Detected - The Following Method has no reference authenticate
        log.info("authenticating {0}", credentials.getUsername());
        log.info("pbLoginAdmin: " + pbLoginAdmin);

        // Buscar en COFIDI, unicamente por Usuario (Sin contrasenia)
        XxcofidiUsuarioTab loUsuario = poCommonbd
                .seleccionarUsuById(credentials.getUsername());

//        if (loUsuario == null) {
//            // No se encuentra en COFIDI, validar si esta en LDAP
//            String lsUsuarioLdap = buscarEnLDAP();
//            if (!Utils.isNullOrEmpty(lsUsuarioLdap)) {
//                // No se encontro el usuario
//                Utils.agregarMsgError("El usuario de red '"
//                        + credentials.getUsername()
//                        + "', se encuentra ACTIVO, pero no se ha activado "
//                        + "para ésta aplicación, favor de solicitar acceso "
//                        + "al administrador de usuarios");
//            }
//            // Para este caso no se pueden contar los intentos fallidos de
//            // logeo, debido a que se desconoce que usuario es
//            log.info("Usuario Desconocido: " + credentials.getUsername());
//            return false;
//        }
        if (!isEstadoValido(loUsuario)) {
            // No tiene un estatus activo
            validarIntentosFallidos(loUsuario, false);
            return false;
        }
        if (loUsuario.getXxcofidiRolCtTab().getIdRolPk().intValue()
                == Constantes.liROL_AUDITORIA) {
            // Es un usuario de auditoria (Temporal, validar vigencia)
            if (loUsuario.getFecVigencia() == null ||
                    !(loUsuario.getFecVigencia().compareTo(new Date()) >= 0)) {
                // No se encuentra vigente
                Utils.agregarMsgError("El usuario '"
                        + credentials.getUsername()
                        + "', no se encuentra vigente, favor de "
                        + "consultar al administrador");

                validarIntentosFallidos(loUsuario, false);
                return false;
            }
        }
        if (loUsuario.getTipoUsuario() == Constantes.lbUSUARIO_COFIDI) {
            // Para usuarios tipo COFIDI
            if (isConstraseniaValida(loUsuario)) {
                // Es valido, se envia a sesion
                return generarSesion(loUsuario);
            } else {
                // Si no logea se registra el intento fallido
                validarIntentosFallidos(loUsuario, true);
            }
        } else {
            // para usuarios tipo LDAP
            if (validarEnLDAP()) {
                // Si se encuentra en LDAP
                return generarSesion(loUsuario);
            } else {
                // No se encuentra en LDAP
                Utils.agregarMsgError("El usuario y/o password incorrectos!");
                // Se registra el intento fallido
                validarIntentosFallidos(loUsuario, true);
            }
        }

        return false;
    }

    /**
     * Valida el numero de logeos fallidos de un usuario, si se tinen 3
     * intentos fallidos consecutivos, se debera bloquear dicho usuario
     * 
     * @param toUsuario
     * @param tbMostrarMensaje
     * 
     * @return true si se bloqueo el usuario, false en caso contrario
     */
    private boolean validarIntentosFallidos(XxcofidiUsuarioTab toUsuario,
            boolean tbMostrarMensaje) {
        log.info("intentosLogeo: " + toUsuario.getIntentosLogeo());
        boolean lbBloqueado = false;
        Bitacorabd loBitacora = new Bitacorabd();
        loBitacora.insertarEventoBitacora(
                Constantes.lsEVENTO_LOGIN_FALLIDO_USR,
                toUsuario, poEntityManager);

        toUsuario.setIntentosLogeo(toUsuario.getIntentosLogeo() + 1);
        XxcofidiParametroCtTab loParam = poCommonbd.seleccionarParametroById(
                Constantes.loID_INTENTOS_BLOQUEO_USUARIO);
        int liValor = 3; // por defecto 3 intentos
        try {
            liValor = Integer.parseInt(loParam.getValor());
        } catch (NumberFormatException e) {
            // Se queda en el valor por defecto
            liValor = 3;
        }
        if (toUsuario.getIntentosLogeo() >= liValor) {
            if (toUsuario.getXxcofidiEstadoCtTab().getIdEstadoPk().equals(
                    Constantes.loSTS_ACTIVO)) {
                // Se bloquea el usuario y se registra el evento ABC, solo
                // cuando esta activo
                toUsuario.setXxcofidiEstadoCtTab(
                        Constantes.loSTS_BLOQUEADO_OBJ);
                registrarBitacoraABC(Constantes.lsEVENTO_CAMBIO,
                        "BLOQUEADO - " + liValor + " ACCESOS FALLIDOS",
                        toUsuario);
            }
            if (tbMostrarMensaje) {
                Utils.agregarMsgFatal("El usuario '"
                        + Utils.getNombreCompleto(toUsuario)
                        + "', ha sido bloqueado por exceder el número de "
                        + "intentos fallidos de logeo");
            }
            lbBloqueado = true;
        }
        poEntityManager.merge(toUsuario);
        poEntityManager.flush();

        return lbBloqueado;
    }

    /**
     * Valida si la contrasenia que escribio el usuario corresponde con la
     * almacenada en la base de datos
     * 
     * @param toUsuario
     *            Usuario a validar
     * @return true si es una contrasenia valida, false en caso contrario
     */
    private boolean isConstraseniaValida(XxcofidiUsuarioTab toUsuario) {
        // Validar la contrasenia
        if (credentials.getPassword().equals(
                EncryptUtil.desencriptarContrasenia(
                        toUsuario.getCveUsuario()))) {
            return true;
        } else {
            // Esta mal escrita la contraseña
            return false;
        }
    }

    /**
     * Metodo que verifica el estado del usuario, en caso de no estar activo
     * envia un mensaje de error
     * 
     * @param toUsuario
     *            Usuario a validar
     * @return true si es activo, false en caso contrario
     */
    private boolean isEstadoValido(XxcofidiUsuarioTab toUsuario) {

        String lsEstado = null;
        switch (toUsuario.getXxcofidiEstadoCtTab().getIdEstadoPk().intValue()) {
        case 1:// Activo
            return true;
        case 2:// Inactivo
            lsEstado = "Inactivo";
            break;
        case 3:// Bloqueado
            lsEstado = "Bloqueado";
            break;
        case 4:// Baja
            lsEstado = "Baja";
            break;
        case 5:// Bloqueado por inactividad
            lsEstado = "Bloqueado por inactividad";
            break;
        case 6:// Baja por inactividad
            lsEstado = "Baja por inactividad";
            break;
        }
        Utils.agregarMsgError("El usuario '"
                + toUsuario.getUserName()
                + "', se encuentra en estado '" + lsEstado
                + "', favor de verificar con algun administrador");
        return false;
    }

//    /**
//     * Realiza la busqueda de un usuario en ldap por medio del username
//     * 
//     * @return
//     */
//    private String buscarEnLDAP() {
//        log.info("buscarEnLDAP: ");
//        List<XxcofidiUsuarioLdapTab> laUsuariosLdap = poCommonbd
//                .seleccionarUsuariosLdap();
//        LDAP loLdap = null;
//        String lsUsuarioBuscado = null;
//        for(XxcofidiUsuarioLdapTab loUsuarioLdap : laUsuariosLdap) {
//            log.info("buscarEnLDAP, loUsuarioLdap: "
//                    + loUsuarioLdap.getDominio());
//            loLdap = new LDAP(loUsuarioLdap);
//            lsUsuarioBuscado = loLdap
//                    .buscarUsuarioLdap(credentials.getUsername());
//            if (lsUsuarioBuscado != null && !lsUsuarioBuscado.isEmpty()) {
//                // Ya se encontro el usuario
//                break;
//            }
//        }
//        return lsUsuarioBuscado;
//    }

    /**
     * Valida que un usuario se encuentre activo en LDAP, verificando el
     * username y su contraseña
     * 
     * @return
     */
    private boolean validarEnLDAP() {
        log.info("validarEnLDAP: ");
        List<XxcofidiUsuarioLdapTab> laUsuariosLdap = poCommonbd
                .seleccionarUsuariosLdap();
        LDAP loLdap = null;
        for(XxcofidiUsuarioLdapTab loUsuarioLdap : laUsuariosLdap) {
            log.info("validarEnLDAP, loUsuarioLdap: "
                    + loUsuarioLdap.getDominio());

            loUsuarioLdap = new XxcofidiUsuarioLdapTab(loUsuarioLdap);
            loUsuarioLdap.setNomUsuarioLdap(credentials.getUsername());
            loUsuarioLdap.setCveUsuarioLdap(EncryptUtil.encriptarContrasenia(
                    credentials.getPassword()));

            loLdap = new LDAP(loUsuarioLdap);
            if (loLdap.validarUsuario()) {
                // Se encuentro al usuario
                return true;
            }
        }
        return false;
    }

    /**
     * Envia a la sesion el usuario especificado y reinicia los intentos
     * fallidos de logeo del mismo
     * 
     * @param toUsuario
     *            Usuario que se desea enviar a sesion
     */
    private boolean generarSesion(XxcofidiUsuarioTab toUsuario) {
        switch (toUsuario.getXxcofidiRolCtTab().getIdRolPk().intValue()) {
        case Constantes.liROL_ADMIN_USUARIO:
        case Constantes.liROL_ADMIN_SISTEMA:
            if (!pbLoginAdmin) {
                // validar si es administrador, no permitir generar la sesion y
                // registrar el intento fallido
                validarIntentosFallidos(toUsuario, false);
                Utils.agregarMsgFatal("El usuario '"
                        + Utils.getNombreCompleto(toUsuario)
                        + "' no tiene permiso para accesar en esta sección");
                return false;
            }
            break;
        case Constantes.liROL_CONSULTA:
        case Constantes.liROL_AUDITORIA:
            if (pbLoginAdmin) {
                // validar si NO es administrador, no permitir generar la sesion
                // y registrar el intento fallido
                validarIntentosFallidos(toUsuario, false);
                Utils.agregarMsgFatal("El usuario '"
                        + Utils.getNombreCompleto(toUsuario)
                        + "' no tiene permiso para accesar en esta sección");
                return false;
            }
            break;
        }

        toUsuario.setIntentosLogeo(0);
        poEntityManager.merge(toUsuario);
        poEntityManager.flush();

        usr = toUsuario;

        log.info("Status: " + usr.getXxcofidiEstadoCtTab().getEstado());
        identity.addRole(usr.getXxcofidiRolCtTab().getRol());

        // Buscar los origenes relacionados al usuario
        paOrigenUsr = poCommonbd.seleccionarOrigenesUsuarioFacturas(usr);

        // Registrar eventos correspondientes
        registrarEventos();
        return true;
    }

    /**
     * Registra los eventos del usuario en la bitacora y en ultimo login al
     * ingresar correctamente al sistema
     */
    private void registrarEventos() {

        // INSERTAR LOGIN EN XXCOFIDI_BITACORA_TAB
        Bitacorabd loBitacora = new Bitacorabd();
        loBitacora.insertarEventoBitacora(Constantes.lsEVENTO_LOGIN_USR,
                usr, poEntityManager);

        // INSERTAR ULTIMO LOGIN EN XXCOFIDI_USUARIO_LOGIN_TAB
        XxcofidiUsuarioLoginTab loUserLogin = poCommonbd
                .seleccionarUsrLoginByUsu(usr);
        try {
            if (loUserLogin == null) {
                // Insertar el registro
                loUserLogin = new XxcofidiUsuarioLoginTab();
                loUserLogin.setFecUltimoLogeo(new Date());
                loUserLogin.setXxcofidiUsuarioTab(usr);
                this.poEntityManager.persist(loUserLogin);
            } else {
                // actualizar el registro existente
                loUserLogin.setFecUltimoLogeo(new Date());
                this.poEntityManager.merge(loUserLogin);
            }
            this.poEntityManager.flush();
        } catch (Exception e) {
            log.error("Error al registrarEventos: ", e);
        }
    }

    /**
     * Envia a registrar el evento especificado
     * 
     * @param tsEvento
     *            Evento ABC a registrar
     * @param tsDescripcion
     *            Descripcion del evento registrado
     * @param toUsuarioAfectado
     *            Usuario afectado por la operacion
     */
    private void registrarBitacoraABC(String tsEvento, String tsDescripcion,
            XxcofidiUsuarioTab toUsuarioAfectado) {
        log.info("EVENTO: " + tsDescripcion);
        Bitacorabd loBitacora = new Bitacorabd();
        loBitacora.insertarEventoABC(tsEvento, tsDescripcion,
                null, toUsuarioAfectado, poEntityManager);
    }

    // getters y setters generados automaticamente
    public boolean isPbLoginAdmin() { // DMAP Comment : Dead Code Detected - The Following Method has no reference isPbLoginAdmin
        return pbLoginAdmin;
    }

    public void setPbLoginAdmin(boolean pbLoginAdmin) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPbLoginAdmin
        this.pbLoginAdmin = pbLoginAdmin;
    }

}
