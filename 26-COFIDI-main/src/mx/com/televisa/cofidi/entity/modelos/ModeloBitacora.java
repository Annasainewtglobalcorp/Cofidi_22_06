/*
 * Project: COFIDI
 * 
 * File: ModeloBitacora.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.entity.modelos;

import java.util.List;

import javax.faces.model.ListDataModel;

import mx.com.televisa.cofidi.entity.XxcofidiBitacoraTab;

import org.apache.log4j.Logger;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Scope;
import org.primefaces.model.SelectableDataModel;

/*
 * Implementacion de Modelo de Datos que envuelve una lista de objetos para la
 * clase XxcofidiBitacoraTab
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
@Scope(ScopeType.PAGE)
public class ModeloBitacora extends ListDataModel<XxcofidiBitacoraTab>
        implements java.io.Serializable,
        SelectableDataModel<XxcofidiBitacoraTab> {

    // Variable autogenerada por la herramienta
    private static final long   serialVersionUID = -646637386735418759L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER         = Logger.getLogger(
                                                         ModeloBitacora.class);

    // Constructor de la clase
    public ModeloBitacora() {
    }

    // Constructor de la clase
    public ModeloBitacora(List<XxcofidiBitacoraTab> taData) {
        super(taData);
    }

    /**
     * Devuelve la instancia del identificador que recibe
     * 
     * @param tsIdBitacora
     *            Identificador
     * 
     * @return Instancia
     */
    @SuppressWarnings("unchecked")
    @Override
    public XxcofidiBitacoraTab getRowData(String tsIdBitacora) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowData
        poLOGGER.info("idInstancia: " + tsIdBitacora);
        Integer liIdOrigen = Integer.parseInt(tsIdBitacora);
        List<XxcofidiBitacoraTab> laListaBitacora = (List<XxcofidiBitacoraTab>)
            getWrappedData();
        XxcofidiBitacoraTab loBitacoraEncontrada = null;

        for(XxcofidiBitacoraTab loBitacora : laListaBitacora) {
            if (loBitacora.getIdBitacoraPk().intValue() == liIdOrigen) {
                loBitacoraEncontrada = loBitacora;
                break;
            }
        }

        return loBitacoraEncontrada;
    }

    /**
     * Devuelve el identificador de la instancia que recibe
     * 
     * @param toBitacora
     *            Instancia
     * 
     * @return Identificador
     */
    @Override
    public Object getRowKey(XxcofidiBitacoraTab toBitacora) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowKey
        return toBitacora.getIdBitacoraPk();
    }

}
