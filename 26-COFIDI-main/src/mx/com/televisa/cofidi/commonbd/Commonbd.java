/**
 * Project: COFIDI
 * 
 * File: Commonbd.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.commonbd;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import mx.com.televisa.cofidi.entity.XxcofidiCfdiPagoTab;
import mx.com.televisa.cofidi.entity.XxcofidiCfdiRelacionadoTab;
import mx.com.televisa.cofidi.entity.XxcofidiDocumentoTab;
import mx.com.televisa.cofidi.entity.XxcofidiEmpresaCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiEstadoCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiFacturaTab;
import mx.com.televisa.cofidi.entity.XxcofidiHistoricoClaveTab;
import mx.com.televisa.cofidi.entity.XxcofidiOrigenCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiPaginacionCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiParametroCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiRolCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiSerieCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioCorreoTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioLdapTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioLoginTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;
import mx.com.televisa.cofidi.utilities.Utils;

import org.apache.log4j.Logger;
import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.AutoCreate;
import org.jboss.seam.annotations.Factory;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;

/**
 * Clase de proposito general, contiene métodos genericos que tengan que ver con
 * lecturas y validaciones en Base de Datos, los cuales serán utilizados por
 * otras clases para el funcionamiento y validación de reglas de negocio
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
@Name("commonbd")
@Scope(ScopeType.APPLICATION)
@AutoCreate
public class Commonbd implements Serializable {

    // Variable autogenerada por la herramienta
    private static final long   serialVersionUID = -2580810733404454540L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER         = Logger.getLogger(
                                                         Commonbd.class);

    @In(value = "#{entityManager}")
    private EntityManager       poEntityManager;

    // Constructor de la clase
    public Commonbd() {
    }

    /**
     * Método que realiza una búsqueda de un usuario por medio de su
     * identificador único
     * 
     * @param tsUsername
     *            Clave unica del usuario (username)
     * 
     * @return Usuario encontrado o null en caso contrario
     */
    @SuppressWarnings("unchecked")
    public XxcofidiUsuarioTab seleccionarUsuById(String tsUsername) { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarUsuById
        List<XxcofidiUsuarioTab> laListaUsuarios = this.poEntityManager
                .createNamedQuery("selUsuById").setParameter(1, tsUsername)
                .getResultList();
        poLOGGER.info("Usuario " + tsUsername + ", Encontrado: "
                + !laListaUsuarios.isEmpty());
        return laListaUsuarios.isEmpty() ? null : laListaUsuarios.get(0);
    }

    /**
     * Método que realiza la búsqueda de un documento por medio de su
     * Identificador (pk)
     * 
     * @param toIdDocumento
     *            Llave primaria de la tabla de documentos
     * 
     * @return Un objeto XxcofidiDocumentoTab ó null en caso de no encontrar el
     *         registro en la Base de Datos
     */
    @SuppressWarnings("unchecked")
    public XxcofidiDocumentoTab seleccionarDocById(BigDecimal toIdDocumento) { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarDocById
        poLOGGER.info("selDocById: " + toIdDocumento);
        List<XxcofidiDocumentoTab> laListaDocs = this.poEntityManager
                .createNamedQuery("selDocById")
                .setParameter("ids", toIdDocumento).getResultList();
        return laListaDocs.isEmpty() ? null : laListaDocs.get(0);
    }

    /**
     * Metodo que selecciona una lista de documentos por medio de su id
     * 
     * @param taIdsDocumentos
     *            Lista de identificadores de los documentos
     * 
     * @return Lista de documentos
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiDocumentoTab> seleccionarDocsById( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarDocsById
            List<BigDecimal> taIdsDocumentos) {
        poLOGGER.info("selDocsById, taIdsDocumentos.size(): "
                + taIdsDocumentos.size());
        List<XxcofidiDocumentoTab> laListaDocs = this.poEntityManager
                .createNamedQuery("selDocById")
                .setParameter("ids", taIdsDocumentos).getResultList();
        return laListaDocs;
    }

    /**
     * Realiza una busqueda de un estado/status por medio de su Identificador
     * (pk)
     * 
     * @param toIdEstatus
     *            Identificador del estatus (pk)
     * 
     * @return El status desedado o null en caso de no encontrar informacion
     */
    @SuppressWarnings("unchecked")
    public XxcofidiEstadoCtTab seleccionarEstatusById(BigDecimal toIdEstatus) { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarEstatusById
        poLOGGER.info("selEstatusById: " + toIdEstatus);
        List<XxcofidiEstadoCtTab> laListaEstatus = this.poEntityManager
                .createNamedQuery("selEstatusById")
                .setParameter(1, toIdEstatus).getResultList();
        poLOGGER.info("Encontrados: " + laListaEstatus.size());
        return laListaEstatus.isEmpty() ? null : laListaEstatus.get(0);
    }

    /**
     * Realiza una busqueda de un rol por medio de su Identificador (pk)
     * 
     * @return El rol desedado o null en caso de no encontrar informacion
     */
    @SuppressWarnings("unchecked")
    public XxcofidiRolCtTab seleccionarRolById(BigDecimal toIdRol) { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarRolById
        poLOGGER.info("selRolByid: " + toIdRol);
        List<XxcofidiRolCtTab> laRoles = this.poEntityManager
                .createNamedQuery("selRolById").setParameter(1, toIdRol)
                .getResultList();
        poLOGGER.info("Encontrados: " + laRoles.size());
        return laRoles.isEmpty() ? null : laRoles.get(0);
    }

    /**
     * Realiza una busqueda de los estados/status dados de alta en el sitema
     * 
     * @return Lista de estados del sistema
     */
    @SuppressWarnings("unchecked")
    @Factory(scope = ScopeType.APPLICATION, value = "listaEstados")
    public List<XxcofidiEstadoCtTab> seleccionarEstados() { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarEstados
        poLOGGER.info("selEstados");
        List<XxcofidiEstadoCtTab> laEstados = this.poEntityManager
                .createNamedQuery("selEstados").getResultList();
        return laEstados;
    }

    /**
     * Realiza una busqueda de los roles dados de alta en el sitema
     * 
     * @return Lista de roles del sistema
     */
    @SuppressWarnings("unchecked")
    @Factory(scope = ScopeType.APPLICATION, value = "listaRoles")
    public List<XxcofidiRolCtTab> seleccionarRoles() { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarRoles
        poLOGGER.info("selRoles");
        List<XxcofidiRolCtTab> laListaRoles = this.poEntityManager
                .createNamedQuery("selRoles").getResultList();
        return laListaRoles;
    }

    /**
     * Realiza una busqueda de los origenes dados de alta en el sitema
     * 
     * @return Lista de origenes del sistema
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiOrigenCtTab> seleccionarOrigenes() { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarOrigenes
        poLOGGER.info("selOrigenes");
        List<XxcofidiOrigenCtTab> laListaOrigenes = this.poEntityManager
                .createNamedQuery("selOrigenes").getResultList();
        return laListaOrigenes;
    }

    /**
     * Realiza una busqueda de todas las empresas dadas de alta en el sistema
     * 
     * @return Lista de empresas cargadas en el sistema
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiEmpresaCtTab> seleccionarEmpresas() { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarEmpresas
        poLOGGER.info("selEmpresas");
        List<XxcofidiEmpresaCtTab> laListaEmpresas = this.poEntityManager
                .createNamedQuery("selEmpresas").getResultList();
        return laListaEmpresas;
    }

    /**
     * Realiza la busqueda de empresas relacionadas a la lista de origenes
     * enviada
     * 
     * @param taOrigenes
     *            Lista de origenes para filtrar las empresas
     * 
     * @return Lista de empresas realacionadas a los origenes especificados
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiEmpresaCtTab> seleccionarEmpresasOrigenes( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarEmpresasOrigenes
            List<XxcofidiOrigenCtTab> taOrigenes) {
        poLOGGER.info("selEmpresasOrigenes");
        List<XxcofidiEmpresaCtTab> laListaEmpresas = this.poEntityManager
                .createNamedQuery("selEmpresasOrigenes")
                .setParameter("origenes", taOrigenes).getResultList();
        return laListaEmpresas;
    }

    /**
     * Realiza la busqueda de empresas relacionadas al usuario, origen y a la
     * lista de empresas especificados
     * 
     * @param toUsuario
     *            Usuario a filtrar
     * @param toOrigen
     *            Origen a filtrar
     * @param taEmpresas
     *            Lista de empresas a filtrar
     * 
     * @return Lista de empresas encontradas
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiEmpresaCtTab> seleccionarEmpresasByUsuOriEmp( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarEmpresasByUsuOriEmp
            XxcofidiUsuarioTab toUsuario, XxcofidiOrigenCtTab toOrigen,
            List<XxcofidiEmpresaCtTab> taEmpresas) {
        poLOGGER.info("seleccionarEmpresasByUsuOriEmp");
        List<XxcofidiEmpresaCtTab> laListaEmpresas = this.poEntityManager
                .createNamedQuery("selEmpresasByUsuOriEmp")
                .setParameter(1, toUsuario).setParameter(2, toOrigen)
                .setParameter(3, taEmpresas).getResultList();
        return laListaEmpresas;
    }

    /**
     * Realiza la busqueda de empresas relacionadas al usuario y origen
     * especificados, pero que no esten en la lista de empresas especificada
     * (empresas seleccionadas), lista usada para validar empresas existentes en
     * la modificacion de las empresas de un origen
     * 
     * @param toUsuario
     *            Usuario a filtrar
     * @param toOrigen
     *            Origen a filtrar
     * @param taEmpresas
     *            Lista de empresas a filtrar
     * 
     * @return Lista de empresas encontradas
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiEmpresaCtTab> seleccionarEmpresasExisByUsuOriNotEmp( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarEmpresasExisByUsuOriNotEmp
            XxcofidiUsuarioTab toUsuario, XxcofidiOrigenCtTab toOrigen,
            List<XxcofidiEmpresaCtTab> taEmpresasSelecc) {
        poLOGGER.info("seleccionarEmpresasExisByUsuOriNotEmp");

        // Buscar empresas actualmente registradas, para este origen
        List<XxcofidiEmpresaCtTab> laEmpresasRegistradas = this.poEntityManager
                .createNamedQuery("selEmpresasByUsuAndOri")
                .setParameter(1, toUsuario).setParameter(2, toOrigen)
                .getResultList();

        if (laEmpresasRegistradas.isEmpty()) {
            // sino tiene empresas registradas, no se hace nada mas
            return new ArrayList<XxcofidiEmpresaCtTab>(0);
        }
        // Filtrar con las empresas seleccionadas y registradas
        List<XxcofidiEmpresaCtTab> laEmpresasNuevas = this.poEntityManager
                .createNamedQuery("selEmpresasExisByOriEmpNotEmp")
                .setParameter(1, toOrigen).setParameter(2, taEmpresasSelecc)
                .setParameter(3, laEmpresasRegistradas).getResultList();
        return laEmpresasNuevas;
    }

    /**
     * Realiza la busqueda de empresas relacionadas al usuario y que sean
     * diferentes a los origenes especificados, Lista utilizada para detectar
     * las empresas eliminadas
     * 
     * @param toUsuario
     *            Usuario a filtrar
     * @param taOrigenes
     *            Lista de origenes a filtrar
     * 
     * @return Lista de empresas encontradas
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiEmpresaCtTab> seleccionarEmpresasByUsuNotOri( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarEmpresasByUsuNotOri
            XxcofidiUsuarioTab toUsuario, List<XxcofidiOrigenCtTab> taOrigenes) {
        poLOGGER.info("seleccionarEmpresasByUsuNotOri");
        List<XxcofidiEmpresaCtTab> laListaEmpresas = this.poEntityManager
                .createNamedQuery("selEmpresasByUsuNotOri")
                .setParameter(1, toUsuario).setParameter(2, taOrigenes)
                .getResultList();
        return laListaEmpresas;
    }

    /**
     * Realiza la busqueda de empresas relacionadas al usuario y los origenes
     * especificados que no esten en la lista de empresas especificada, Lista
     * utilizada para detectar las empresas eliminadas
     * 
     * @param toUsuario
     *            Usuario a filtrar
     * @param taOrigenes
     *            Lista de origenes a filtrar
     * @param taEmpresas
     *            Lista de empresas a filtrar
     * 
     * @return Lista de empresas encontradas
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiEmpresaCtTab> seleccionarEmpresasByUsuOriNotEmp( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarEmpresasByUsuOriNotEmp
            XxcofidiUsuarioTab toUsuario, List<XxcofidiOrigenCtTab> taOrigenes,
            List<XxcofidiEmpresaCtTab> taEmpresas) {
        poLOGGER.info("seleccionarEmpresasByUsuOriNotEmp");
        List<XxcofidiEmpresaCtTab> laListaEmpresas = this.poEntityManager
                .createNamedQuery("selEmpresasByUsuOriNotEmp")
                .setParameter(1, toUsuario).setParameter(2, taOrigenes)
                .setParameter(3, taEmpresas).getResultList();
        return laListaEmpresas;
    }

    /**
     * Realiza la busqueda de empresas relacionadas al origen especificado y que
     * esten en las empresas especificadas (seleccionadas)
     * 
     * @param toOrigen
     *            Origen del que se desea filtrar las empresas
     * 
     * @return Lista de empresas realacionadas al origen especificado
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiEmpresaCtTab> seleccionarEmpresasByOriAndEmp( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarEmpresasByOriAndEmp
            XxcofidiOrigenCtTab toOrigenes,
            List<XxcofidiEmpresaCtTab> taEmpresasSeleccionadas) {
        poLOGGER.info("seleccionarEmpresasByOriAndEmp");
        List<XxcofidiEmpresaCtTab> laListaEmpresas = this.poEntityManager
                .createNamedQuery("selEmpresasByOriAndEmp")
                .setParameter(1, toOrigenes)
                .setParameter(2, taEmpresasSeleccionadas).getResultList();
        return laListaEmpresas;
    }

    /**
     * Realiza la busqueda de las series dadas de alta en el sistema
     * 
     * @return Lista de series del sistema
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiSerieCtTab> seleccionarSeries() { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarSeries
        poLOGGER.info("selSeries");
        List<XxcofidiSerieCtTab> laListaSeries = this.poEntityManager
                .createNamedQuery("selSeries").getResultList();
        return laListaSeries;
    }

    /**
     * Metodo que realiza la busqueda de los origenes relacionados a la empresa
     * especificada
     * 
     * @param toEmpresa
     *            Empresa relacionada a los origenes
     * 
     * @return Lista de origenes relacionadas a la empresa especificada
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiOrigenCtTab> seleccionarOrigenesEmpresa( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarOrigenesEmpresa
            XxcofidiEmpresaCtTab toEmpresa) {
        poLOGGER.info("selOrigenesEmpresa");
        List<XxcofidiOrigenCtTab> laListaOrigenesEmpresa = this.poEntityManager
                .createNamedQuery("selOrigenesEmpresa")
                .setParameter(1, toEmpresa).getResultList();
        return laListaOrigenesEmpresa;
    }

    /**
     * Metodo que realiza la busqueda de las series relacionadas a la empresa
     * especificada
     * 
     * @param toEmpresa
     *            Empresa relacionada a las series
     * 
     * @return Lista de Series relacionadas a la empresa especificada
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiSerieCtTab> seleccionarSeriesEmpresa( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarSeriesEmpresa
            XxcofidiEmpresaCtTab toEmpresa) {
        poLOGGER.info("selSeriesEmpresa");
        List<XxcofidiSerieCtTab> laListaSeriesEmpresa = this.poEntityManager
                .createNamedQuery("selSeriesEmpresa")
                .setParameter(1, toEmpresa).getResultList();
        return laListaSeriesEmpresa;
    }

    /**
     * Metodo que realiza la busqueda de los origenes relacionadas al usuario
     * especificado
     * 
     * @param toUsuario
     *            Usuario relacionado a los origenes
     * 
     * @return Lista de origenes relacionados al usuario especificado
     */
    @SuppressWarnings("unchecked")
    public List<String> seleccionarOrigenesDescByUsuario( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarOrigenesDescByUsuario
            XxcofidiUsuarioTab toUsuario) {
        poLOGGER.info("seleccionarOrigenesDescByUsuario");
        List<String> laOrigenesUsuario = this.poEntityManager
                .createNamedQuery("selOrigenesDescByUsuario")
                .setParameter(1, toUsuario).getResultList();
        return laOrigenesUsuario;
    }

    /**
     * Metodo que realiza la busqueda de los origenes relacionadas al usuario
     * especificado
     * 
     * @param toUsuario
     *            Usuario relacionado a los origenes
     * 
     * @return Lista de origenes relacionados al usuario especificado
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiOrigenCtTab> seleccionarOrigenesByUsuario( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarOrigenesByUsuario
            XxcofidiUsuarioTab toUsuario) {
        poLOGGER.info("seleccionarOrigenesByUsuario");
        List<XxcofidiOrigenCtTab> laOrigenesUsuario = this.poEntityManager
                .createNamedQuery("selOrigenesByUsuario")
                .setParameter(1, toUsuario).getResultList();
        if (!laOrigenesUsuario.isEmpty()) {
            laOrigenesUsuario = Utils.eliminarDuplicados(laOrigenesUsuario);
        }
        return laOrigenesUsuario;
    }

    /**
     * Realiza la busqueda de origens relacionadas al usuario y que no se
     * encuentren entre la lista de origenes enviados (seleccionados), Lista
     * utilizada para detectar los origenes eliminados
     * 
     * @param toUsuario
     *            Usuario a filtrar
     * @param taOrigenesSelecc
     *            Lista de origenes a filtrar
     * 
     * @return Lista de origenes encontrados
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiOrigenCtTab> seleccionarOrigenesByUsuAndNotOrigen( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarOrigenesByUsuAndNotOrigen
            XxcofidiUsuarioTab toUsuario,
            List<XxcofidiOrigenCtTab> taOrigenesSelecc) {
        poLOGGER.info("seleccionarOrigenesByUsuAndNotOrigen");
        List<XxcofidiOrigenCtTab> laOrigenesUsuario = this.poEntityManager
                .createNamedQuery("selOrigenesByUsuAndNotOrigen")
                .setParameter(1, toUsuario).setParameter(2, taOrigenesSelecc)
                .getResultList();
        return laOrigenesUsuario;
    }

    /**
     * Realiza la busqueda de origens relacionadas al usuario y que no se
     * encuentren entre la lista de origenes enviados (seleccionados), Lista
     * utilizada para detectar los origenes eliminados
     * 
     * @param toUsuario
     *            Usuario a filtrar
     * @param toOrigen
     *            Origen a filtrar
     * 
     * @return Lista de origenes encontrados
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiOrigenCtTab> seleccionarOrigenesByUsuAndOri( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarOrigenesByUsuAndOri
            XxcofidiUsuarioTab toUsuario, XxcofidiOrigenCtTab toOrigen) {
        poLOGGER.info("seleccionarOrigenesByUsuAndOri");
        List<XxcofidiOrigenCtTab> laOrigenesUsuario = this.poEntityManager
                .createNamedQuery("selOrigenesByUsuAndOri")
                .setParameter(1, toUsuario).setParameter(2, toOrigen)
                .getResultList();
        return laOrigenesUsuario;
    }

    /**
     * Metodo que realiza la busqueda de los origenes relacionadas al usuario
     * especificado, para la consulta de facturas
     * 
     * @param toUsuario
     *            Usuario relacionado a los origenes
     * 
     * @return Lista de origenes relacionados al usuario especificado
     */
    @SuppressWarnings("unchecked")
    public List<String> seleccionarOrigenesUsuarioFacturas( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarOrigenesUsuarioFacturas
            XxcofidiUsuarioTab toUsuario) {
        poLOGGER.info("seleccionarOrigenesUsuarioFacturas");
        List<String> laOrigenesUsuario = this.poEntityManager
                .createNamedQuery("selOrigenesDescByUsuario")
                .setParameter(1, toUsuario).getResultList();
        if (!laOrigenesUsuario.isEmpty()) {
            laOrigenesUsuario = Utils.eliminarDuplicados(laOrigenesUsuario);
        }
        return laOrigenesUsuario;
    }

    /**
     * Metodo que realiza la busqueda de las empresas que le pertenecen a un
     * usuario
     * 
     * @param toUsuario
     *            Usuario al que estan realacionadas las empresas
     * 
     * @return Lista de empresas pertenecientes al usuario especificado
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiEmpresaCtTab> seleccionarEmpresasUsuario( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarEmpresasUsuario
            XxcofidiUsuarioTab toUsuario) {
        poLOGGER.info("selEmpresasUsuario");
        List<XxcofidiEmpresaCtTab> laListaEmpresasUsuario = this.poEntityManager
                .createNamedQuery("selEmpresasUsuario")
                .setParameter(1, toUsuario).getResultList();
        return laListaEmpresasUsuario;
    }

    /**
     * Metodo que realiza una busqueda de las 6 ultimas claves que un usuario a
     * modificado
     * 
     * @param toUsuario
     *            Usuario al que le pertenecen las claves historicas
     * 
     * @return Lista de claves historicas del usuario especificado
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiHistoricoClaveTab> seleccionarHistoricoClavesUsuario( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarHistoricoClavesUsuario
            XxcofidiUsuarioTab toUsuario) {
        poLOGGER.info("selHistoricoClavesUsuario");
        List<XxcofidiHistoricoClaveTab> laListaClaves = this.poEntityManager
                .createNamedQuery("selHistoricoClavesUsuario")
                .setParameter(1, toUsuario).setMaxResults(6).getResultList();
        return laListaClaves;
    }

    /**
     * Método que realiza una consulta de todos los usuarios para la generacion
     * del reporte de usuarios
     * 
     * @return laLista de todos los usuarios del sistema
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiUsuarioTab> seleccionarUsuRep() { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarUsuRep
        List<XxcofidiUsuarioTab> laListaUsuarios = this.poEntityManager
                .createNamedQuery("selUsuRep").getResultList();
        poLOGGER.info("Encontrados: " + laListaUsuarios.size());
        return laListaUsuarios;
    }

    /**
     * Realiza un conteo de los usuarios que tienen el rol especificado
     * 
     * @param toRolCtTab
     *            El rol que se desea validar/contar
     * 
     * @return El número de usuarios que tienen el rol especificado
     */
    public long seleccionarCountRol(XxcofidiRolCtTab toRolCtTab) { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarCountRol
        Long liUsuariosConRol = (Long) this.poEntityManager
                .createNamedQuery("selCountRol1").setParameter(1, toRolCtTab)
                .getSingleResult();
        poLOGGER.info("Usuarios con dicho rol: " + liUsuariosConRol);
        return liUsuariosConRol;
    }

    /**
     * Realiza un conteo de los usuarios que tienen el rol especificado
     * 
     * @param toRolCtTab
     *            El rol que se desea validar/contar
     * @param toUsuarioActual
     *            El usuario que se esta tratando/actualizando actualmente
     * 
     * @return El número de usuarios que tienen el rol especificado
     */
    public long seleccionarCountRol(XxcofidiRolCtTab toRolCtTab, // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarCountRol
            XxcofidiUsuarioTab toUsuarioActual) {
        Long liUsuariosConRol = (Long) this.poEntityManager
                .createNamedQuery("selCountRol2").setParameter(1, toRolCtTab)
                .setParameter(2, toUsuarioActual).getSingleResult();
        poLOGGER.info("Usuarios con dicho rol: " + liUsuariosConRol);
        return liUsuariosConRol;
    }

    /**
     * Metodo que realiza una busqueda de un origen por medio de su descripcion
     * 
     * @param tsOrigen
     *            Origen que se desea buscar
     * 
     * @return Un objeto XxcofidiOrigenCtTab o null en caso de no encontrar
     *         informacion en el sistema
     */
    @SuppressWarnings("unchecked")
    public XxcofidiOrigenCtTab seleccionarOrigenByOrigen(String tsOrigen) { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarOrigenByOrigen
        poLOGGER.info("seleccionarOrigenByOrigen");
        List<XxcofidiOrigenCtTab> laListaOrigenes = this.poEntityManager
                .createNamedQuery("selOrigenByOrigen")
                .setParameter(1, tsOrigen).getResultList();
        return laListaOrigenes.isEmpty() ? null : laListaOrigenes.get(0);
    }

    /**
     * Realiza una consulta de los registros de paginacion utilizados en las
     * consultas
     * 
     * @return Lista de las paginas
     */
    @SuppressWarnings("unchecked")
    @Factory(scope = ScopeType.PAGE, value = "listaPaginas")
    public List<XxcofidiPaginacionCtTab> seleccionarPaginas() { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarPaginas
        List<XxcofidiPaginacionCtTab> laListaPaginas = this.poEntityManager
                .createNamedQuery("selPaginas").getResultList();
        poLOGGER.info("selPaginas: " + laListaPaginas.size());
        return laListaPaginas;
    }

    /**
     * Metodo que realiza una busqueda de un origen por medio de su estado
     * 
     * @param toEstado
     *            Estado/status que se desea buscar
     * 
     * @return Una lista de origenes con el estado especifiado
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiOrigenCtTab> seleccionarOrigenesByEstado( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarOrigenesByEstado
            XxcofidiEstadoCtTab toEstado) {
        poLOGGER.info("selOrigenesByEstado");
        List<XxcofidiOrigenCtTab> laListaOrigenes = this.poEntityManager
                .createNamedQuery("selOrigenesByEstado")
                .setParameter(1, toEstado).getResultList();
        return laListaOrigenes;
    }

    /**
     * Método que realiza una búsqueda de un usuario dl registro de login's por
     * medio de su identificador foraneo de usuario
     * 
     * @param toUsuario
     *            Usuario a buscar
     * 
     * @return Usuario encontrado o null en caso contrario
     */
    @SuppressWarnings("unchecked")
    public XxcofidiUsuarioLoginTab seleccionarUsrLoginByUsu( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarUsrLoginByUsu
            XxcofidiUsuarioTab toUsuario) {
        List<XxcofidiUsuarioLoginTab> laUsuariosLogin = this.poEntityManager
                .createNamedQuery("selUsrLoginByUsu")
                .setParameter(1, toUsuario).getResultList();
        return laUsuariosLogin.isEmpty() ? null : laUsuariosLogin.get(0);
    }

    /**
     * Metodo que selecciona una lista de documentos relacionados a una factura
     * por medio de su identificador y el tipo de documento
     * 
     * @param taIdsDocumentos
     *            Lista de identificadores de los documentos
     * @param tbPdf
     *            Indica si es pdf o xml
     * 
     * @return Lista de documentos
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiDocumentoTab> seleccionarDocsFact( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarDocsFact
            List<BigDecimal> taIdsDocumentos, boolean tbPdf) {
        poLOGGER.info("seleccionarDocsFact, taIdsDocumentos.size(): "
                + taIdsDocumentos.size());
        List<XxcofidiDocumentoTab> laListaDocs = this.poEntityManager
                .createNamedQuery(
                        tbPdf ? "selDocFactPdfById" : "selDocFactXmlById")
                .setParameter("ids", taIdsDocumentos).getResultList();
        return laListaDocs;
    }

    /**
     * Metodo que genera una lista de usuarios ldap registrados en el sistema
     * 
     * @return Lista de usuarios LDAP
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiUsuarioLdapTab> seleccionarUsuariosLdap() { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarUsuariosLdap
        poLOGGER.info("seleccionarUsuariosLdap");
        List<XxcofidiUsuarioLdapTab> laUsuariosLdap = this.poEntityManager
                .createNamedQuery("selUsuariosLdap").getResultList();
        return laUsuariosLdap;
    }

    /**
     * Metodo que genera una lista de usuarios de correo registrados en el
     * sistema
     * 
     * @return Lista de usuarios de correo
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiUsuarioCorreoTab> seleccionarUsuariosCorreo() { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarUsuariosCorreo
        poLOGGER.info("seleccionarUsuariosCorreo");
        List<XxcofidiUsuarioCorreoTab> laUsuariosCorreo = this.poEntityManager
                .createNamedQuery("selUsuariosCorreo").setMaxResults(1)
                .getResultList();
        return laUsuariosCorreo;
    }

    /**
     * Metodo que genera una lista de objetos XxcofidiEmpresaCtTab, relacionada
     * al usuario y a las empresas especificadas
     * 
     * @return Lista de usuarios de correo
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiEmpresaCtTab> seleccionarOriEmpUsu( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarOriEmpUsu
            XxcofidiUsuarioTab toUsuario,
            List<XxcofidiEmpresaCtTab> taEmpresasSeleccionadas) {
        poLOGGER.info("seleccionarOriEmpUsu");
        List<XxcofidiEmpresaCtTab> laOriEmpUsu = this.poEntityManager
                .createNamedQuery("selOriEmpUsu")
                .setParameter("usr", toUsuario)
                .setParameter("empresas", taEmpresasSeleccionadas)
                .getResultList();
        return laOriEmpUsu;
    }

    /**
     * Metodo que selecciona un parametro correspondiente al id especificado
     * 
     * @return Objeto de parametro deseado
     */
    @SuppressWarnings("unchecked")
    public XxcofidiParametroCtTab seleccionarParametroById(BigDecimal toId) { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarParametroById
        poLOGGER.info("selParametroById");
        List<XxcofidiParametroCtTab> laParametros = this.poEntityManager
                .createNamedQuery("selParametroById")
                .setParameter(1, new XxcofidiParametroCtTab(toId))
                .getResultList();
        return laParametros.isEmpty() ? null : laParametros.get(0);
    }

    /**
     * Metodo que selecciona un parametro correspondiente al id especificado
     * 
     * @return Objeto de parametro deseado
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiFacturaTab> seleccionarFacturaByUUID(String tsUUID) { // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarFacturaByUUID
        poLOGGER.info("seleccionarFacturaByUUID(): " + tsUUID);
        List<XxcofidiFacturaTab> laFacturas = this.poEntityManager
                .createNamedQuery("selFacturaByUUID").setParameter(1, tsUUID)
                .getResultList();
        return laFacturas;
    }

    /**
     * Metodo que devuelve los documentos relacionados a una lista de facturas

     * @param taFacturas Lista de facturas
     * @return Lista de documentos
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiDocumentoTab> seleccionarDocumentosByFacturas( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarDocumentosByFacturas
            List<XxcofidiFacturaTab> taFacturas) {
        poLOGGER.info("seleccionarDocumentosByFacturas(): " + taFacturas.size());
        List<XxcofidiDocumentoTab> laDocumentos = this.poEntityManager
                .createNamedQuery("selDocumentosByFacturas").setParameter(1, taFacturas)
                .getResultList();
        return laDocumentos;
    }

    /**
     * Seleccionar los documentos (CFDI's) relacionados a una factura
     * 
     * @param toFactura
     *            Factura a filtrar
     * @return Lista de documentos asociados a la factura especificada
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiCfdiRelacionadoTab> seleccionarCFDIRelByFactura( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarCFDIRelByFactura
            XxcofidiFacturaTab toFactura) {
        poLOGGER.info("seleccionarCFDIRelByFactura()");
        List<XxcofidiCfdiRelacionadoTab> laDocsRel = this.poEntityManager
                .createNamedQuery("selectCFDIRelByFactura")
                .setParameter(1, toFactura).getResultList();
        return laDocsRel;
    }

    /**
     * Seleccionar los pagos relacionados a un CFDI relacionado
     * 
     * @param toFactura
     *            Factura a filtrar
     * @return Lista de pagos asociados a la Factura
     */
    @SuppressWarnings("unchecked")
    public List<XxcofidiCfdiPagoTab> seleccionarPagosByFactura( // DMAP Comment : Dead Code Detected - The Following Method has no reference seleccionarPagosByFactura
            XxcofidiCfdiRelacionadoTab toFactura) {
        poLOGGER.info("seleccionarPagosByFactura()");
        List<XxcofidiCfdiPagoTab> laDocsRel = this.poEntityManager
                .createNamedQuery("selPagosByFactura")
                .setParameter(1, toFactura).getResultList();
        return laDocsRel;
    }

}
