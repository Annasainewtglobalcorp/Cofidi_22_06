/*
 * Project: COFIDI
 * 
 * File: ConsultaDTO.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import mx.com.televisa.cofidi.entity.XxcofidiOrigenCtTab;

/*
 * Clase de transeporte de datos para la consulta de facturas
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
public class ConsultaDTO implements Serializable {

    private static final long serialVersionUID = 5473494784714506976L;

    public ConsultaDTO() {
    }

    private String              psNomEmisor;
    private String              psNomReceptor;
    private String              psRfcEmisor;
    private String              psRfcReceptor;
    private String              psClienteTrans;
    private String              psUuid;
    private String              psSerie;
    private String              psFolioInicial;
    private String              psFolioFinal;
    private Date                ptFechaInicial;
    private Date                ptFechaFinal;
    // Estos 2 son unicamente para la bitacora
    private String              psIdUsuario;
    private String              psEvento;

    private Long                piTotalRegistros;
    private Integer             piRegistrosPorPagina;
    private Integer             piPaginaActual;
    private List<Integer>       paPaginasGeneradas = new ArrayList<Integer>();

    private int                 piFormatoExportacion;
    private String              psOrigen;
    private XxcofidiOrigenCtTab poOrigenSeleccion = null;
    private String              psFolio;

    // Los getter y setter son autogenerados por la herramienta
    public String getNombreEmisor() {
        return psNomEmisor;
    }

    public void setNombreEmisor(String nombreEmisor) {
        this.psNomEmisor = nombreEmisor;
    }

    public String getNombreReceptor() {
        return psNomReceptor;
    }

    public void setNombreReceptor(String nombreReceptor) {
        this.psNomReceptor = nombreReceptor;
    }

    public String getRfcEmisor() {
        return psRfcEmisor;
    }

    public void setRfcEmisor(String rfcEmisor) {
        this.psRfcEmisor = rfcEmisor;
    }

    public String getRfcReceptor() {
        return psRfcReceptor;
    }

    public void setRfcReceptor(String rfcReceptor) {
        this.psRfcReceptor = rfcReceptor;
    }

    public String getClienteTrans() {
        return psClienteTrans;
    }

    public void setClienteTrans(String clienteTrans) {
        this.psClienteTrans = clienteTrans;
    }

    public String getUuid() {
        return psUuid;
    }

    public void setUuid(String uuid) {
        this.psUuid = uuid;
    }

    public String getSerie() {
        return psSerie;
    }

    public void setSerie(String serie) {
        this.psSerie = serie;
    }

    public String getFolioInicial() {
        return psFolioInicial;
    }

    public void setFolioInicial(String folioInicial) {
        this.psFolioInicial = folioInicial;
    }

    public String getFolioFinal() {
        return psFolioFinal;
    }

    public void setFolioFinal(String folioFinal) {
        this.psFolioFinal = folioFinal;
    }

    public Date getFechaInicial() {
        return ptFechaInicial;
    }

    public void setFechaInicial(Date fechaInicial) {
        this.ptFechaInicial = fechaInicial;
    }

    public Date getFechaFinal() {
        return ptFechaFinal;
    }

    public void setFechaFinal(Date fechaFinal) {
        this.ptFechaFinal = fechaFinal;
    }

    public String getIdUsuario() {
        return psIdUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.psIdUsuario = idUsuario;
    }

    public String getEvento() {
        return psEvento;
    }

    public void setEvento(String evento) {
        this.psEvento = evento;
    }

    public Long getTotalRegistros() {
        return piTotalRegistros;
    }

    public void setTotalRegistros(Long totalRegistros) {
        this.piTotalRegistros = totalRegistros;
    }

    public Integer getRegistrosPorPagina() {
        return piRegistrosPorPagina;
    }

    public void setRegistrosPorPagina(Integer registrosPorPagina) {
        this.piRegistrosPorPagina = registrosPorPagina;
    }

    public Integer getPaginaActual() {
        return piPaginaActual;
    }

    public void setPaginaActual(Integer paginaActual) {
        this.piPaginaActual = paginaActual;
    }

    public List<Integer> getPaginasGeneradas() {
        return paPaginasGeneradas;
    }

    public void setPaginasGeneradas(List<Integer> paginasGeneradas) {
        this.paPaginasGeneradas = paginasGeneradas;
    }

    public int getFormatoExportacion() {
        return piFormatoExportacion;
    }

    public void setFormatoExportacion(int formatoExportacion) {
        this.piFormatoExportacion = formatoExportacion;
    }

    public String getOrigen() {
        return psOrigen;
    }

    public void setOrigen(String psOrigen) {
        this.psOrigen = psOrigen;
    }

    public XxcofidiOrigenCtTab getOrigenSeleccion() {
        return poOrigenSeleccion;
    }

    public void setOrigenSeleccion(XxcofidiOrigenCtTab poOrigen) {
        this.poOrigenSeleccion = poOrigen;
    }

    public String getFolio() {
        return psFolio;
    }

    public void setFolio(String psFolio) {
        this.psFolio = psFolio;
    }

}
