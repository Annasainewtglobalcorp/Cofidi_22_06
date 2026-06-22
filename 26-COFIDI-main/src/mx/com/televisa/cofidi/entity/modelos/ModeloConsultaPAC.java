/*
 * Project: COFIDI
 * 
 * File: ModeloConsultaPAC.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.entity.modelos;

import java.util.List;

import javax.faces.model.ListDataModel;

import mx.com.televisa.cofidi.entity.XxcofidiPacCtTab;

import org.apache.log4j.Logger;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Scope;
import org.primefaces.model.SelectableDataModel;

/*
 * Implementacion de Modelo de Datos que envuelve una lista de objetos para la
 * clase XxcofidiPacCtTab
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
@Scope(ScopeType.PAGE)
public class ModeloConsultaPAC extends ListDataModel<XxcofidiPacCtTab>
        implements java.io.Serializable, SelectableDataModel<XxcofidiPacCtTab> {

    // Variable autogenerada por la herramienta
    private static final long   serialVersionUID = -4287823922201797696L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER         = Logger.getLogger(
                                                         ModeloConsultaPAC
                                                         .class);

    // Constructor de la clase
    public ModeloConsultaPAC() {
    }

    // Constructor de la clase
    public ModeloConsultaPAC(List<XxcofidiPacCtTab> taData) {
        super(taData);
    }

    /**
     * Devuelve la instancia del identificador que recibe
     * 
     * @param tsIdPac
     *            Identificador
     * 
     * @return Instancia
     */
    @SuppressWarnings("unchecked")
    @Override
    public XxcofidiPacCtTab getRowData(String tsIdPac) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowData
        poLOGGER.info("idInstancia: " + tsIdPac);
        Integer liIdPac = Integer.parseInt(tsIdPac);
        List<XxcofidiPacCtTab> laListaPermisos = (List<XxcofidiPacCtTab>)
            getWrappedData();
        XxcofidiPacCtTab loPacEncontrada = null;

        for(XxcofidiPacCtTab loPac : laListaPermisos) {
            if (loPac.getIdPacPk().intValue() == liIdPac) {
                loPacEncontrada = loPac;
                break;
            }
        }

        return loPacEncontrada;
    }

    /**
     * Devuelve el identificador de la instancia que recibe
     * 
     * @param toPac
     *            Instancia
     * 
     * @return Identificador
     */
    @Override
    public Object getRowKey(XxcofidiPacCtTab toPac) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowKey
        return toPac.getIdPacPk();
    }

}
