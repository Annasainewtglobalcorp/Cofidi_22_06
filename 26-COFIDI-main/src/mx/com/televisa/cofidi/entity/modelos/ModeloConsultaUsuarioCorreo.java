/*
 * Project: COFIDI
 * 
 * File: EncryptUtil.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.entity.modelos;

import java.util.List;

import javax.faces.model.ListDataModel;

import mx.com.televisa.cofidi.entity.XxcofidiUsuarioCorreoTab;

import org.apache.log4j.Logger;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Scope;
import org.primefaces.model.SelectableDataModel;

/*
 * Implementacion de Modelo de Datos que envuelve una lista de objetos para la
 * clase XxcofidiUsuarioCorreoTab
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
@Scope(ScopeType.PAGE)
public class ModeloConsultaUsuarioCorreo extends
        ListDataModel<XxcofidiUsuarioCorreoTab> implements
        java.io.Serializable, SelectableDataModel<XxcofidiUsuarioCorreoTab> {

    // Variable autogenerada por la herramienta
    private static final long   serialVersionUID = -4287823922201797696L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER         = Logger.getLogger(
                                                         ModeloConsultaUsuarioCorreo
                                                         .class);

    // Constructor de la clase
    public ModeloConsultaUsuarioCorreo() {
    }

    // Constructor de la clase
    public ModeloConsultaUsuarioCorreo(List<XxcofidiUsuarioCorreoTab> taData) {
        super(taData);
    }

    /**
     * Devuelve la instancia del identificador que recibe
     * 
     * @param tsIdUsuarioCorreo
     *            Identificador
     * 
     * @return Instancia
     */
    @SuppressWarnings("unchecked")
    @Override
    public XxcofidiUsuarioCorreoTab getRowData(String tsIdUsuarioCorreo) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowData
        poLOGGER.info("idInstancia: " + tsIdUsuarioCorreo);
        Integer liIdUsuarioCorreo = Integer.parseInt(tsIdUsuarioCorreo);
        List<XxcofidiUsuarioCorreoTab> laListaPermisos =
            (List<XxcofidiUsuarioCorreoTab>) getWrappedData();
        XxcofidiUsuarioCorreoTab loUsuarioCorreoEncontrada = null;

        for(XxcofidiUsuarioCorreoTab loUsuarioCorreo : laListaPermisos) {
            if (loUsuarioCorreo.getIdUsuarioCorreoPk().intValue()
                == liIdUsuarioCorreo) {
                loUsuarioCorreoEncontrada = loUsuarioCorreo;
                break;
            }
        }

        return loUsuarioCorreoEncontrada;
    }

    /**
     * Devuelve el identificador de la instancia que recibe
     * 
     * @param loUsuarioCorreo
     *            Instancia
     * 
     * @return Identificador
     */
    @Override
    public Object getRowKey(XxcofidiUsuarioCorreoTab loUsuarioCorreo) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowKey
        return loUsuarioCorreo.getIdUsuarioCorreoPk();
    }

}
