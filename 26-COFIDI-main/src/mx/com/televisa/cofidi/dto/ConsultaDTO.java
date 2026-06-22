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

    private static final long serialVersionUID = 5473494784714506976L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID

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
    public String getNombreEmisor() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getNombreEmisor
        return psNomEmisor;
    }

    public void setNombreEmisor(String nombreEmisor) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setNombreEmisor
        this.psNomEmisor = nombreEmisor;
    }

    public String getNombreReceptor() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getNombreReceptor
        return psNomReceptor;
    }

    public void setNombreReceptor(String nombreReceptor) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setNombreReceptor
        this.psNomReceptor = nombreReceptor;
    }

    public String getRfcEmisor() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRfcEmisor
        return psRfcEmisor;
    }

    public void setRfcEmisor(String rfcEmisor) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setRfcEmisor
        this.psRfcEmisor = rfcEmisor;
    }

    public String getRfcReceptor() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRfcReceptor
        return psRfcReceptor;
    }

    public void setRfcReceptor(String rfcReceptor) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setRfcReceptor
        this.psRfcReceptor = rfcReceptor;
    }

    public String getClienteTrans() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getClienteTrans
        return psClienteTrans;
    }

    public void setClienteTrans(String clienteTrans) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setClienteTrans
        this.psClienteTrans = clienteTrans;
    }

    public String getUuid() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getUuid
        return psUuid;
    }

    public void setUuid(String uuid) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setUuid
        this.psUuid = uuid;
    }

    public String getSerie() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getSerie
        return psSerie;
    }

    public void setSerie(String serie) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setSerie
        this.psSerie = serie;
    }

    public String getFolioInicial() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getFolioInicial
        return psFolioInicial;
    }

    public void setFolioInicial(String folioInicial) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setFolioInicial
        this.psFolioInicial = folioInicial;
    }

    public String getFolioFinal() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getFolioFinal
        return psFolioFinal;
    }

    public void setFolioFinal(String folioFinal) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setFolioFinal
        this.psFolioFinal = folioFinal;
    }

    public Date getFechaInicial() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getFechaInicial
        return ptFechaInicial;
    }

    public void setFechaInicial(Date fechaInicial) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setFechaInicial
        this.ptFechaInicial = fechaInicial;
    }

    public Date getFechaFinal() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getFechaFinal
        return ptFechaFinal;
    }

    public void setFechaFinal(Date fechaFinal) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setFechaFinal
        this.ptFechaFinal = fechaFinal;
    }

    public String getIdUsuario() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getIdUsuario
        return psIdUsuario;
    }

    public void setIdUsuario(String idUsuario) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setIdUsuario
        this.psIdUsuario = idUsuario;
    }

    public String getEvento() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getEvento
        return psEvento;
    }

    public void setEvento(String evento) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setEvento
        this.psEvento = evento;
    }

    public Long getTotalRegistros() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getTotalRegistros
        return piTotalRegistros;
    }

    public void setTotalRegistros(Long totalRegistros) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setTotalRegistros
        this.piTotalRegistros = totalRegistros;
    }

    public Integer getRegistrosPorPagina() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRegistrosPorPagina
        return piRegistrosPorPagina;
    }

    public void setRegistrosPorPagina(Integer registrosPorPagina) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setRegistrosPorPagina
        this.piRegistrosPorPagina = registrosPorPagina;
    }

    public Integer getPaginaActual() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPaginaActual
        return piPaginaActual;
    }

    public void setPaginaActual(Integer paginaActual) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPaginaActual
        this.piPaginaActual = paginaActual;
    }

    public List<Integer> getPaginasGeneradas() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPaginasGeneradas
        return paPaginasGeneradas;
    }

    public void setPaginasGeneradas(List<Integer> paginasGeneradas) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPaginasGeneradas
        this.paPaginasGeneradas = paginasGeneradas;
    }

    public int getFormatoExportacion() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getFormatoExportacion
        return piFormatoExportacion;
    }

    public void setFormatoExportacion(int formatoExportacion) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setFormatoExportacion
        this.piFormatoExportacion = formatoExportacion;
    }

    public String getOrigen() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getOrigen
        return psOrigen;
    }

    public void setOrigen(String psOrigen) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setOrigen
        this.psOrigen = psOrigen;
    }

    public XxcofidiOrigenCtTab getOrigenSeleccion() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getOrigenSeleccion
        return poOrigenSeleccion;
    }

    public void setOrigenSeleccion(XxcofidiOrigenCtTab poOrigen) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setOrigenSeleccion
        this.poOrigenSeleccion = poOrigen;
    }

    public String getFolio() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getFolio
        return psFolio;
    }

    public void setFolio(String psFolio) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setFolio
        this.psFolio = psFolio;
    }

}
