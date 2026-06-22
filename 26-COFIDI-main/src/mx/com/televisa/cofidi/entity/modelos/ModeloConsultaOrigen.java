/*
 * Project: COFIDI
 * 
 * File: ModeloConsultaOrigen.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.entity.modelos;

import java.util.List;

import javax.faces.model.ListDataModel;

import mx.com.televisa.cofidi.entity.XxcofidiOrigenCtTab;

import org.apache.log4j.Logger;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Scope;
import org.primefaces.model.SelectableDataModel;

/*
 * Implementacion de Modelo de Datos que envuelve una lista de objetos para la
 * clase XxcofidiOrigenCtTab
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
@Scope(ScopeType.PAGE)
public class ModeloConsultaOrigen extends ListDataModel<XxcofidiOrigenCtTab>
        implements java.io.Serializable,
        SelectableDataModel<XxcofidiOrigenCtTab> {

    // Variable autogenerada por la herramienta
    private static final long   serialVersionUID = -4287823922201797696L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER         = Logger.getLogger(
                                                         ModeloConsultaOrigen
                                                         .class);

    // Constructor de la clase
    public ModeloConsultaOrigen() {
    }

    // Constructor de la clase
    public ModeloConsultaOrigen(List<XxcofidiOrigenCtTab> taData) {
        super(taData);
    }

    /**
     * Devuelve la instancia del identificador que recibe
     * 
     * @param tsIdOrigen
     *            Identificador
     * 
     * @return Instancia
     */
    @SuppressWarnings("unchecked")
    @Override
    public XxcofidiOrigenCtTab getRowData(String tsIdOrigen) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowData
        poLOGGER.info("idInstancia: " + tsIdOrigen);
        Integer liIdOrigen = Integer.parseInt(tsIdOrigen);
        List<XxcofidiOrigenCtTab> laListaPermisos = (List<XxcofidiOrigenCtTab>)
            getWrappedData();
        XxcofidiOrigenCtTab loOrigenEncontrada = null;

        for(XxcofidiOrigenCtTab loOrigen : laListaPermisos) {
            if (loOrigen.getIdOrigenPk().intValue() == liIdOrigen) {
                loOrigenEncontrada = loOrigen;
                break;
            }
        }

        return loOrigenEncontrada;
    }

    /**
     * Devuelve el identificador de la instancia que recibe
     * 
     * @param toOrigen
     *            Instancia
     * 
     * @return Identificador
     */
    @Override
    public Object getRowKey(XxcofidiOrigenCtTab toOrigen) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowKey
        return toOrigen.getIdOrigenPk();
    }

}
