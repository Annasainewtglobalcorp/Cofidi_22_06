/*
 * Project: COFIDI
 * 
 * File: VigenciaUsuarios.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.utilities;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import mx.com.televisa.cofidi.commonbd.Bitacorabd;
import mx.com.televisa.cofidi.commonbd.Commonbd;
import mx.com.televisa.cofidi.entity.XxcofidiHistoricoClaveTab;
import mx.com.televisa.cofidi.entity.XxcofidiParametroCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiRolCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioCorreoTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioLoginTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;

import org.apache.log4j.Logger;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;

/*
 * Implementación de los metodos para validacion de actividad de los usuarios
 * 
 * @author ItWeb / Ramsses Solis Hernandez
 * 
 * Procesos de BAJA y BLOQUEO por inactividad, asi como notificaciones previas
 * a estos procesos, y validacion de cambio de contrasenia.
 * 
 * @version 1.0.0
 * 
 * @date Marzo 12, 2015 at 16:17
 */
@Name("vigencias")
public class VigenciaUsuarios implements Serializable {

    // Variable autogenerada por la herramienta
    private static final long serialVersionUID = 3581299292529379391L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID

    private static final Logger poLOGGER = Logger.getLogger(
                                                 VigenciaUsuarios.class);

    @In(value = "#{commonbd}", create = true)
    private Commonbd            poCommonbd;

    /**
     * Método que BLOQUEA y da de BAJA a usuarios por inactividad
     * 
     * @param toEm
     */
    public void revisionAutomaticaVigenciaUsuarios(EntityManager toEm) { // DMAP Comment : Dead Code Detected - The Following Method has no reference revisionAutomaticaVigenciaUsuarios

        /**
         * -------------1.- LEER PARAMETROS
         * Dias para bloqueo
         * Dias para baja
         * 
         */
        int liDiasBloqueo = 0;
        int liDiasBaja = 0;
        String lsMensajeBloqueo = "";
        String lsMensajeBaja = "";
        String lsCorreoAdminUsuarios = "";

        /**
         * BLOQUEO
         */

        liDiasBloqueo = obtenerParamentroEntero(
                Constantes.loID_DIAS_BLOQUEO_INACTIVIDAD, toEm);
        lsMensajeBloqueo = obtenerParamentroCadena(
                Constantes.loID_MSJE_BLOQUEO_INACTIVIDAD, toEm);
        lsCorreoAdminUsuarios = obtenerParamentroCadena(
                Constantes.loID_MAIL_NOTIFICACIONES, toEm);

        /**
         * BAJA
         */
        liDiasBaja = obtenerParamentroEntero(
                Constantes.loID_DIAS_BAJA_INACTIVIDAD, toEm);
        lsMensajeBaja = obtenerParamentroCadena(
                Constantes.loID_MSJE_BAJA_INACTIVIDAD, toEm);

        poLOGGER.info("BLOQUEO: " + liDiasBloqueo + "\t" + lsMensajeBloqueo);
        poLOGGER.info("BAJA: " + liDiasBaja + "\t" + lsMensajeBaja);

        /**
         * 2.- FECHAS
         */

        Date ltFechaActual = new Date();
        Date ltFechaBloqueo = Utils.obtenerFechaNDiasAntes(ltFechaActual,
                liDiasBloqueo);
        Date ltFechaBaja = Utils.obtenerFechaNDiasAntes(ltFechaActual,
                liDiasBaja);

        poLOGGER.info("Fecha actual: "
                + Utils.formatearFecha(ltFechaActual, Utils.liDD_MM_YYYY));
        poLOGGER.info("Fecha bloque: "
                + Utils.formatearFecha(ltFechaBloqueo, Utils.liDD_MM_YYYY));
        poLOGGER.info("Fecha baja: "
                + Utils.formatearFecha(ltFechaBaja, Utils.liDD_MM_YYYY));

        /**
         * 3.- PROCESO DE CAMBIOS DE ESTATUS A BLOQUE Y BAJA POR INACTIVIDAD
         */
        poLOGGER.info("***************BLOQUEO POR INACTIVIDAD***************");
        bloqueoPorInactividad(ltFechaBloqueo, lsMensajeBloqueo,
                lsCorreoAdminUsuarios, toEm);
        poLOGGER.info("****************************************************");

        poLOGGER.info("***************BAJA POR INACTIVIDAD***************");
        bajaPorInactividad(ltFechaBaja, lsMensajeBaja, lsCorreoAdminUsuarios,
                toEm);
        poLOGGER.info("****************************************************");

    }

    /**
     * Método que notifica via e-mail que el usuario será bloquedado o dado de
     * baja
     * 
     * @param toEm
     */
    public void notificacionAutomaticaVigecia(EntityManager toEm) { // DMAP Comment : Dead Code Detected - The Following Method has no reference notificacionAutomaticaVigecia

        /**
         * -------------1.- LEER PARAMETROS
         * Dias para bloqueo
         * Dias para baja
         * Mensaje previo a bloque
         * Mensaje previo a baja
         * Dias previos a enviar mensaje bloqueo
         * Dias previos a enviar mensaje baja
         * 
         */
        int liDiasBloqueo = 0;
        int liDiasBaja = 0;
        String lsMensajeNotificacionABloqueo = "";
        String lsMensajeNotificacionABaja = "";
        int liDiasPrevioABloqueo = 0;
        int liDiasPrevioABaja = 0;

        /**
         * BLOQUEO
         */

        liDiasBloqueo = obtenerParamentroEntero(
                Constantes.loID_DIAS_BLOQUEO_INACTIVIDAD, toEm);
        liDiasPrevioABloqueo = obtenerParamentroEntero(
                Constantes.loID_DIAS_NOTIFICACION_BLOQUEO_INACTIVIDAD, toEm);
        lsMensajeNotificacionABloqueo = "SE LE NOTIFICA QUE EL USUARIO"
                + " SERÁ BLOQUEADO";

        /**
         * BAJA
         */
        liDiasBaja = obtenerParamentroEntero(
                Constantes.loID_DIAS_BAJA_INACTIVIDAD, toEm);
        liDiasPrevioABaja = obtenerParamentroEntero(
                Constantes.loID_DIAS_NOTIFICACION_BAJA_INACTIVIDAD, toEm);
        lsMensajeNotificacionABaja = "SE LE NOTIFICA QUE EL USUARIO"
                + " SERÁ DADO DE BAJA";

        poLOGGER.info("BLOQUEO en: " + liDiasBloqueo + " dias\t"
                + lsMensajeNotificacionABloqueo);
        poLOGGER.info("BAJA en : " + liDiasBaja + " dias\t"
                + lsMensajeNotificacionABaja);

        /**
         * 2.- FECHAS
         */

        Date ltFechaActual = new Date();
        Date ltFechaNotBloqueo = Utils.obtenerFechaNDiasAntes(ltFechaActual,
                liDiasBloqueo - liDiasPrevioABloqueo);
        Date ltFechaNotBaja = Utils.obtenerFechaNDiasAntes(ltFechaActual,
                liDiasBaja - liDiasPrevioABaja);

        poLOGGER.info("Fecha actual:"
                + Utils.formatearFecha(ltFechaActual, Utils.liDD_MM_YYYY));
        poLOGGER.info("Fecha notifBloqueo: "
                + Utils.formatearFecha(ltFechaNotBloqueo, Utils.liDD_MM_YYYY));
        poLOGGER.info("Fecha notifBaja: "
                + Utils.formatearFecha(ltFechaNotBaja, Utils.liDD_MM_YYYY));

        /**
         * 3.- PROCESO DE AVISO PREVIO A BLOQUEO O BAJA
         */

        notificacionProximoBloqueoPorInactividad(ltFechaNotBloqueo,
                lsMensajeNotificacionABloqueo, toEm);

        notificacionProximaBajaPorInactividad(ltFechaNotBaja,
                lsMensajeNotificacionABaja, toEm);

    }

    /**
     * Método que revisa la contrasenia haya sido cambiada en cierto tiempo,
     * de no ser así actualiza el campo CAMBIAR_CONTRASENIA para que se pida
     * cambiar la contrasenia
     * 
     * @param toEm
     */
    public void revisionAutomaticaVigenciaContrasenia(EntityManager toEm) { // DMAP Comment : Dead Code Detected - The Following Method has no reference revisionAutomaticaVigenciaContrasenia

        /**
         * -------------1.- LEER PARAMETROS
         * Dias para solicitar cambio de contrasenia
         * 
         */
        int liDiasSolCambioContrasenia = 0;

        liDiasSolCambioContrasenia = obtenerParamentroEntero(
                Constantes.loID_DIAS_CAMBIO_CONTRASENA, toEm);

        poLOGGER.info("Dias cambio password: "
                + liDiasSolCambioContrasenia + " dias");

        /**
         * 2.- FECHAS
         */

        Date ltFechaActual = new Date();
        Date ltFechaCambioContrasenia = Utils.obtenerFechaNDiasAntes(
                ltFechaActual, liDiasSolCambioContrasenia);

        poLOGGER.info("Fecha actual:"
                + Utils.formatearFecha(ltFechaActual, Utils.liDD_MM_YYYY));
        poLOGGER.info("Fecha cambio contraenia: "
                + Utils.formatearFecha(ltFechaCambioContrasenia,
                        Utils.liDD_MM_YYYY));

        /**
         * 3.- PROCESO DE CAMBIOS DE ESTATUS A BLOQUE Y BAJA POR INACTIVIDAD
         */
        poLOGGER.info("***************CAMBIAR CONTRASEÑA***************");
        cambioContrasenia(ltFechaCambioContrasenia, toEm);
        poLOGGER.info("****************************************************");

    }

    /***
     * Metodo para obtener un parametro tipo int de la tabla de parametros
     * 
     * @param toIdParametro
     *            Id del parametro en la base de datos
     * 
     * @param toEntityManager
     * 
     * 
     * @return
     */
    @SuppressWarnings("unchecked")
    public int obtenerParamentroEntero(BigDecimal toIdParametro,
            EntityManager toEntityManager) {
        int liIntParam = 0;

        try {
            Query loQryHqlDias = toEntityManager.createNamedQuery(
                    "selParametroById").setParameter(1, 
                            new XxcofidiParametroCtTab(toIdParametro));
            List<XxcofidiParametroCtTab> laDias =
                new ArrayList<XxcofidiParametroCtTab>();
            laDias = loQryHqlDias.setMaxResults(1).getResultList();

            if (!laDias.isEmpty()) {
                liIntParam = Integer.parseInt(laDias.get(0).getValor());
            } else {
                liIntParam = -1;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return liIntParam;
    }

    /***
     * Metodo para obtener un parametro tipo String de la tabla de parametros
     * 
     * @param toIdParametro
     *            Id del parametro en la base de datos
     * 
     * @param toEntityManager
     * 
     * 
     * @return
     */
    @SuppressWarnings("unchecked")
    public String obtenerParamentroCadena(BigDecimal toIdParametro,
            EntityManager toEntityManager) {
        String lsStringParam = "";

        try {
            Query loQryHqlDias = toEntityManager.createNamedQuery(
                    "selParametroById").setParameter(1, 
                            new XxcofidiParametroCtTab(toIdParametro));
            List<XxcofidiParametroCtTab> laMensajes =
                new ArrayList<XxcofidiParametroCtTab>();
            laMensajes = loQryHqlDias.setMaxResults(1).getResultList();

            if (!laMensajes.isEmpty()) {
                lsStringParam = laMensajes.get(0).getValor();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lsStringParam;
    }

    /**
     * Método que revisa los usuarios que han pasado tiempo sin actividad y que
     * seran bloqueados.
     * 
     * @param ttFecha
     *            Fecha de corte para la busqueda
     * @param tsMensaje
     *            Cuerpo del mensaje de correo
     * @param tsMailAdministrador
     *            Direccion de correo electronico del administrador
     * @param toEntityManager
     */
    @SuppressWarnings("unchecked")
    public void bloqueoPorInactividad(Date ttFecha, String tsMensaje,
            String tsMailAdministrador, EntityManager toEntityManager) {
        poLOGGER.info("bloqueoPorInactividad");
        String lsAsunto = "";
        List<XxcofidiUsuarioLoginTab> laUsrLogList =
            new ArrayList<XxcofidiUsuarioLoginTab>();
        try {
            Query loQryUsrLog = toEntityManager
                    .createNamedQuery("selUsrLoginUltimoLoginBefore");
            laUsrLogList = loQryUsrLog.setParameter("fecha", ttFecha)
                    .getResultList();

            for(XxcofidiUsuarioLoginTab loUsrLog : laUsrLogList) {
                if (loUsrLog.getXxcofidiUsuarioTab().getXxcofidiEstadoCtTab()
                        .getIdEstadoPk()
                        .compareTo(Constantes.loSTS_ACTIVO) == 0) {

                    // Es estatus 1(activo)
                    // Se cambia ESTaTUS
                    poLOGGER.info(loUsrLog.getXxcofidiUsuarioTab()
                            .getUserName());
                    poLOGGER.info(loUsrLog.getXxcofidiUsuarioTab()
                            .getCveUsuario());
                    poLOGGER.info(loUsrLog.getFecUltimoLogeo());

                    loUsrLog.getXxcofidiUsuarioTab().setXxcofidiEstadoCtTab(
                            Constantes.loSTS_BLOQUEDO_POR_INACTIVIDAD_OBJ);

                    toEntityManager.merge(loUsrLog.getXxcofidiUsuarioTab());
                    toEntityManager.flush();

                    // Envio de CORREOS
                    lsAsunto = "BLOQUEO DE USUARIO: "
                            + loUsrLog.getXxcofidiUsuarioTab().getCveUsuario()
                            + " POR INACTIVIDAD";
                    // Enviar mail de bloqueo a usuario
                    enviarMailNotificiacion(loUsrLog.getXxcofidiUsuarioTab()
                            .getCorreoElectronico(), tsMensaje, lsAsunto);
                    // Enviar mail de bloqueo a adminidtrador de usuarios
                    enviarMailNotificiacion(tsMailAdministrador, tsMensaje,
                            lsAsunto);

                    // Bitacora ABC Inserta en bitacoraevento abc CAMBIO-BLOQUEO
                    // POR INACTIVIDAD
                    Bitacorabd loBitacora = new Bitacorabd();
                    loBitacora.insertarEventoABC(Constantes.lsEVENTO_CAMBIO,
                            "BLOQUEO POR INACTIVIDAD", null,
                            loUsrLog.getXxcofidiUsuarioTab(), toEntityManager);

                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Método que revisa los usuarios que han pasado tiempo sin actividad y que
     * seran dados de baja.
     * 
     * @param ttFecha
     *            Fecha de corte para la busqueda
     * @param tsMensaje
     *            Cuerpo del mensaje de correo
     * @param tsMailAdministrador
     *            Direccion de correo electronico del administrador
     * @param toEntityManager
     */
    @SuppressWarnings("unchecked")
    public void bajaPorInactividad(Date ttFecha, String tsMensaje,
            String tsMailAdministrador, EntityManager toEntityManager) {
        poLOGGER.info("bajaPorInactividad");
        String lsAsunto = "";
        List<XxcofidiUsuarioLoginTab> laUsrLogList =
            new ArrayList<XxcofidiUsuarioLoginTab>();
        try {
            Query loQryUsrLog = toEntityManager
                    .createNamedQuery("selUsrLoginUltimoLoginBefore");
            laUsrLogList = loQryUsrLog.setParameter("fecha", ttFecha)
                    .getResultList();
            for(XxcofidiUsuarioLoginTab loUsrLog : laUsrLogList) {
                if (loUsrLog.getXxcofidiUsuarioTab().getXxcofidiEstadoCtTab()
                        .getIdEstadoPk()
                        .compareTo(
                                Constantes.loSTS_BAJA_POR_INACTIVIDAD) == 0) {

                    poLOGGER.info(loUsrLog.getXxcofidiUsuarioTab()
                            .getUserName());
                    poLOGGER.info(loUsrLog.getFecUltimoLogeo());
                    loUsrLog.getXxcofidiUsuarioTab().setXxcofidiEstadoCtTab(
                            Constantes.loSTS_BAJA_POR_INACTIVIDAD_OBJ);

                    toEntityManager.merge(loUsrLog.getXxcofidiUsuarioTab());
                    toEntityManager.flush();

                    lsAsunto = "BAJA DE USUARIO: "
                            + loUsrLog.getXxcofidiUsuarioTab().getCveUsuario()
                            + " POR INACTIVIDAD";
                    // Enviar mail de baja a administrador de usuarios
                    enviarMailNotificiacion(tsMailAdministrador, tsMensaje,
                            lsAsunto);

                    // Inserta en bitacoraevento abc BAJA-BAJA POR INACTIVIDAD
                    Bitacorabd loBitacora = new Bitacorabd();
                    loBitacora.insertarEventoABC(Constantes.lsEVENTO_BAJA,
                            "BAJA POR INACTIVIDAD", null,
                            loUsrLog.getXxcofidiUsuarioTab(), toEntityManager);

                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /***
     * Metodo que notifica a los usuarios que estan proximos a ser bloquedos
     * 
     * @param ttFecha
     *            Fecha de corte para la busqueda
     * @param tsMensaje
     *            Cuerpo del mensaje de correo
     * @param toEntityManager
     */
    @SuppressWarnings("unchecked")
    public void notificacionProximoBloqueoPorInactividad(Date ttFecha,
            String tsMensaje, EntityManager toEntityManager) {
        poLOGGER.info("notificacionProximoBloqueoPorInactividad");
        List<XxcofidiUsuarioLoginTab> laUsrLogList =
            new ArrayList<XxcofidiUsuarioLoginTab>();
        try {
            Query loQryUsrLog = toEntityManager
                    .createNamedQuery("selUsrLoginUltimoLoginBefore");
            laUsrLogList = loQryUsrLog.setParameter("fecha", ttFecha)
                    .getResultList();

            for(XxcofidiUsuarioLoginTab loUsrLog : laUsrLogList) {
                if (loUsrLog.getXxcofidiUsuarioTab().getXxcofidiEstadoCtTab()
                        .getIdEstadoPk().compareTo(
                                Constantes.loSTS_ACTIVO) == 0) {

                    // Es estatus 1(activo)

                    // Enviar mail de bloqueo
                    enviarMailNotificiacion(loUsrLog.getXxcofidiUsuarioTab()
                            .getCorreoElectronico(), tsMensaje,
                            "BLOQUEO DE USUARIO POR INACTIVIDAD PRÓXIMO");

                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /***
     * Metodo que notifica a los usuarios que estan proximos a ser dados de baja
     * 
     * @param ttFecha
     *            Fecha de corte para la busqueda
     * @param tsMensaje
     *            Mensaje del correo
     * @param toEntityManager
     */
    @SuppressWarnings("unchecked")
    public void notificacionProximaBajaPorInactividad(Date ttFecha,
            String tsMensaje, EntityManager toEntityManager) {
        poLOGGER.info("notificacionProximaBajaPorInactividad");
        List<XxcofidiUsuarioLoginTab> laUsrLogList =
            new ArrayList<XxcofidiUsuarioLoginTab>();
        try {
            Query loQryUsrLog = toEntityManager
                    .createNamedQuery("selUsrLoginUltimoLoginBefore");
            laUsrLogList = loQryUsrLog.setParameter("fecha", ttFecha)
                    .getResultList();

            for(XxcofidiUsuarioLoginTab loUsrLog : laUsrLogList) {

                if (loUsrLog.getXxcofidiUsuarioTab().getXxcofidiEstadoCtTab()
                        .getIdEstadoPk()
                        .compareTo(Constantes.
                                loSTS_BLOQUEDO_POR_INACTIVIDAD) == 0) {
                    // Enviar mail de baja proxima
                    enviarMailNotificiacion(loUsrLog.getXxcofidiUsuarioTab()
                            .getCorreoElectronico(), tsMensaje,
                            "BAJA DE USUARIO POR INACTIVIDAD PRÓXIMO");

                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /***
     * Metodo que envia un correo electronico con la informacion de los
     * parametros dados
     * 
     * @param tsPara
     *            Destinatario del correo
     * @param tsMensaje
     *            Cuerpo del mensaje del correo
     * @param tsAsunto
     *            Asunto del correo
     */
    public void enviarMailNotificiacion(String tsPara, String tsMensaje,
            String tsAsunto) {
        poLOGGER.info("Enviando correo a:" + tsPara + " con asunto:"
                + tsAsunto);
        List<XxcofidiUsuarioCorreoTab> laUsuariosCorreo = poCommonbd
                .seleccionarUsuariosCorreo();

        if (laUsuariosCorreo.isEmpty()) {
            return;
        }
        XxcofidiUsuarioCorreoTab loUsuarioCorreo = laUsuariosCorreo.get(0);
        Mailer loMailer = new Mailer();
        loMailer.setCorreo(tsPara);
        loMailer.setAsunto(tsAsunto);
        loMailer.setCuerpo(tsMensaje);
        loMailer.enviarCorreo(loUsuarioCorreo);

    }

    /**
     * Metodo que valida si el usuario ha cambiado su contraseña en un tiempo
     * dado, y de no ser así cambia el campo CAMBIAR_CONTRASENIA a true para que
     * se solicite dicho cambio. Aplica para usuario tipo COFIDI
     * 
     * @param ttFecha
     *            Fecha N dias anterior.
     * 
     */
    @SuppressWarnings("unchecked")
    public void cambioContrasenia(Date ttFecha, EntityManager toEntityManager) {
        poLOGGER.info("cambioContraseña");
        List<XxcofidiHistoricoClaveTab> laHistClaveList =
            new ArrayList<XxcofidiHistoricoClaveTab>();
        try {
            Query loConsultaUsrLog = toEntityManager
                    .createNamedQuery("selHistoricoClaveByUltimaFechaBefore");
            laHistClaveList = loConsultaUsrLog.setParameter("fecha", ttFecha)
                    .getResultList();

            for(XxcofidiHistoricoClaveTab loHistClve : laHistClaveList) {

                if (loHistClve.getXxcofidiUsuarioTab().getXxcofidiEstadoCtTab()
                        .getIdEstadoPk().compareTo(Constantes.loSTS_ACTIVO) == 0
                        && loHistClve.getXxcofidiUsuarioTab().getTipoUsuario()
                        && !loHistClve.getXxcofidiUsuarioTab()
                                .getCambiarContrasenia()) {

                    // Es estatus 1(activo)

                    poLOGGER.info(loHistClve.getXxcofidiUsuarioTab()
                            .getIdUsuarioPk());
                    poLOGGER.info(loHistClve.getXxcofidiUsuarioTab()
                            .getCveUsuario());
                    poLOGGER.info(loHistClve.getFecMovimiento());

                    loHistClve.getXxcofidiUsuarioTab().setCambiarContrasenia(
                            true);

                    toEntityManager.merge(loHistClve.getXxcofidiUsuarioTab());
                    toEntityManager.flush();

                    // Inserta en bitacoraevento abc BAJA- INACTIVO POR FECHA DE
                    // VIGENCIA
                    Bitacorabd loBitacora = new Bitacorabd();
                    loBitacora
                            .insertarEventoABC(
                                    Constantes.lsEVENTO_CAMBIO,
                                    "CAMBIO DE CONTRASEÑA EN EL SIGUIENTE "
                                            + "INICIO DE SESION",
                                    null,
                                    loHistClve.getXxcofidiUsuarioTab(),
                                    toEntityManager);

                }

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /***
     * 
     * Metodo que valida si los usuarios con rol Auditoria estan en vigencia. Si
     * la fecha de vigencia ya no es valida pone el estatus del usuario como
     * INACTIVO
     * 
     * @param toEntityManager
     */
    @SuppressWarnings("unchecked")
    public void validarFechaVigenciaUsuariosAuditoria( // DMAP Comment : Dead Code Detected - The Following Method has no reference validarFechaVigenciaUsuariosAuditoria
            EntityManager toEntityManager) {

        List<XxcofidiUsuarioTab> laUsrList =
            new ArrayList<XxcofidiUsuarioTab>();

        try {
            Query loConsultaUsrByRol = toEntityManager
                    .createNamedQuery("selUsuByRol");

            XxcofidiRolCtTab loRol = new XxcofidiRolCtTab();
            loRol.setIdRolPk(BigDecimal.valueOf(Constantes.liROL_AUDITORIA));

            laUsrList = loConsultaUsrByRol.setParameter(1, loRol)
                    .getResultList();

            for(XxcofidiUsuarioTab loUsr : laUsrList) {
                // Preguntar a roman si aplica validacion de estautsACTIVO
                if (Constantes.loSTS_ACTIVO == loUsr.getXxcofidiEstadoCtTab()
                        .getIdEstadoPk()) {
                    // Si esta activo validar vigencia de fecha

                    if (loUsr.getFecVigencia() == null
                            || !(loUsr.getFecVigencia().
                                    compareTo(new Date()) >= 0)) {
                        // INACTIVO - POR FECHA DE VIGENCIA
                        loUsr.setXxcofidiEstadoCtTab(
                                Constantes.loSTS_INACTIVO_OBJ);

                        toEntityManager.merge(loUsr);
                        toEntityManager.flush();

                        // Inserta en bitacoraevento abc BAJA- INACTIVO POR
                        // FECHA DE VIGENCIA
                        Bitacorabd loBitacora = new Bitacorabd();
                        loBitacora.insertarEventoABC(Constantes.lsEVENTO_BAJA,
                                "INACTIVO - POR FECHA DE VIGENCIA", null,
                                loUsr, toEntityManager);

                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
