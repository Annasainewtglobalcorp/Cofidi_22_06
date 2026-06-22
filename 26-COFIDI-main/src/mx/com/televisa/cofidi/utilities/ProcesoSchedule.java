/*
 * Project: COFIDI
 * 
 * File: ProcesoSchedule.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.utilities;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Schedule;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.PersistenceUnit;
import javax.persistence.Query;

import mx.com.televisa.cofidi.entity.XxcofidiBitacoraTab;
import mx.com.televisa.cofidi.entity.XxcofidiOrigenCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiPacCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiParametroCtTab;

import org.apache.log4j.Logger;

/*
 * Implementación de bean de sesion para procesos automaticos
 * 
 * @author ItWeb / Ramsses Solis Hernandez
 * 
 * Se hace uso del shceduled de EJB para programar las tareas automaticas.
 * 
 * @version 1.0.0
 * 
 * @date Marzo 12, 2015 at 16:17
 */

/**
 * Session Bean implementation class ProcesoSchedule
 */
@Stateless
public class ProcesoSchedule {

	// Variable autogenerada por la herramienta
    @PersistenceUnit
    private EntityManagerFactory entityManagerFactory;

    private static final Logger poLOGGER = Logger.getLogger(
                                                 ProcesoSchedule.class);

    /**
     * Default constructor. Autogenerado
     */
    public ProcesoSchedule() {
    }

    // 25 para Desarrollo y 6 para Produccion
//    @Schedule(minute = "*/2", hour = "*")
     @Schedule(minute = "*/6", hour = "*")
    /**
     * Metodo que hace la carga de facturas. Lee los parametros de la base de
     * datos donde se especifican las rutas donde se cargaran las facturas.
     */
    public void cargaContinua() { // DMAP Comment : Dead Code Detected - The Following Method has no reference cargaContinua
        poLOGGER.info("ProcesoSchedule.cargaContinua, INICIO: " + new Date());

        if (Cargas.isPbCargaEnEjecucion()) {
            // Para evitar que se ejecute 2 veces el proceso
            poLOGGER.info("Ya hay un proceso de carga en marcha");
            return;
        }

        EntityManager loEm = entityManagerFactory.createEntityManager();
        if (loEm == null || !loEm.isOpen()) {
            poLOGGER.info("entityManager null y/o close");
            // Se indica que NO hay un proceso de carga ejecutandose
            Cargas.setPbCargaEnEjecucion(false);
            // No se puede ejecutar sino hay conexion a la BD
            return;
        }

        // Se indica que comienza el proceso de carga
        Cargas.setPbCargaEnEjecucion(true);

        /**
         * -------------1.- LEER PARAMETROS Ruta raiz Pac activo
         */
        // RUTA RAIZ
        String lsRootPath = leerRootPath(loEm);

        // PAC's
        List<XxcofidiPacCtTab> laListPac = leerPACs(loEm);

        try {
            // ORIGENES
            List<XxcofidiOrigenCtTab> laListOrigen = leerOrigenes(loEm);

            if (lsRootPath != null && laListPac != null && !laListPac.isEmpty()
                    && laListOrigen != null && !laListOrigen.isEmpty()) {

                for (XxcofidiPacCtTab loPac : laListPac) {

                    for (XxcofidiOrigenCtTab loOrigen : laListOrigen) {

                        /**
                         * ---------2.- EJECUTAR PROCESO DE CARGA
                         */
                        Cargas loCargas = new Cargas();
                        loCargas.cargaInicialFileMultiPacs(lsRootPath,
                                loPac.getPac(), loOrigen, loEm, 200);

                    }

                }
            } else {
                poLOGGER.info("Sin ruta de carga, Sched cargaContinua(): ");
            }
        } finally {
            // Al terminar, Se indica que NO hay un proceso de carga
            // ejecutandose, finally en caso error interno
            Cargas.setPbCargaEnEjecucion(false);
            poLOGGER.info("ProcesoSchedule.cargaContinua, FIN: " + new Date());
        }

    }

    @SuppressWarnings("unchecked")
    private List<XxcofidiOrigenCtTab> leerOrigenes(EntityManager toEm) {
//        poLOGGER.info("Dentro de leerOrigenes(): ");
        try {
            Query loQryHqlOrigen = toEm.createNamedQuery(
                    "selOrigenesByEstado")
                    .setParameter(1, Constantes.loSTS_ACTIVO_OBJ);
            List<XxcofidiOrigenCtTab> laListOrigen = loQryHqlOrigen
                    .getResultList();
            return laListOrigen;
        } catch (Exception e) {
            poLOGGER.error("Error en leerOrigenes(): ", e);
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private List<XxcofidiPacCtTab> leerPACs(EntityManager toEm) {
//        poLOGGER.info("Dentro de leerPACs(): ");
        try {
            Query loQryHqlPac = toEm.createNamedQuery("selPacByEstado")
                    .setParameter(1, Constantes.loSTS_ACTIVO_OBJ);
            List<XxcofidiPacCtTab> laListPac = loQryHqlPac.getResultList();
            return laListPac;
        } catch (Exception e) {
            poLOGGER.error("Error en leerPACs(): ", e);
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private String leerRootPath(EntityManager toEm) {
//        poLOGGER.info("Dentro de leerRootPath(): ");
        try {
            Query loQryHqlRoot = toEm
                    .createNamedQuery("selParametroById")
                    .setParameter(1, new XxcofidiParametroCtTab(
                            Constantes.loID_RUTA_RAIZ_CARGA));

            List<XxcofidiParametroCtTab> laListParam = loQryHqlRoot
                    .setMaxResults(1).getResultList();

            if (!laListParam.isEmpty()) {
                return laListParam.get(0).getValor();
            }
        } catch (Exception e) {
            poLOGGER.error("Error en leerRootPath(), el parametro: "
                    + Constantes.loID_RUTA_RAIZ_CARGA, e);
        }
        return null;
    }

    // @Schedule(minute="*/1", hour="*")//Cada minuto para pruebas
    @Schedule(hour = "6", minute = "5")
    /**
     * Metodo que revisa la actividad de los usuarios y bloquea o da de baja
     * segun el tiempo de inactividad que tengan
     */
    public void vigenciaUsuario() { // DMAP Comment : Dead Code Detected - The Following Method has no reference vigenciaUsuario
        poLOGGER.info("vigenciaUsuario() ");
        EntityManager loEm = entityManagerFactory.createEntityManager();
        VigenciaUsuarios loVU = new VigenciaUsuarios();
        loVU.revisionAutomaticaVigenciaUsuarios(loEm);

    }

    /**
     * Método que notifica via e-mail que el usuario será bloquedado o
     * dado de baja por inactividad en el sistema
     */
    // @Schedule(minute="*/1", hour="*")//Cada minuto para pruebas
    @Schedule(hour = "6", minute = "10")
    public void notificacionVigenciaUsuario() { // DMAP Comment : Dead Code Detected - The Following Method has no reference notificacionVigenciaUsuario
        poLOGGER.info("notificacionVigenciaUsuario()");
        EntityManager loEm = entityManagerFactory.createEntityManager();
        VigenciaUsuarios loVU = new VigenciaUsuarios();
        loVU.notificacionAutomaticaVigecia(loEm);
    }

    // @Schedule(minute="*/1", hour="*")//Cada minuto para pruebas
    @Schedule(hour = "6", minute = "20")
    /**
     * Método que revisa la contrasenia haya sido cambiada en cierto tiempo
     */
    public void vigenciaContrasenia() { // DMAP Comment : Dead Code Detected - The Following Method has no reference vigenciaContrasenia
        poLOGGER.info("vigenciaContrasenia()");
        EntityManager loEm = entityManagerFactory.createEntityManager();
        VigenciaUsuarios loVU = new VigenciaUsuarios();
        loVU.revisionAutomaticaVigenciaContrasenia(loEm);
    }

    // @Schedule(minute = "*/1", hour = "*")
    @Schedule(hour = "6", minute = "25")
    @SuppressWarnings("unchecked")
    /***
     * Metodo que elimina los archivos antiguos de la carpeta PROCESADOS de las
     * diferentes rutas de carga de facturas
     */
    public void limpiarProcesadosAutomatico() { // DMAP Comment : Dead Code Detected - The Following Method has no reference limpiarProcesadosAutomatico
        poLOGGER.info("limpiarProcesadosAutomatico()");
        /**
         * -------------1.- LEER PARAMETROS
         * Ruta raiz
         * Pac activo
         * 
         */

        String lsRootPath = null;
        List<XxcofidiPacCtTab> laListPac = null;
        List<XxcofidiOrigenCtTab> laListOrigen = null;
        try {
            EntityManager loEm = entityManagerFactory.createEntityManager();
            /*
             * RUTA RAIZ
             */
            Query loQryHqlRoot = loEm.createNamedQuery("selParametroById")
                    .setParameter(1, new XxcofidiParametroCtTab(
                            Constantes.loID_RUTA_RAIZ_CARGA));
            List<XxcofidiParametroCtTab> laListParam;
            laListParam = loQryHqlRoot.setMaxResults(1).getResultList();

            lsRootPath = null;
            if (!laListParam.isEmpty()) {
                lsRootPath = laListParam.get(0).getValor();
            }

            /*
             * PAC's
             */
            Query loQryHqlPac = loEm.createNamedQuery("selPacByEstado")
                    .setParameter(1, Constantes.loSTS_ACTIVO_OBJ);
            laListPac = new ArrayList<XxcofidiPacCtTab>();
            laListPac = loQryHqlPac.getResultList();

            /*
             * ORIGENES
             */
            Query loQryHqlOrigen = loEm.createNamedQuery("selOrigenesByEstado")
                    .setParameter(1, Constantes.loSTS_ACTIVO_OBJ);
            laListOrigen = new ArrayList<XxcofidiOrigenCtTab>();
            laListOrigen = loQryHqlOrigen.getResultList();

        } catch (Exception e) {
            poLOGGER.error("Error al limpiar procesados", e);
        }

        if (lsRootPath != null && !laListPac.isEmpty()
                && !laListOrigen.isEmpty()) {
            String lsRutaProcesados = Constantes.lsCAD_VACIA;
            for(XxcofidiPacCtTab loPac : laListPac) {

                for(XxcofidiOrigenCtTab loOrigen : laListOrigen) {

                    lsRutaProcesados = lsRootPath + loPac.getPac()
                            + File.separator + loOrigen.getOrigen()
                            + File.separator + "PROCESADOS";
                    /**
                     * ---------2.- EJECUTAR PROCESO DE LIMPIEZA
                     */
                    poLOGGER.info("******************************************");
                    poLOGGER.info("RUTA PROCESADOS: " + lsRutaProcesados);
                    Cargas loCargas = new Cargas();
                    loCargas.limpiaCarpeta(lsRutaProcesados);
                    poLOGGER.info("******************************************");
                }

            }
        } else {
            poLOGGER.info("Sin ruta de carga, limpiarProcesadosAutomatico(): ");
        }

    }

    @SuppressWarnings("unchecked")
    // @Schedule(minute="*/1", hour="*")
    @Schedule(hour = "6", minute = "40")
    /***
     * Metodo que borra los registros con cierta antiguedad 
     * de la tabla XXCOFIDI_BITACORA_TAB
     */
    public void limpiarBitacoraAutomatico() { // DMAP Comment : Dead Code Detected - The Following Method has no reference limpiarBitacoraAutomatico
        poLOGGER.info("limpiarBitacoraAutomatico()");
        poLOGGER.info("**********limpiarBitacoraAutomatico**********");

        EntityManager loEm = entityManagerFactory.createEntityManager();
        /**
         * -------------1.- LEER PARAMETROS
         * Dias para limpirar parametro
         * 
         */
        Query loConsultaParametro = loEm.createNamedQuery("selParametroById")
                .setParameter(1, new XxcofidiParametroCtTab(
                        Constantes.loID_DIAS_DEPURAR_BITACORA));

        List<XxcofidiParametroCtTab> laListParam;
        laListParam = loConsultaParametro.setMaxResults(1).getResultList();

        int liDiasParaBorrarBitacora = 30;
        if (!laListParam.isEmpty()) {
            liDiasParaBorrarBitacora = Integer.parseInt(laListParam.get(0)
                    .getValor());
        }

        /**
         * ------------2.-OBTENER FECHA CORTE
         * N dias antes
         */
        Date ltFechaCorte = Utils.obtenerFechaNDiasAntes(new Date(),
                liDiasParaBorrarBitacora);
        poLOGGER.info(Utils.formatearFecha(ltFechaCorte, Utils.liDD_MM_YYYY));

        Query loConsulta = loEm.createNamedQuery("selectBitacoraBeforeDate");
        loConsulta.setParameter("fecha", ltFechaCorte);
        List<XxcofidiBitacoraTab> laBitacora = loConsulta.getResultList();

        for(XxcofidiBitacoraTab loBit : laBitacora) {
            poLOGGER.info(loBit.getIdBitacoraPk() + "\t" + loBit.getEvento()
                    + "\t" + loBit.getFecEvento());
        }

        /**
         * ------------3.- BORRAR REGISTROS BITACORA
         */

        Query loDeleteBitacora = loEm
                .createNamedQuery("deleteBitacoraBeforeDate").setParameter(
                        "fecha", ltFechaCorte);
        int liRowsAfectadas = loDeleteBitacora.executeUpdate();
        poLOGGER.info("Registros borrados: " + liRowsAfectadas);

    }

    // @Schedule(minute = "*/1", hour = "*")
    @Schedule(hour = "6", minute = "55")
    /***
     * Metodo para ejecutar automaticamente la validacion de  vigencia
     */
    public void validarFechaDeVigencia() { // DMAP Comment : Dead Code Detected - The Following Method has no reference validarFechaDeVigencia
        poLOGGER.info("validarFechaDeVigencia()");
        EntityManager loEm = entityManagerFactory.createEntityManager();
        
        VigenciaUsuarios loVigU = new VigenciaUsuarios();
        loVigU.validarFechaVigenciaUsuariosAuditoria(loEm);

    }
}
