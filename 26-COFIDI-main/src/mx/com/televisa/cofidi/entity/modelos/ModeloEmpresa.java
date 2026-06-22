/*
 * Project: COFIDI
 * 
 * File: ModeloEmpresa.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.entity.modelos;

import java.util.ArrayList;
import java.util.List;

import javax.faces.model.ListDataModel;

import mx.com.televisa.cofidi.entity.XxcofidiEmpresaCtTab;

import org.apache.log4j.Logger;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Scope;
import org.primefaces.model.SelectableDataModel;

/*
 * Implementacion de Modelo de Datos que envuelve una lista de objetos para la
 * clase XxcofidiEmpresaCtTab
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
@Scope(ScopeType.PAGE)
public class ModeloEmpresa extends ListDataModel<XxcofidiEmpresaCtTab>
        implements java.io.Serializable,
        SelectableDataModel<XxcofidiEmpresaCtTab> {

    // Variable autogenerada por la herramienta
    private static final long   serialVersionUID = 6059659856699700291L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER         = Logger.getLogger(
                                                         ModeloEmpresa.class);

    // Constructor de la clase
    public ModeloEmpresa() {
        super(new ArrayList<XxcofidiEmpresaCtTab>());
    }

    // Constructor de la clase
    public ModeloEmpresa(List<XxcofidiEmpresaCtTab> taData) {
        super(taData);
    }

    /**
     * Devuelve la instancia del identificador que recibe
     * 
     * @param tsIdEmpresa
     *            Identificador
     * 
     * @return Instancia
     */
    @SuppressWarnings("unchecked")
    @Override
    public XxcofidiEmpresaCtTab getRowData(String tsIdEmpresa) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowData
        poLOGGER.info("idInstancia: " + tsIdEmpresa);
        Integer liIdEmpresa = Integer.parseInt(tsIdEmpresa);
        List<XxcofidiEmpresaCtTab> laListaEmpresas =
            (List<XxcofidiEmpresaCtTab>) getWrappedData();
        XxcofidiEmpresaCtTab loEmpresaEncontrada = null;

        for(XxcofidiEmpresaCtTab loEmpresa : laListaEmpresas) {
            if (loEmpresa.getIdEmpresaPk().intValue() == liIdEmpresa) {
                loEmpresaEncontrada = loEmpresa;
                break;
            }
        }

        return loEmpresaEncontrada;
    }

    /**
     * Devuelve el identificador de la instancia que recibe
     * 
     * @param toEmpresa
     *            Instancia
     * 
     * @return Identificador
     */
    @Override
    public Object getRowKey(XxcofidiEmpresaCtTab toEmpresa) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowKey
        return toEmpresa.getIdEmpresaPk();
    }

}
