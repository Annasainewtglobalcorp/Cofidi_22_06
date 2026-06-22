/**
 * Project: COFIDI
 * 
 * File: Bitacorabd.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.commonbd;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.EntityManager;

import mx.com.televisa.cofidi.entity.XxcofidiBitacoraTab;
import mx.com.televisa.cofidi.entity.XxcofidiHistoricoUsuarioTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;
import mx.com.televisa.cofidi.utilities.IpUtils;
import mx.com.televisa.cofidi.utilities.Utils;

import org.apache.log4j.Logger;

/**
 * Implementacion de metodos que registran los distintos movimientos realizados
 * por los usuarios dentro del sistema
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
public class Bitacorabd implements Serializable {

    // Variable autogenerada por la herramienta
    private static final long   serialVersionUID = -7270151394490882485L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER         = Logger.getLogger(
                                                         Bitacorabd.class);

    // Constructor de la clase
    public Bitacorabd() {
    }

    /**
     * Metodo que registra un evento en la bitacora
     * 
     * @param tsEvento
     *            Descripcion del evento que se desea registrar
     * @param toUsuario
     *            Usuario que realizó dicho evento
     * @param toEntityManager
     *            Manejador de Entities
     */
    public void insertarEventoBitacora(String tsEvento, // DMAP Comment : Dead Code Detected - The Following Method has no reference insertarEventoBitacora
            XxcofidiUsuarioTab toUsuario, EntityManager toEntityManager) {

        // INSERTAR EN XXCOFIDI_BITACORA_TAB
        try {
            XxcofidiBitacoraTab loBitacora = new XxcofidiBitacoraTab();
            loBitacora.setEvento(tsEvento);
            loBitacora.setFecEvento(new Date());
            loBitacora.setXxcofidiUsuarioTab(toUsuario);

            toEntityManager.persist(loBitacora);
            toEntityManager.flush();

        } catch (Exception e) {
            poLOGGER.error("Error al insertar en la bitacora: ", e);
        }
    }

    /**
     * Reistra un evento ABC de usuario en el historico de seguridad del sistema
     * 
     * @param tsEvento
     *            Evento a registrar
     * @param tsDescripcion
     *            Descripcion del evento a registrar
     * @param toUsuarioMovimiento
     *            Usuario que realizó el movimiento, o null si el movimiento es
     *            realizado automaticamente por el sistema COFIDI
     * @param toUsuarioAfectado
     *            Usuario que será afectado por el movimiento
     * @param toEntityManager
     *            Manejador de Entities
     */
    public void insertarEventoABC(String tsEvento, // DMAP Comment : Dead Code Detected - The Following Method has no reference insertarEventoABC
            String tsDescripcion,
            XxcofidiUsuarioTab toUsuarioMovimiento,
            XxcofidiUsuarioTab toUsuarioAfectado,
            EntityManager toEntityManager) {
        try {
            XxcofidiHistoricoUsuarioTab loHistUsu = null;
            loHistUsu = new XxcofidiHistoricoUsuarioTab();
            loHistUsu.setTipoAbc(tsEvento);
            loHistUsu.setDesMovimiento(tsDescripcion);
            loHistUsu.setFecMovimiento(new Date());
            if (toUsuarioMovimiento == null) {
                // Sino hay usuario de movimiento, entonces es COFIDI
                loHistUsu.setUserNameMovimiento("COFIDI");
            } else {
                loHistUsu.setXxcofidiUsuarioTabByIdUsuarioMovimientoFk(
                        toUsuarioMovimiento);
                loHistUsu.setUserNameMovimiento(toUsuarioMovimiento
                        .getUserName());
            }
            loHistUsu.setXxcofidiUsuarioTabByIdUsuarioAfectadoFk(
                    toUsuarioAfectado);
            loHistUsu.setUserNameAfectado(toUsuarioAfectado.getUserName());
            loHistUsu
                    .setNomAfectado(Utils.getNombreCompleto(toUsuarioAfectado));
            loHistUsu.setIpOrigen(IpUtils.getIpFromRequest());

            toEntityManager.persist(loHistUsu);
            toEntityManager.flush();

        } catch (Exception e) {
            poLOGGER.error("Error en insertarEventoABC: ", e);
        }
    }

}
