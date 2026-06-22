/*
 * Project: COFIDI
 * 
 * File: ModeloConsultaSerie.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.entity.modelos;

import java.util.List;

import javax.faces.model.ListDataModel;

import mx.com.televisa.cofidi.entity.XxcofidiSerieCtTab;

import org.apache.log4j.Logger;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Scope;
import org.primefaces.model.SelectableDataModel;

/*
 * Implementacion de Modelo de Datos que envuelve una lista de objetos para la
 * clase XxcofidiSerieCtTab
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
@Scope(ScopeType.PAGE)
public class ModeloConsultaSerie extends ListDataModel<XxcofidiSerieCtTab>
        implements java.io.Serializable,
        SelectableDataModel<XxcofidiSerieCtTab> {

    // Variable autogenerada por la herramienta
    private static final long   serialVersionUID = -4287823922201797696L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER         = Logger.getLogger(
                                                         ModeloConsultaSerie
                                                         .class);

    // Constructor de la clase
    public ModeloConsultaSerie() {
    }

    // Constructor de la clase
    public ModeloConsultaSerie(List<XxcofidiSerieCtTab> taData) {
        super(taData);
    }

    /**
     * Devuelve la instancia del identificador que recibe
     * 
     * @param tsIdSerie
     *            Identificador
     * 
     * @return Instancia
     */
    @SuppressWarnings("unchecked")
    @Override
    public XxcofidiSerieCtTab getRowData(String tsIdSerie) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowData
        poLOGGER.info("idInstancia: " + tsIdSerie);
        Integer liIdSerie = Integer.parseInt(tsIdSerie);
        List<XxcofidiSerieCtTab> laListaPermisos = (List<XxcofidiSerieCtTab>)
            getWrappedData();
        XxcofidiSerieCtTab loSerieEncontrada = null;

        for(XxcofidiSerieCtTab loSerie : laListaPermisos) {
            if (loSerie.getIdSeriePk().intValue() == liIdSerie) {
                loSerieEncontrada = loSerie;
                break;
            }
        }

        return loSerieEncontrada;
    }

    /**
     * Devuelve el identificador de la instancia que recibe
     * 
     * @param toSerie
     *            Instancia
     * 
     * @return Identificador
     */
    @Override
    public Object getRowKey(XxcofidiSerieCtTab toSerie) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowKey
        return toSerie.getIdSeriePk();
    }

}
