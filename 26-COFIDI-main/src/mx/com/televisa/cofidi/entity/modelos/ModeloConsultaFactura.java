/*
 * Project: COFIDI
 * 
 * File: ModeloConsultaFactura.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.entity.modelos;

import java.util.List;

import javax.faces.model.ListDataModel;

import mx.com.televisa.cofidi.entity.XxcofidiFacturaTab;

import org.apache.log4j.Logger;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Scope;
import org.primefaces.model.SelectableDataModel;

/*
 * Implementacion de Modelo de Datos que envuelve una lista de objetos para la
 * clase XxcofidiFacturaTab
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
@Scope(ScopeType.PAGE)
public class ModeloConsultaFactura extends ListDataModel<XxcofidiFacturaTab>
        implements
        java.io.Serializable, SelectableDataModel<XxcofidiFacturaTab> {

    // Variable autogenerada por la herramienta
    private static final long   serialVersionUID = -4287823922201797696L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER         = Logger.getLogger(
                                                         ModeloConsultaFactura
                                                         .class);

    // Constructor de la clase
    public ModeloConsultaFactura() {
    }

    // Constructor de la clase
    public ModeloConsultaFactura(List<XxcofidiFacturaTab> taData) {
        super(taData);
    }

    /**
     * Devuelve la instancia del identificador que recibe
     * 
     * @param tsIdFactura
     *            Identificador
     * 
     * @return Instancia
     */
    @SuppressWarnings("unchecked")
    @Override
    public XxcofidiFacturaTab getRowData(String tsIdFactura) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowData
        poLOGGER.info("idInstancia: " + tsIdFactura);
        Integer liIdFactura = Integer.parseInt(tsIdFactura);
        List<XxcofidiFacturaTab> laListaPermisos = (List<XxcofidiFacturaTab>)
            getWrappedData();
        XxcofidiFacturaTab loFacturaEncontrada = null;

        for(XxcofidiFacturaTab loFactura : laListaPermisos) {
            if (loFactura.getIdFacturaPk().intValue() == liIdFactura) {
                loFacturaEncontrada = loFactura;
                break;
            }
        }

        return loFacturaEncontrada;
    }

    /**
     * Devuelve el identificador de la instancia que recibe
     * 
     * @param toFactura
     *            Instancia
     * 
     * @return Identificador
     */
    @Override
    public Object getRowKey(XxcofidiFacturaTab toFactura) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowKey
        return toFactura.getIdFacturaPk();
    }

}
