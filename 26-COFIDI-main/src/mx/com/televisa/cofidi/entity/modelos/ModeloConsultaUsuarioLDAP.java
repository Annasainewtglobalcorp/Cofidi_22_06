/*
 * Project: COFIDI
 * 
 * File: ModelosConsultaUsuarioLDAP.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.entity.modelos;

import java.util.List;

import javax.faces.model.ListDataModel;

import mx.com.televisa.cofidi.entity.XxcofidiUsuarioLdapTab;

import org.apache.log4j.Logger;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Scope;
import org.primefaces.model.SelectableDataModel;

/*
 * Implementacion de Modelo de Datos que envuelve una lista de objetos para la
 * clase XxcofidiUsuarioLdapTab
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
@Scope(ScopeType.PAGE)
public class ModeloConsultaUsuarioLDAP extends
        ListDataModel<XxcofidiUsuarioLdapTab> implements java.io.Serializable,
        SelectableDataModel<XxcofidiUsuarioLdapTab> {

    // Variable autogenerada por la herramienta
    private static final long   serialVersionUID = -4287823922201797696L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER         = Logger.getLogger(
                                                         ModeloConsultaUsuarioLDAP
                                                         .class);

    // Constructor de la clase
    public ModeloConsultaUsuarioLDAP() {
    }

    // Constructor de la clase
    public ModeloConsultaUsuarioLDAP(List<XxcofidiUsuarioLdapTab> taData) {
        super(taData);
    }

    /**
     * Devuelve la instancia del identificador que recibe
     * 
     * @param tsIdUsuarioLdap
     *            Identificador
     * 
     * @return Instancia
     */
    @SuppressWarnings("unchecked")
    @Override
    public XxcofidiUsuarioLdapTab getRowData(String tsIdUsuarioLdap) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowData
        poLOGGER.info("idInstancia: " + tsIdUsuarioLdap);
        Integer liIdUsuarioLdap = Integer.parseInt(tsIdUsuarioLdap);
        List<XxcofidiUsuarioLdapTab> laListaPermisos =
            (List<XxcofidiUsuarioLdapTab>) getWrappedData();
        XxcofidiUsuarioLdapTab loUsuarioLdapEnc = null;

        for(XxcofidiUsuarioLdapTab loUsuLdap : laListaPermisos) {
            if (loUsuLdap.getIdUsuarioLdapPk().intValue() == liIdUsuarioLdap) {
                loUsuarioLdapEnc = loUsuLdap;
                break;
            }
        }

        return loUsuarioLdapEnc;
    }

    /**
     * Devuelve el identificador de la instancia que recibe
     * 
     * @param toUsuarioLdap
     *            Instancia
     * 
     * @return Identificador
     */
    @Override
    public Object getRowKey(XxcofidiUsuarioLdapTab toUsuarioLdap) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getRowKey
        return toUsuarioLdap.getIdUsuarioLdapPk();
    }

}
