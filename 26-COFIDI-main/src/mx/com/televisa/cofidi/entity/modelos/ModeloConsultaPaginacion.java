/*
 * Project: COFIDI
 * 
 * File: ModeloConsultaPaginacion.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.entity.modelos;

import java.util.List;

import javax.faces.model.ListDataModel;

import mx.com.televisa.cofidi.entity.XxcofidiPaginacionCtTab;

import org.apache.log4j.Logger;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Scope;
import org.primefaces.model.SelectableDataModel;

/*
 * Implementacion de Modelo de Datos que envuelve una lista de objetos para la
 * clase XxcofidiPaginacionCtTab
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
@Scope(ScopeType.PAGE)
public class ModeloConsultaPaginacion extends
        ListDataModel<XxcofidiPaginacionCtTab> implements java.io.Serializable,
        SelectableDataModel<XxcofidiPaginacionCtTab> {

    // Variable autogenerada por la herramienta
    private static final long   serialVersionUID = -4287823922201797696L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER         = Logger.getLogger(
                                                         ModeloConsultaPaginacion
                                                         .class);

    // Constructor de la clase
    public ModeloConsultaPaginacion() {
    }

    // Constructor de la clase
    public ModeloConsultaPaginacion(List<XxcofidiPaginacionCtTab> taData) {
        super(taData);
    }

    /**
     * Devuelve la instancia del identificador que recibe
     * 
     * @param tsIdPaginacion
     *            Identificador
     * 
     * @return Instancia
     */
    @SuppressWarnings("unchecked")
    @Override
    public XxcofidiPaginacionCtTab getRowData(String tsIdPaginacion) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowData
        poLOGGER.info("idInstancia: " + tsIdPaginacion);
        Integer liIdPaginacion = Integer.parseInt(tsIdPaginacion);
        List<XxcofidiPaginacionCtTab> laListaPermisos =
            (List<XxcofidiPaginacionCtTab>) getWrappedData();
        XxcofidiPaginacionCtTab loPaginacionEncontrada = null;

        for(XxcofidiPaginacionCtTab loPaginacion : laListaPermisos) {
            if (loPaginacion.getIdPaginacionPk().intValue() == liIdPaginacion) {
                loPaginacionEncontrada = loPaginacion;
                break;
            }
        }

        return loPaginacionEncontrada;
    }

    /**
     * Devuelve el identificador de la instancia que recibe
     * 
     * @param toPaginacion
     *            Instancia
     * 
     * @return Identificador
     */
    @Override
    public Object getRowKey(XxcofidiPaginacionCtTab toPaginacion) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowKey
        return toPaginacion.getIdPaginacionPk();
    }

}
