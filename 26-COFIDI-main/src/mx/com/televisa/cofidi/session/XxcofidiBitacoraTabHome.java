 /* This application remediation was done for embedded Oracle SQL to make it compatible with PostgreSQL with Newt DMAP Version: v2026.05.0.2_v8.6.0.9 on Date: 22-Jun-2026 */
/*
 * Project: COFIDI
 * 
 * File: XxcofidiBitacoraTabHome.java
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
import javax.persistence.Query;

import mx.com.televisa.cofidi.commonbd.Commonbd;
import mx.com.televisa.cofidi.dto.ConsultaDTO;
import mx.com.televisa.cofidi.entity.XxcofidiBitacoraTab;
import mx.com.televisa.cofidi.entity.XxcofidiHistoricoUsuarioTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;
import mx.com.televisa.cofidi.utilities.Constantes;
import mx.com.televisa.cofidi.utilities.Reporte;
import mx.com.televisa.cofidi.utilities.Utils;

import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiBitacoraTab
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
@Name("xxcofidiBitacoraTabHome")
public class XxcofidiBitacoraTabHome extends EntityHome<XxcofidiBitacoraTab> {

    // Variable autogenerada por la herramienta
    private static final long         serialVersionUID = 2977618281179548099L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID

    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiUsuarioTabHome            xxcofidiUsuarioTabHome;

    @In(value = "#{entityManager}")
    private EntityManager             poEntityManager;
    @In(value = "#{commonbd}")
    private Commonbd                  poCommonbd; // DMAP Comment : Dead Code Detected - The Following Field has no reference poCommonbd

    private ConsultaDTO               poDto            = new ConsultaDTO();
    private List<XxcofidiBitacoraTab> paListaBitacora  = new ArrayList<XxcofidiBitacoraTab>(
                                                               0);

    // Metodo autogenerado por la herramienta
    public void setXxcofidiBitacoraTabIdBitacoraPk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiBitacoraTabIdBitacoraPk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiBitacoraTabIdBitacoraPk() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getXxcofidiBitacoraTabIdBitacoraPk
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiBitacoraTab createInstance() { // DMAP Comment : Dead Code Detected - The Following Method has no reference createInstance
        XxcofidiBitacoraTab xxcofidiBitacoraTab = new XxcofidiBitacoraTab();
        return xxcofidiBitacoraTab;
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
        XxcofidiUsuarioTab xxcofidiUsuarioTab = xxcofidiUsuarioTabHome
                .getDefinedInstance();
        if (xxcofidiUsuarioTab != null) {
            getInstance().setXxcofidiUsuarioTab(xxcofidiUsuarioTab);
        }
    }

    // Metodo autogenerado por la herramienta
    public boolean isWired() { // DMAP Comment : Dead Code Detected - The Following Method has no reference isWired
        return true;
    }

    // Metodo autogenerado por la herramienta
    public XxcofidiBitacoraTab getDefinedInstance() {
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

    /***
     * Metodo getter del objeto ConsultaDTO
     * 
     * @return
     *         ConsultaDTO
     */
    public ConsultaDTO getDto() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getDto
        return poDto;
    }

    /***
     * Metodo getter de la lista de objetos XxcofidiBitacoraTab
     * 
     * @return
     *         List<XxcofidiBitacoraTab>
     */
    public List<XxcofidiBitacoraTab> getListaBitacora() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getListaBitacora
        return paListaBitacora;
    }

    /**
     * Realiza la búsqueda de eventos de usuarios en la bitacora
     * 
     * @return
     */
    public String buscarBitacora() { // DMAP Comment : Dead Code Detected - The Following Method has no reference buscarBitacora
        info("buscarBitacora: " + poDto.getEvento());

        StringBuilder loSbQry = new StringBuilder(
                "FROM XxcofidiBitacoraTab b where 1=1");
        boolean lbFiltrarFechas = false;

        if (!Utils.isNullOrEmpty(poDto.getIdUsuario())) {
            // filtrar el nombre del emisor
            loSbQry.append(" and b.xxcofidiUsuarioTab.userName='");
            loSbQry.append(poDto.getIdUsuario());
            loSbQry.append("'");
        }

        if (!Utils.isNullOrEmpty(poDto.getEvento())) {
            // filtrar el nombre del emisor
            loSbQry.append(" and b.evento='");
            loSbQry.append(poDto.getEvento());
            loSbQry.append("'");
        }

        if (poDto.getFechaInicial() != null && poDto.getFechaFinal() != null) {
            if (poDto.getFechaInicial().before(poDto.getFechaFinal())
                    || poDto.getFechaInicial().equals(poDto.getFechaFinal())) {
                // filtrar el rango de fechas
                loSbQry.append(" and b.fecEvento between ?1 and ?2");
                Utils.castearFechasBetween(poDto);
                lbFiltrarFechas = true;
            } else {
                Utils.agregarMensaje(
                        "El rango de fechas no es válido, la Fecha Final debe"
                                + " ser mayor a la Fecha Inicial",
                        Utils.liWARN, "fechaInicial");

            }
        }

        loSbQry.append(" order by b.fecEvento");

        paListaBitacora = generarListaBitacora(loSbQry.toString(),
                lbFiltrarFechas);
        info("listaBitacora() : " + paListaBitacora.size());
        return Constantes.lsCAD_VACIA;
    }

    @SuppressWarnings("unchecked")
    /***
     * Metodo que genera una lista con objetos de la clase XxcofidiBitacoraTab,
     * a partir de la consulta recibida como parametro.
     * 
     * @param tsSqlQuery
     *          Cadena de consulta
     *          
     * @param tbFiltrarFechas
     *          Bandera paraindicar si se filtran las fechas en la consulta
     * 
     * @return
     *          List<XxcofidiBitacoraTab> 
     */
    private List<XxcofidiBitacoraTab> generarListaBitacora(String tsSqlQuery,
            boolean tbFiltrarFechas) {
        try {
/**
DMAP TAG: Query converted but found same: Identifier102
DMAP ConvertedQuery - select count(distinct b)  /*tsSqlQuery*/DMAP_VAR
**/

/**
DMAP TAG: Query converted but found same: Identifier101
DMAP ConvertedQuery - select count(distinct b)  /*tsSqlQuery*/DMAP_VAR
**/

            Query loQryCount = poEntityManager.createQuery(
                    "select count(distinct b) " + tsSqlQuery);
            if (tbFiltrarFechas) {
                loQryCount.setParameter(1, poDto.getFechaInicial());
                loQryCount.setParameter(2, poDto.getFechaFinal());
            }
            poDto.setTotalRegistros(((Long) loQryCount.getSingleResult()));
        } catch (Exception e) {
            error("Error al lanzar el count()", e);
        }
        info("poDto.getTotalRegistros(): " + poDto.getTotalRegistros());

        // Inicio, Calculo de las paginas
        poDto.getPaginasGeneradas().clear();
        List<XxcofidiBitacoraTab> laRes = null;
        if (poDto.getTotalRegistros() > 0) {
            info("poDto.getPaginaActual(): " + poDto.getPaginaActual());
            if (poDto.getPaginaActual() == null) {
                poDto.setPaginaActual(1);
            }

            int liNumPaginas = (int) (poDto.getTotalRegistros() / poDto
                    .getRegistrosPorPagina());
            if ((poDto.getTotalRegistros() % poDto.getRegistrosPorPagina())
                != 0) {
                liNumPaginas ++;
            }

            for(int tiTmp = 0; tiTmp < liNumPaginas; tiTmp ++) {
                poDto.getPaginasGeneradas().add(tiTmp + 1);
            }
            if (poDto.getPaginaActual() > liNumPaginas) {
                poDto.setPaginaActual(liNumPaginas);
            }

/**
DMAP TAG: Query converted but found same: Identifier100
DMAP ConvertedQuery - select distinct (b)  /*tsSqlQuery*/DMAP_VAR
**/

/**
DMAP TAG: Query converted but found same: Identifier99
DMAP ConvertedQuery - select distinct (b)  /*tsSqlQuery*/DMAP_VAR
**/

            Query loQry = poEntityManager.createQuery("select distinct (b) "
                    + tsSqlQuery);

            if (tbFiltrarFechas) {
                loQry.setParameter(1, poDto.getFechaInicial());
                loQry.setParameter(2, poDto.getFechaFinal());
            }

            if (poDto.getPaginaActual() == 1) {// página 1
                laRes = loQry.setMaxResults(poDto.getRegistrosPorPagina())
                        .getResultList();
            } else {
                poDto.setPaginaActual(poDto.getPaginaActual() - 1);

                laRes = loQry
                        .setFirstResult(
                                poDto.getPaginaActual()
                                        * poDto.getRegistrosPorPagina())
                        .setMaxResults(poDto.getRegistrosPorPagina())
                        .getResultList();

                poDto.setPaginaActual(poDto.getPaginaActual() + 1);
            }

            info("Registros Bitacora: " + laRes.size());
            // Fin, Calculo de las paginas
        } else {
            laRes = new ArrayList<XxcofidiBitacoraTab>(0);
        }

        return laRes;
    }

    @SuppressWarnings("unchecked")
    /**
     * Muestra en pantalla el reporte de la bitacora ABC de usuarios
     * 
     * @return
     */
    public String lanzarReporteBitacoraABC() { // DMAP Comment : Dead Code Detected - The Following Method has no reference lanzarReporteBitacoraABC

        info("lanzarReporteBitacoraABC: " + poDto.getIdUsuario());

        StringBuilder loSbQry = new StringBuilder(
                "FROM XxcofidiHistoricoUsuarioTab b where 1=1");
        boolean lbFiltrarFechas = false;

        if (!Utils.isNullOrEmpty(poDto.getIdUsuario())) {
            // filtrar el nombre del emisor
            loSbQry.append(" and b.userNameAfectado='");
            loSbQry.append(poDto.getIdUsuario());
            loSbQry.append("'");
        }
        if (poDto.getFechaInicial() != null && poDto.getFechaFinal() != null) {
            if (poDto.getFechaInicial().before(poDto.getFechaFinal())
                    || poDto.getFechaInicial().equals(poDto.getFechaFinal())) {
                // filtrar el rango de fechas
                loSbQry.append(" and b.fecMovimiento between ?1 and ?2");
                Utils.castearFechasBetween(poDto);
                lbFiltrarFechas = true;
            } else {
                Utils.agregarMensaje(
                        "El rango de fechas no es válido, la Fecha Final debe"
                                + " ser mayor a la Fecha Inicial",
                        Utils.liWARN, "fechaInicial");
                return Constantes.lsCAD_VACIA;
            }
        }

        loSbQry.append(" order by b.fecMovimiento desc");

        Query loQry = poEntityManager.createQuery(loSbQry.toString());
        if (lbFiltrarFechas) {
            loQry.setParameter(1, poDto.getFechaInicial());
            loQry.setParameter(2, poDto.getFechaFinal());
        }

        List<XxcofidiHistoricoUsuarioTab> laHistorico = loQry.getResultList();

        if (laHistorico.isEmpty()) {
            // Sin registros que mostrar
            Utils.agregarMsgWarn("Sin registros para mostrar");
        } else {
            Reporte loReporte = new Reporte();
            loReporte.generarReporteUsuariosABC(laHistorico);
        }

        info("Termino, lanzarReporteBitacoraABC: ");

        return Constantes.lsCAD_VACIA;
    }

}
