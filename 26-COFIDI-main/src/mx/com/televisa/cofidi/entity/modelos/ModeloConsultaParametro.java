/*
 * Project: COFIDI
 * 
 * File: ModeloConsultaParametro.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.entity.modelos;

import java.util.List;

import javax.faces.model.ListDataModel;

import mx.com.televisa.cofidi.entity.XxcofidiParametroCtTab;

import org.apache.log4j.Logger;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Scope;
import org.primefaces.model.SelectableDataModel;

/*
 * Implementacion de Modelo de Datos que envuelve una lista de objetos para la
 * clase XxcofidiParametroCtTab
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
@Scope(ScopeType.PAGE)
public class ModeloConsultaParametro extends
        ListDataModel<XxcofidiParametroCtTab>
        implements java.io.Serializable,
        SelectableDataModel<XxcofidiParametroCtTab> {

    // Variable autogenerada por la herramienta
    private static final long   serialVersionUID = -4287823922201797696L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER         = Logger.getLogger(
                                                         ModeloConsultaParametro
                                                         .class);

    // Constructor de la clase
    public ModeloConsultaParametro() {
    }

    // Constructor de la clase
    public ModeloConsultaParametro(List<XxcofidiParametroCtTab> taData) {
        super(taData);
    }

    /**
     * Devuelve la instancia del identificador que recibe
     * 
     * @param tsIdParametro
     *            Identificador
     * 
     * @return Instancia
     */
    @SuppressWarnings("unchecked")
    @Override
    public XxcofidiParametroCtTab getRowData(String tsIdParametro) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowData
        poLOGGER.info("idInstancia: " + tsIdParametro);
        Integer liIdParametro = Integer.parseInt(tsIdParametro);
        List<XxcofidiParametroCtTab> laListaPermisos =
            (List<XxcofidiParametroCtTab>) getWrappedData();
        XxcofidiParametroCtTab loParametroEncontrada = null;

        for(XxcofidiParametroCtTab loParametro : laListaPermisos) {
            if (loParametro.getIdParametroPk().intValue() == liIdParametro) {
                loParametroEncontrada = loParametro;
                break;
            }
        }

        return loParametroEncontrada;
    }

    /**
     * Devuelve el identificador de la instancia que recibe
     * 
     * @param toParametro
     *            Instancia
     * 
     * @return Identificador
     */
    @Override
    public Object getRowKey(XxcofidiParametroCtTab toParametro) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowKey
        return toParametro.getIdParametroPk();
    }

}
