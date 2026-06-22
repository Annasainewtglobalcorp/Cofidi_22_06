/*
 * Project: COFIDI
 * 
 * File: XxcofidiUsuarioTabHome.java
 * 
 * Created on: Marzo 20, 2015 at 16:59
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.session;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;

import mx.com.televisa.cofidi.commonbd.Bitacorabd;
import mx.com.televisa.cofidi.commonbd.Commonbd;
import mx.com.televisa.cofidi.dto.UsuarioDTO;
import mx.com.televisa.cofidi.entity.XxcofidiBitacoraTab;
import mx.com.televisa.cofidi.entity.XxcofidiEmpresaCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiEmpresaSerieUsuTab;
import mx.com.televisa.cofidi.entity.XxcofidiEstadoCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiHistoricoClaveTab;
import mx.com.televisa.cofidi.entity.XxcofidiOrigenCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiRolCtTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuOriEmpTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioLdapTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioLoginTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioOrigenTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;
import mx.com.televisa.cofidi.entity.modelos.ModeloConsultaOrigen;
import mx.com.televisa.cofidi.entity.modelos.ModeloConsultaSerie;
import mx.com.televisa.cofidi.entity.modelos.ModeloEmpresa;
import mx.com.televisa.cofidi.ldap.LDAP;
import mx.com.televisa.cofidi.utilities.Constantes;
import mx.com.televisa.cofidi.utilities.EncryptUtil;
import mx.com.televisa.cofidi.utilities.Reporte;
import mx.com.televisa.cofidi.utilities.Utils;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;
import org.jboss.seam.annotations.Synchronized;
import org.jboss.seam.core.Expressions;
import org.jboss.seam.framework.EntityHome;

/*
 * Clase Home para el entity XxcofidiUsuarioTab
 * 
 * @author ItWeb / Autogenerado por hbm2java
 * 
 * Implementacion de la clase Home de Seam para manejar las operaciones de
 * persistencia
 * 
 * @version 1.0.0
 * 
 * @date Marzo 20, 2015 at 16:59
 */
@Name("xxcofidiUsuarioTabHome")
@Scope(ScopeType.SESSION)
@Synchronized(timeout = 5000)
public class XxcofidiUsuarioTabHome extends EntityHome<XxcofidiUsuarioTab> {

    // Variable autogenerada por la herramienta
    private static final long          serialVersionUID = -7779829244544365290L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID

    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiEstadoCtTabHome            xxcofidiEstadoCtTabHome;
    // Variable autogenerada por la herramienta
    @In(create = true)
    XxcofidiRolCtTabHome               xxcofidiRolCtTabHome;

    @In(value = "#{commonbd}")
    private Commonbd                   poCommonbd;
    @In(value = "#{entityManager}")
    private EntityManager              poEntityManager;
    @In(value = "#{usr}")
    private XxcofidiUsuarioTab         poUsuarioSession;

    private XxcofidiUsuarioTab         poUsuarioBuscado = null;
    private UsuarioDTO                 poDto            = new UsuarioDTO();
    private ModeloConsultaOrigen       poModeloOrigen   = null;
    private ModeloConsultaSerie        poModeloSerie    = null;
    private ModeloEmpresa              poModeloEmpresa  = null;
    private List<XxcofidiOrigenCtTab> paOrigenesUsr     = new ArrayList<XxcofidiOrigenCtTab>(
                                                                0);
    private List<XxcofidiOrigenCtTab>  paOrigenesSelecc = new ArrayList<XxcofidiOrigenCtTab>(
                                                                0);
    private List<XxcofidiEmpresaCtTab> paEmpSelecc      = new ArrayList<XxcofidiEmpresaCtTab>(
                                                                0);

    // Metodo autogenerado por la herramienta
    public void setXxcofidiUsuarioTabUsuarioPk(BigDecimal id) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setXxcofidiUsuarioTabUsuarioPk
        setId(id);
    }

    // Metodo autogenerado por la herramienta
    public BigDecimal getXxcofidiUsuarioTabUsuarioPk() {
        return (BigDecimal) getId();
    }

    // Metodo autogenerado por la herramienta
    @Override
    protected XxcofidiUsuarioTab createInstance() {
        XxcofidiUsuarioTab xxcofidiUsuarioTab = new XxcofidiUsuarioTab();
        return xxcofidiUsuarioTab;
    }

    // Metodo autogenerado por la herramienta
    public void load() { // DMAP Comment : Dead Code Detected - The Following Method has no reference load
        if (isIdDefined()) {
            wire();
        }
    }

    // Metodo autogenerado por la herramienta
    public void wire() {
        getInstance();
        XxcofidiEstadoCtTab xxcofidiEstadoCtTab = xxcofidiEstadoCtTabHome
                .getDefinedInstance();
        if (xxcofidiEstadoCtTab != null) {
            getInstance().setXxcofidiEstadoCtTab(xxcofidiEstadoCtTab);
        }
        XxcofidiRolCtTab xxcofidiRolCtTab = xxcofidiRolCtTabHome
                .getDefinedInstance();
        if (xxcofidiRolCtTab != null) {
            getInstance().setXxcofidiRolCtTab(xxcofidiRolCtTab);
        }
    }

    // Metodo autogenerado por la herramienta
    public boolean isWired() { // DMAP Comment : Dead Code Detected - The Following Method has no reference isWired
        if (getInstance().getXxcofidiEstadoCtTab() == null)
            return false;
        if (getInstance().getXxcofidiRolCtTab() == null)
            return false;
        return true;
    }

    // Metodo autogenerado por la herramienta
    public XxcofidiUsuarioTab getDefinedInstance() {
        return isIdDefined() ? getInstance() : null;
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiEmpresaSerieUsuTab> getXxcofidiEmpresaSerieUsuTabs() {
        return getInstance() == null ? null
                : new ArrayList<XxcofidiEmpresaSerieUsuTab>(getInstance()
                        .getXxcofidiEmpresaSerieUsuTabs());
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiUsuarioOrigenTab> getXxcofidiUsuarioOrigenTabs() {
        return getInstance() == null ? null
                : new ArrayList<XxcofidiUsuarioOrigenTab>(getInstance()
                        .getXxcofidiUsuarioOrigenTabs());
    }

    // Metodo autogenerado por la herramienta
    public List<XxcofidiBitacoraTab> getXxcofidiBitacoraTabs() {
        return getInstance() == null ? null
                : new ArrayList<XxcofidiBitacoraTab>(getInstance()
                        .getXxcofidiBitacoraTabs());
    }

    @Override
    protected void initDefaultMessages() { // DMAP Comment : Dead Code Detected - The Following Method has no reference initDefaultMessages
        Expressions loExpressions = new Expressions();
        if (this.getCreatedMessage() == null) {
            this.setCreatedMessage(loExpressions
                    .createValueExpression(Constantes.lsCAD_VACIA));
        }
        if (this.getUpdatedMessage() == null) {
            this.setUpdatedMessage(loExpressions
                    .createValueExpression(Constantes.lsCAD_VACIA));
        }
        if (this.getDeletedMessage() == null)
            this.setDeletedMessage(loExpressions
                    .createValueExpression(Constantes.lsCAD_VACIA));
    }

    // Metodo autogenerado por la herramienta
    @Override
    public EntityManager getPersistenceContext() {
        if (!super.getPersistenceContext().isOpen()) {
            super.setPersistenceContext(null);
        }
        return super.getPersistenceContext();
    }

    /**
     * Metodo para inicializar las listas asociadas
     */
    public void inicializaListas() {
        paOrigenesSelecc = new ArrayList<XxcofidiOrigenCtTab>(0);
        paEmpSelecc = new ArrayList<XxcofidiEmpresaCtTab>(0);
        poModeloEmpresa = new ModeloEmpresa();
    }

    /**
     * Metodo para limpiar las instancias
     */
    public void limpiarInstancias() {
        limpiarInstancia();
        inicializaListas();
        poDto = new UsuarioDTO();
    }

    /**
     * Se limpia la instancia
     */
    public void limpiarInstancia() {
        clearDirty();
        clearInstance();
        setInstance(createInstance());
        setPoUsuarioBuscado(null);
    }

    /***
     * Metodo getter del objeto ModeloConsultaOrigen
     * 
     * @return
     *         ModeloConsultaOrigen
     */
    public ModeloConsultaOrigen getModeloOrigen() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getModeloOrigen
        if (poModeloOrigen == null) {
            poModeloOrigen = new ModeloConsultaOrigen(
                    poCommonbd.seleccionarOrigenes());
        }
        return poModeloOrigen;
    }

    /***
     * Metodo getter del objeto ModeloEmpresa
     * 
     * @return
     *         ModeloEmpresa
     */
    public ModeloEmpresa getModeloEmpresa() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getModeloEmpresa
        if (poModeloEmpresa == null) {
            poModeloEmpresa = new ModeloEmpresa(
                    poCommonbd.seleccionarEmpresas());
        }
        return poModeloEmpresa;
    }

    /***
     * Metodo getter del objeto ModeloConsultaSerie
     * 
     * @return
     *         ModeloConsultaSerie
     */
    public ModeloConsultaSerie getModeloSerie() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getModeloSerie
        if (poModeloSerie == null) {
            poModeloSerie = new ModeloConsultaSerie(
                    poCommonbd.seleccionarSeries());
        }
        return poModeloSerie;
    }

    /***
     * Metodo getter del objeto poUsuarioBuscado
     * 
     * @return
     *         poUsuarioBuscado
     */
    public XxcofidiUsuarioTab getPoUsuarioBuscado() {
        return poUsuarioBuscado;
    }

    /***
     * Metodo setter del objeto poUsuarioBuscado
     * 
     * @param tPoUsuarioBuscado
     */
    public void setPoUsuarioBuscado(XxcofidiUsuarioTab tPoUsuarioBuscado) {
        poUsuarioBuscado = tPoUsuarioBuscado;
    }

    /***
     * Metodo getter de la lista de objetos XxcofidiEmpresaCtTab
     * 
     * @return XxcofidiOrigenCtTab
     */
    public List<XxcofidiOrigenCtTab> getPaOrigenesUsr() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPaOrigenesUsr
        return paOrigenesUsr;
    }

    /***
     * Metodo setter de la lista de objetos XxcofidiEmpresaCtTab
     * 
     * @param paOrigenesUsr
     */
    public void setPaOrigenesUsr(List<XxcofidiOrigenCtTab> paOrigenesUsr) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPaOrigenesUsr
        this.paOrigenesUsr = paOrigenesUsr;
    }

    /***
     * Metodo getter de la lista de objetos XxcofidiOrigenCtTab
     * 
     * @return List<XxcofidiOrigenCtTab>
     */
    public List<XxcofidiOrigenCtTab> getOrigenesSelecc() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getOrigenesSelecc
        return paOrigenesSelecc;
    }

    /***
     * Metodo setter de la lista de objetos XxcofidiOrigenCtTab
     * 
     * @param origenesSelecc
     */
    public void setOrigenesSelecc(List<XxcofidiOrigenCtTab> origenesSelecc) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setOrigenesSelecc
        this.paOrigenesSelecc = origenesSelecc;
    }

    /***
     * Metodo getter de la lista de objetos XxcofidiEmpresaCtTab
     * 
     * @return
     *         List<XxcofidiEmpresaCtTab>
     */
    public List<XxcofidiEmpresaCtTab> getEmpSelecc() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getEmpSelecc
        return paEmpSelecc;
    }

    /***
     * Metodo setter de la lista de objetos XxcofidiEmpresaCtTab
     * 
     * @param toEmpSelecc
     */
    public void setEmpSelecc(List<XxcofidiEmpresaCtTab> toEmpSelecc) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setEmpSelecc
        this.paEmpSelecc = toEmpSelecc;
    }

    /***
     * Metodo getter del objeto UsuarioDTO
     * 
     * @return
     *         UsuarioDTO
     */
    public UsuarioDTO getDto() {
        return poDto;
    }

    /**
     * Dar de alta un nuevo usuario de forma manual (Desde la pantalla de alta)
     * 
     * @return
     */
    public String altaUsuario() {
        try {
            // Si el usuario es LDAP, no tomar en cuenta esta bandera
            if (getInstance().getTipoUsuario() == Constantes.lbUSUARIO_LDAP) {
                getInstance().setCambiarContrasenia(false);
            }

            // Para validar el rol
            if (!isRolValido(xxcofidiRolCtTabHome.getInstance().getIdRolPk()
                    .intValue())) {
                return Constantes.lsCAD_VACIA;
            }

            wire();
            // Para resetear los intentos de logeo cuando tenga estatus ACTIVO
            if (getInstance().getXxcofidiEstadoCtTab()
                    .getIdEstadoPk().equals(Constantes.loSTS_ACTIVO)) {
                getInstance().setIntentosLogeo(0);
            }
            // Para editar el usuario
            if (getXxcofidiUsuarioTabUsuarioPk() != null) {
                // Encriptar la contrasenia
                poDto.setContrasenia2(EncryptUtil.encriptarContrasenia(poDto
                        .getContrasenia1()));
                getInstance().setCveUsuario(poDto.getContrasenia2());

                // Para registrar el ABC
                if (getInstance().getTipoUsuario()
                            == Constantes.lbUSUARIO_COFIDI
                        && getInstance().getCambiarContrasenia()
                            != getPoUsuarioBuscado().getCambiarContrasenia()) {
                    // Solo aplica para usuarios tipo COFIDI
                    registrarBitacoraABC(
                            Constantes.lsEVENTO_CAMBIO,
                            Utils.validarSiNO(getInstance()
                                    .getCambiarContrasenia()) +
                                    " REALIZAR CAMBIO DE CONTRASEÑA "
                                    + "EN EL SIGUIENTE INICIO DE SESION");
                }

                if (!getInstance().getXxcofidiEstadoCtTab()
                        .getIdEstadoPk().equals(
                                getPoUsuarioBuscado().getXxcofidiEstadoCtTab()
                                        .getIdEstadoPk())) {
                    if (getInstance().getXxcofidiEstadoCtTab()
                            .getIdEstadoPk().equals(Constantes.loSTS_BAJA)
                            || getInstance()
                                    .getXxcofidiEstadoCtTab()
                                    .getIdEstadoPk()
                                    .equals(Constantes.
                                            loSTS_BAJA_POR_INACTIVIDAD)) {
                        registrarBitacoraABC(
                                Constantes.lsEVENTO_BAJA,
                                Constantes.lsEVENTO_BAJA);
                    }
                    // Se cambio el Status
                    registrarBitacoraABC(
                            Constantes.lsEVENTO_CAMBIO,
                            "CAMBIO DE ESTADO DE: "
                                    + getPoUsuarioBuscado()
                                            .getXxcofidiEstadoCtTab()
                                            .getEstado() + " A: " +
                                    getInstance().getXxcofidiEstadoCtTab()
                                            .getEstado());
                }

                return actualizarUsuario();
            }

            // Validar que el username no exista en la base de datos
            XxcofidiUsuarioTab loExisteUsuario = poCommonbd
                    .seleccionarUsuById(getInstance().getUserName());
            if (loExisteUsuario != null) {
                Utils.agregarMensaje("Error en el id del usuario, el valor ya "
                        + "existe en el sistema",
                        Utils.liERROR, "idUsuario");
                return Constantes.lsCAD_VACIA;
            }

            if (getInstance().getTipoUsuario() == Constantes.lbUSUARIO_LDAP) {
                // Si el usuario es LDAP, no tomar en cuenta esta bandera
                getInstance().setCambiarContrasenia(false);
            }
            // Se encripta la contraseña asignada por el administrrador de
            // usuarios
            getInstance().setCveUsuario(EncryptUtil.encriptarContrasenia(poDto
                    .getContrasenia1()));

            getInstance().setFecCreacion(new Date());

            poEntityManager.persist(getInstance());
            poEntityManager.flush();

            Utils.agregarMsgInfo("Registro guardado correctamente");

            registrarBitacoraABC(Constantes.lsEVENTO_ALTA,
                    "Usuario nuevo con rol: "
                            + xxcofidiRolCtTabHome.getInstance().getRol());

            limpiarInstancia();
            poDto = new UsuarioDTO();
            paOrigenesUsr = null;
            paEmpSelecc = null;

        } catch (Exception e) {
            Utils.agregarMsgError("Error al guardar el usuario");
            error("Error al guardar el usuario", e);
        }
        return Constantes.lsPATH_USUARIOS_CONSULTA;
    }

    /**
     * Envia a registrar el evento especificado
     * 
     * @param tsEvento
     *            Evento ABC a registrar
     * @param tsDescripcion
     *            Descripcion del evento registrado
     */
    private void registrarBitacoraABC(String tsEvento, String tsDescripcion) {
        info("EVENTO: " + tsDescripcion);
        Bitacorabd loBitacora = new Bitacorabd();
        loBitacora.insertarEventoABC(tsEvento, tsDescripcion,
                poUsuarioSession, getInstance(), poEntityManager);
    }

    /**
     * Registrar eventos ABC de empresa
     * 
     * @param toEmpresa
     *            Empresa que se desea registrar
     * 
     * @param tbAlta
     *            Indica si es alta (true) o baja (false)
     */
    private void registrarEmpresaABC(XxcofidiEmpresaCtTab toEmpresa,
            boolean tbAlta) {
        StringBuilder loSBDesc = null;
        String lsEvento = null;
        if (tbAlta) {
            loSBDesc = new StringBuilder("SE ASIGNO LA EMPRESA: ");
            lsEvento = Constantes.lsEVENTO_ALTA;
        } else {
            loSBDesc = new StringBuilder("SE ELIMINO LA EMPRESA: ");
            lsEvento = Constantes.lsEVENTO_CAMBIO;
        }
        loSBDesc.append(toEmpresa.getNomEmpresa());
        loSBDesc.append(", RFC: ");
        loSBDesc.append(toEmpresa.getRfc());

        // Validar que no supere el tamaño permitido en el campo
        String lsDescripcion = loSBDesc.length() >= 255 ? loSBDesc
                .substring(0, 254) : loSBDesc.toString();

        registrarBitacoraABC(lsEvento, lsDescripcion);
    }

    /**
     * Verifica que el rol que se trata de dar de alta sea valido
     * 
     * @param tiIdRol
     *            Identificador del rol del usuario a validar
     * 
     * @return <b>true</b> si es válido <b>false</b> en caso contrario
     */
    private boolean isRolValido(int tiIdRol) {
        if (getXxcofidiUsuarioTabUsuarioPk() == null) {
            // Para que solo se afecte en el alta
            getInstance().setConsultarUsuarios(false);
            getInstance().setGenerarReporteUsuarios(false);
            getInstance().setAdministrarUsuarios(false);
            getInstance().setConsultarBitacora(false);
            getInstance().setConsultarDocumentos(false);
            getInstance().setAdministrarCatalogos(false);
        }
        switch (tiIdRol) {
        case Constantes.liROL_ADMIN_USUARIO:
            long liUsuariosRolAdminUsu = 0L;
            // Para editar el usuario
            if (getXxcofidiUsuarioTabUsuarioPk() != null) {
                liUsuariosRolAdminUsu = poCommonbd
                        .seleccionarCountRol(
                                xxcofidiRolCtTabHome.getInstance(),
                                getInstance());
            } else {
                liUsuariosRolAdminUsu = poCommonbd
                        .seleccionarCountRol(
                        xxcofidiRolCtTabHome.getInstance());
            }
            if (getXxcofidiUsuarioTabUsuarioPk() != null
                    && getInstance().getIdUsuarioPk().equals(
                            poUsuarioSession.getIdUsuarioPk())
                    && poUsuarioSession.getXxcofidiRolCtTab().getIdRolPk()
                            .intValue() == tiIdRol) {
                // El usuario administrador de usuarios
                liUsuariosRolAdminUsu --;
            }
            // Solo se permiten dos usuario administrador de usuarios
            if (liUsuariosRolAdminUsu >= 2) {
                Utils.agregarMsgError("Se ha alcanzado el número máximo de "
                        + "usuarios permitidos para el rol "
                        + "'Administrador de Usuarios'");
                return false;
            }
            getInstance().setConsultarUsuarios(true);
            getInstance().setGenerarReporteUsuarios(true);
            getInstance().setAdministrarUsuarios(true);
            getInstance().setConsultarBitacora(true);
            break;
        case Constantes.liROL_ADMIN_SISTEMA:
            long liUsuariosRolAdminSist = 0L;
            // Para editar el usuario
            if (getXxcofidiUsuarioTabUsuarioPk() != null) {
                liUsuariosRolAdminSist = poCommonbd
                        .seleccionarCountRol(
                                xxcofidiRolCtTabHome.getInstance(),
                                getInstance());
            } else {
                liUsuariosRolAdminSist = poCommonbd
                        .seleccionarCountRol(
                        xxcofidiRolCtTabHome.getInstance());
            }
            if (getXxcofidiUsuarioTabUsuarioPk() != null
                    && getInstance().getIdUsuarioPk().equals(
                            poUsuarioSession.getIdUsuarioPk())
                    && poUsuarioSession.getXxcofidiRolCtTab().getIdRolPk()
                            .intValue() == tiIdRol) {
                // El usuario administrador de sistema
                liUsuariosRolAdminSist --;
            }
            // Solo se permiten un usuario administradore de sistema
            if (liUsuariosRolAdminSist >= 1) {
                Utils.agregarMsgError("Se ha alcanzado el número máximo de "
                        + "usuarios permitidos para el rol "
                        + "'Administrador del Sistema'");
                return false;
            }
            getInstance().setAdministrarCatalogos(true);
            break;
        case Constantes.liROL_CONSULTA:
            getInstance().setConsultarDocumentos(true);
            break;
        case Constantes.liROL_AUDITORIA:
            long liUsuariosRolAudit = 0L;
            // Para editar el usuario
            if (getXxcofidiUsuarioTabUsuarioPk() != null) {
                liUsuariosRolAudit = poCommonbd
                        .seleccionarCountRol(
                                xxcofidiRolCtTabHome.getInstance(),
                                getInstance());
            } else {
                liUsuariosRolAudit = poCommonbd
                        .seleccionarCountRol(
                        xxcofidiRolCtTabHome.getInstance());
            }
            if (getXxcofidiUsuarioTabUsuarioPk() != null
                    && getInstance().getIdUsuarioPk().equals(
                            poUsuarioSession.getIdUsuarioPk())
                    && poUsuarioSession.getXxcofidiRolCtTab().getIdRolPk()
                            .intValue() == tiIdRol) {
                // El usuario auditoria
                liUsuariosRolAudit --;
            }
            // Solo se permiten un usuario Auditor
            if (liUsuariosRolAudit >= 1) {
                Utils.agregarMsgError("Se ha alcanzado el número máximo de "
                        + "usuarios permitidos para el rol 'Auditoría'");
                return false;
            }
            getInstance().setGenerarReporteUsuarios(true);
            getInstance().setConsultarBitacora(true);
            break;
        }
        return true;
    }

    /**
     * Valida que el password/contrasenia que se desea cambiar cumpla con las
     * politicas de seguridad requeridas
     * 
     * @return <b>true</b> si la contrasenia es valida y <b>false</b> en caso
     *         contrario
     */
    private boolean isPasswordValido() {
        // Valida que cumpla con la complejidad requerida por Televisa
        // La longuitud minima de 8
        if (poDto.getContrasenia1().length() < 8) {
            Utils.agregarMsgError("Error en la contrasenia, debe tener como "
                    + "mínimo 8 caracteres");
            return false;
        }
        char[] laContrasenia = poDto.getContrasenia1().toCharArray();
        boolean lbContieneMayusculas = false;
        boolean lbContieneMinusculas = false;
        boolean lbContieneNumeros = false;
        boolean lbContieneCaracteresEspeciales = false;

        for(char lcCaracter : laContrasenia) {
            if (Character.isUpperCase(lcCaracter)) {
                // Debe contener al menos una mayúscula
                lbContieneMayusculas = true;
            } else if (Character.isLowerCase(lcCaracter)) {
                // Debe contener al menos una minuscula
                lbContieneMinusculas = true;
            } else if (Character.isDigit(lcCaracter)) {
                // Debe contener al menos un caracter numérico
                lbContieneNumeros = true;
            } else if (Constantes.lsCARACTERES_VALIDOS.indexOf(String
                    .valueOf(lcCaracter)) >= 0) {
                // Debe contener al menos un caracter especial
                lbContieneCaracteresEspeciales = true;
            }
        }
        if (!(lbContieneMayusculas && lbContieneMinusculas
                && lbContieneNumeros
                && lbContieneCaracteresEspeciales)) {
            // Sino cumple con todas las políticas, no es válida
            Utils.agregarMsgError("La contraseña no cumple con los "
                    + "requerimientos mínimos de seguridad requeridos.");
            Utils.agregarMensaje(
                    "Es requerido el uso de mayúsculas, minúsculas, "
                            + "números y alguno de los caracteres especiales:\n"
                            + Constantes.lsCARACTERES_VALIDOS,
                    Utils.liERROR, "contrasenia1");
            return false;
        }

        // Se validan que no se repita la clave escrita en el historico
        List<XxcofidiHistoricoClaveTab> laClavesHistoricas = poCommonbd
                .seleccionarHistoricoClavesUsuario(getInstance());
        for(XxcofidiHistoricoClaveTab loHistCveUsuario : laClavesHistoricas) {

            if (loHistCveUsuario.getCveUsuario()
                    .equals(poDto.getContrasenia2())
                    || EncryptUtil.desencriptarContrasenia(
                            loHistCveUsuario.getCveUsuario()).contains(
                            poDto.getContrasenia1())) {
                Utils.agregarMsgError("Error en la clave, no se puede "
                        + "utilizar la misma clave ni contenerla en 6 cambios "
                        + "de contraseña anteriores");
                poDto.setContrasenia2(poDto.getContrasenia1());
                return false;
            }
        }

        if (laClavesHistoricas.size() < 6) {
            // Se inserta un nuevo registro
            XxcofidiHistoricoClaveTab loHistoricoClaveNuevo =
                new XxcofidiHistoricoClaveTab();
            loHistoricoClaveNuevo.setXxcofidiUsuarioTab(getInstance());
            loHistoricoClaveNuevo.setCveUsuario(poDto.getContrasenia2());
            loHistoricoClaveNuevo.setFecMovimiento(new Date());
            poEntityManager.persist(loHistoricoClaveNuevo);
        } else {
            // Se sobre escribe la ultima
            laClavesHistoricas.get(5).setFecMovimiento(new Date());
            laClavesHistoricas.get(5).setCveUsuario(poDto.getContrasenia2());
            poEntityManager.merge(laClavesHistoricas.get(5));
        }

        poEntityManager.flush();

        getInstance().setCveUsuario(poDto.getContrasenia2());

        return true;
    }

    /**
     * Metodo para actualizar un usuario seteado
     * 
     * @return
     */
    public String actualizarUsuario() {
        try {
            getInstance().setFecUltimaModificacion(new Date());

            wire();
            poEntityManager.merge(getInstance());
            poEntityManager.flush();

            Utils.agregarMsgInfo("Usuario actualizado correctamente");

            limpiarInstancias();
            poDto = new UsuarioDTO();
        } catch (Exception e) {
            Utils.agregarMsgError("Error al actualizar el usuario, "
                    + "por favor intente mas tarde");
            error("Error al actualizar el usuario", e);
        }
        return Constantes.lsPATH_USUARIOS_CONSULTA;
    }

    /**
     * Realiza la busqueda de un usuario para vizualizar su informacion y
     * poder editarla posteriormente
     * 
     * @return
     */
    public String buscarUsuario() { // DMAP Comment : Dead Code Detected - The Following Method has no reference buscarUsuario
        info("Buscando: " + poDto.getClaveUsuario());
        
        getDto().setOrigenesUsuario(null);
        clearDirty();
        clearInstance();

        if (poDto.isTipoUsuario() == Constantes.lbUSUARIO_LDAP) {
            // Es directorio activo
            String lsUsuarioBuscado = buscarEnLdap();
            if (lsUsuarioBuscado == null) {
                // Si llega nulo no se conecto a ningun sitio
                Utils.agregarMsgFatal("Error en los datos de conexión al "
                        + "directorio activo, por favor consulte a un "
                        + "administrador");
            } else if (Constantes.lsCAD_VACIA.equals(lsUsuarioBuscado)) {
                // Se conecto, pero No se encontro el usuario
                Utils.agregarMsgError("Usuario '" + poDto.getClaveUsuario()
                        + "', no encontrado en el directorio activo");
            } else {
                // Usuario encontrado en LDAP
                Utils.agregarMsgInfo("Usuario '" + poDto.getClaveUsuario()
                        + "', pertenece a: " + lsUsuarioBuscado);
                XxcofidiUsuarioTab loUsuario = new XxcofidiUsuarioTab();
                loUsuario.setNomUsuario(lsUsuarioBuscado);
                setInstance(loUsuario);
                clearDirty();

                return Constantes.lsCAD_VACIA;
            }
        } else {
            // Es COFIDI
            setPoUsuarioBuscado(poCommonbd.seleccionarUsuById(poDto
                    .getClaveUsuario()));

            if (getPoUsuarioBuscado() == null) {
                Utils.agregarMsgWarn("Usuario '" + poDto.getClaveUsuario()
                        + "', no encontrado en COFIDI");
                limpiarInstancia();
            } else {
                colocaInstancia(getPoUsuarioBuscado());
                setPoUsuarioBuscado(new XxcofidiUsuarioTab(
                        getPoUsuarioBuscado()));
                poDto.setContrasenia1(EncryptUtil.desencriptarContrasenia(
                        getInstance().getCveUsuario()));
                poDto.setContrasenia2(poDto.getContrasenia1());
                // Para mostrar los origenes del usuario
                getDto().setOrigenesUsuario(
                        poCommonbd.seleccionarOrigenesUsuarioFacturas(
                                getInstance()));
            }

        }

        return Constantes.lsCAD_VACIA;
    }

    /**
     * Realiza la busqueda en el directorio activo
     * 
     * @return null en caso de error, cadena vacia si no lo encuentra y el
     *         nombre del usuario en caso de encontrarlo en LDAP
     */
    private String buscarEnLdap() {
        List<XxcofidiUsuarioLdapTab> laUsuariosLdap = poCommonbd
                .seleccionarUsuariosLdap();
        String lsUsuarioBuscado = null;
        LDAP loLdap = null;
        for(XxcofidiUsuarioLdapTab loUsuarioLdap : laUsuariosLdap) {
            info("loUsuarioLdap: " + loUsuarioLdap.getDominio());
            loLdap = new LDAP(loUsuarioLdap);
            lsUsuarioBuscado = loLdap.buscarUsuarioLdap(poDto
                    .getClaveUsuario());
            if (lsUsuarioBuscado != null && !lsUsuarioBuscado.isEmpty()) {
                // Ya se encontro el usuario
                break;
            }
        }
        return lsUsuarioBuscado;
    }

    /**
     * Valida si un usuario se encuentra en el directorio activo, setea la
     * instancia a tipo de usuario = LDAP, sino lo setea a COFIDI
     */
    public String validarTipoUsuario() { // DMAP Comment : Dead Code Detected - The Following Method has no reference validarTipoUsuario
        if (getXxcofidiUsuarioTabUsuarioPk() == null) {
            poDto.setClaveUsuario(getInstance().getUserName());
            // Unicamente para el alta
            String lsUsuarioBuscado = buscarEnLdap();
            if (lsUsuarioBuscado != null && !lsUsuarioBuscado.isEmpty()) {
                getInstance().setTipoUsuario(Constantes.lbUSUARIO_LDAP);
            } else {
                getInstance().setTipoUsuario(Constantes.lbUSUARIO_COFIDI);
                poDto.setClaveUsuario(getInstance().getUserName());
            }
        } else {
            altaUsuario();
            return "/Pantallas/ConsultarUsuarios.xhtml";
        }
        return Constantes.lsCAD_VACIA;
    }

    /**
     * Coloca la instancia en la clase controladora
     * 
     * @param toInstanciaNueva
     *            Nuevo valor de la instancia
     */
    public void colocaInstancia(XxcofidiUsuarioTab toInstanciaNueva) {
        this.clearDirty();
        this.clearInstance();
        setInstance(toInstanciaNueva);
        if (toInstanciaNueva != null) {
            setId(toInstanciaNueva.getIdUsuarioPk());
            getInstance().setXxcofidiRolCtTab(
                    toInstanciaNueva.getXxcofidiRolCtTab());
            xxcofidiRolCtTabHome.setInstance(
                    toInstanciaNueva.getXxcofidiRolCtTab());
            xxcofidiRolCtTabHome.setId(
                    toInstanciaNueva.getXxcofidiRolCtTab().getIdRolPk());
            getInstance().setXxcofidiEstadoCtTab(
                    toInstanciaNueva.getXxcofidiEstadoCtTab());
            xxcofidiEstadoCtTabHome.setInstance(
                    toInstanciaNueva.getXxcofidiEstadoCtTab());
            xxcofidiEstadoCtTabHome.setId(
                    toInstanciaNueva.getXxcofidiEstadoCtTab().getIdEstadoPk());
        }
    }

    /**
     * Realiza la busqueda de empresas relacionadas al origen seleccionado
     * 
     * @return
     */
    public String buscarEmpresas() {

        info("buscarEmpresas: " + paOrigenesSelecc);

        if (Utils.isNullOrEmpty(paOrigenesSelecc)) {
            Utils.agregarMsgWarn("Debe seleccionar al menos un origen para "
                    + "poder filtar sus empresas relacionadas");
            poModeloEmpresa = new ModeloEmpresa();
            return Constantes.lsCAD_VACIA;
        }

        List<XxcofidiEmpresaCtTab> laEmpresasOrigenTmp = poCommonbd
                .seleccionarEmpresasOrigenes(paOrigenesSelecc);

        poModeloEmpresa = new ModeloEmpresa(laEmpresasOrigenTmp);

        if (laEmpresasOrigenTmp.isEmpty()) {
            Utils.agregarMsgWarn("No se encontraron empresas activas "
                    + "relacionadas al origen seleccionado");
            paEmpSelecc = new ArrayList<XxcofidiEmpresaCtTab>();
        } else {
            paEmpSelecc = poCommonbd.seleccionarEmpresasUsuario(getInstance());
        }

        return Constantes.lsCAD_VACIA;
    }

    /**
     * Metodo que agrega o elimina empresas relacionadas al usuario
     * 
     * @return
     */
    @SuppressWarnings("unchecked")
    public String agregarEmpresasUsuario() { // DMAP Comment : Dead Code Detected - The Following Method has no reference agregarEmpresasUsuario
        try {
            info("agregarEmpresasUsuario(): " + getInstance().getUserName());

            if (paOrigenesSelecc.isEmpty()) {
                Utils.agregarMsgWarn("Debe seleccionar al menos un origen");
                return Constantes.lsCAD_VACIA;
            }
            if (paEmpSelecc.isEmpty()) {
                Utils.agregarMsgWarn("Debe seleccionar al menos una empresa");
                return Constantes.lsCAD_VACIA;
            }

            paOrigenesSelecc = Utils.eliminarDuplicados(paOrigenesSelecc);

            // Seleccionar los origenes del usuario
            List<XxcofidiOrigenCtTab> paOrigenesActualesUsuario = poCommonbd
                    .seleccionarOrigenesByUsuario(getInstance());

            if (paOrigenesActualesUsuario.isEmpty()) {
                // Es la primera asignacion

                // Se deben agregar los origenes seleccionados: paOrigenesSelecc
                for (XxcofidiOrigenCtTab loOrigenSelecc : paOrigenesSelecc) {
                    // Validar que la empresa pertenezca al origen seleccionado
                    List<XxcofidiEmpresaCtTab> laEmpresasOrigen = null;
                    laEmpresasOrigen = poCommonbd
                            .seleccionarEmpresasByOriAndEmp(loOrigenSelecc,
                                    paEmpSelecc);
                    // Para la relacion Usuario-Origen-Empresa
                    for (XxcofidiEmpresaCtTab loEmpresa : laEmpresasOrigen) {
                        // Registrar la empresa
                        registrarEmpresaUsuOriEmp(loEmpresa, loOrigenSelecc);

                        // Registrar el evento ABC de Alta de Empresa
                        registrarEmpresaABC(loEmpresa, true);
                    }
                }
                // Para hacer la relacion usuario-origen
                for (XxcofidiOrigenCtTab loOrigen : paOrigenesSelecc) {
                    registrarUsuarioOrigen(getInstance(), loOrigen);
                }
                
                colocaInstancia(poCommonbd.seleccionarUsuById(getInstance()
                        .getUserName()));

                actualizarUsuario();

                Utils.agregarMsgInfo("Registros guardados correctamente");
                // No se valida nada mas si es la primera asignacion
                return Constantes.lsPATH_USUARIOS_CONSULTA;
            }

            // Proceso para validar la edicion de origenes y/o empresas
            for (XxcofidiOrigenCtTab loOrigenSelecc : paOrigenesSelecc) {
                if (!Utils.isContieneOrigen(paOrigenesActualesUsuario,
                        loOrigenSelecc)) {
                    // Si los origenes actuales NO contienen el origen
                    // seleccionado, entonces es un origen nuevo asignado

                    // Registrar el origen Nuevo Usuario-Origen
                    registrarUsuarioOrigen(getInstance(), loOrigenSelecc);

                    // Relacion Usuario-Origen-Empresa, para un Origen
                    // nuevo, se registran todas las empresas seleccionadas
                    // que corresponden al Nuevo Origen
                    List<XxcofidiEmpresaCtTab> paEmpresasOriEmpSel = poCommonbd
                            .seleccionarEmpresasByOriAndEmp(loOrigenSelecc,
                                    paEmpSelecc);
                    for (XxcofidiEmpresaCtTab loEmpresa : paEmpresasOriEmpSel) {
                        // Agregar empresa y registrar el evento
                        registrarEmpresaUsuOriEmp(loEmpresa, loOrigenSelecc);

                        // Registrar el evento ABC de Alta de Empresa
                        registrarEmpresaABC(loEmpresa, true);
                    }

                } else {
                    // Ya esta registrado el origen, registrar las empresas
                    // que estan seleccionadas pero NO estan registradas en
                    // XXCOFIDI_USU_ORI_EMP_TAB
                    List<XxcofidiEmpresaCtTab> paEmpsNuevasUsu = poCommonbd
                            .seleccionarEmpresasExisByUsuOriNotEmp(
                                    getInstance(), loOrigenSelecc, paEmpSelecc);

                    // Para el origen existentes, se registran las empresas
                    // devueltas por la consulta
                    for (XxcofidiEmpresaCtTab loEmpresa : paEmpsNuevasUsu) {
                        // Agregar empresa y registrar el evento
                        registrarEmpresaUsuOriEmp(loEmpresa, loOrigenSelecc);

                        // Registrar el evento ABC de Alta de Empresa
                        registrarEmpresaABC(loEmpresa, true);
                    }
                }
            }
            
            // Buscar y eliminar los origenes que se eliminaron del usuario
            List<XxcofidiOrigenCtTab> laOrigenesElim = null;
            laOrigenesElim = poCommonbd.seleccionarOrigenesByUsuAndNotOrigen(
                    getInstance(), paOrigenesSelecc);

            if (!laOrigenesElim.isEmpty()) {
                // Eliminar las empresas de la relacion Origen-Empresa en 
                // XXCOFIDI_USU_ORI_EMP_TAB, de origenes eliminados
                List<XxcofidiEmpresaCtTab> laEmpsUsuarioOrigenes;
                laEmpsUsuarioOrigenes = this.poEntityManager
                        .createNamedQuery("selEmpByUsuAndOri")
                        .setParameter("usr", getInstance())
                        .setParameter("origenes", laOrigenesElim).getResultList();
                if (!laEmpsUsuarioOrigenes.isEmpty()) {
                    for (XxcofidiEmpresaCtTab loEmpElim : laEmpsUsuarioOrigenes) {
                        // Registrar el evento ABC de Baja de Empresa
                        registrarEmpresaABC(loEmpElim, false);
                    }
                    // Realizar el delete en XXCOFIDI_USU_ORI_EMP_TAB
                    int liAfectados = this.poEntityManager
                            .createNamedQuery("delEmpByUsuAndOri")
                            .setParameter("usr", getInstance())
                            .setParameter("origenes", laOrigenesElim).executeUpdate();
                    info("Empresas Eliminadas 01: " + liAfectados);
                }
            }

            // Buscar y registrar las empresas a eliminar para los N origenes
            // del usuario

            // Empresas registradas del usuario que no estan en los origenes
            // seleccionados
            List<XxcofidiEmpresaCtTab> laEmpAEliminar = null;
            laEmpAEliminar = poCommonbd.seleccionarEmpresasByUsuNotOri(
                    getInstance(), paOrigenesSelecc);

            // Agregar las del mismo origen, que no estan entre las empresas
            // seleccionadas
            laEmpAEliminar.addAll(poCommonbd.seleccionarEmpresasByUsuOriNotEmp(
                    getInstance(), paOrigenesSelecc, paEmpSelecc));
            // Eliminar las empresas que le quitaron al usuario
            if (!laEmpAEliminar.isEmpty()) {
                for (XxcofidiEmpresaCtTab loEmpresaElim : laEmpAEliminar) {
                    // Registrar el evento ABC de Baja de Empresa
                    registrarEmpresaABC(loEmpresaElim, false);
                }

                // Se eliminan las empresas que no correspondan a los origenes
                // ni a las empresas seleccionadas
                int liEliminadas = poEntityManager
                        .createNamedQuery("delUsuOriEmpByUsuNotOriNotEmp")
                        .setParameter("usr", getInstance())
                        .setParameter("origenes", paOrigenesSelecc)
                        .setParameter("empresas", laEmpAEliminar)
                        .executeUpdate();
                info("Empresas Eliminadas 02: " + liEliminadas);
            }

//            // Buscar y eliminar los origenes que se eliminaron del usuario
//            List<XxcofidiOrigenCtTab> laOrigenesElim = null;
//            laOrigenesElim = poCommonbd.seleccionarOrigenesByUsuAndNotOrigen(
//                    getInstance(), paOrigenesSelecc);
            // Eliminar las empresas que le quitaron al usuario
            if (!laOrigenesElim.isEmpty()) {
                for (XxcofidiOrigenCtTab loOrigenElim : laOrigenesElim) {
                    // Para registrar el evento en bitacora 'Baja de Origen'
                    registrarBitacoraABC(Constantes.lsEVENTO_CAMBIO,
                            "SE ELIMINO EL ORIGEN: " + loOrigenElim.getOrigen());
                    
                }
                int liOrigenesEliminados = poEntityManager
                        .createNamedQuery("delOrigenesByOrigen")
                        .setParameter(1, getInstance())
                        .setParameter(2, laOrigenesElim)
                        .executeUpdate();
                info("Afectados, delOrigenesByOrigen: " + liOrigenesEliminados);
            }
            
            colocaInstancia(poCommonbd.seleccionarUsuById(getInstance()
                    .getUserName()));

            actualizarUsuario();

            Utils.agregarMsgInfo("Registros guardados correctamente");

        } catch (Exception e) {
            Utils.agregarMsgError("Error al guardar los registros");
            error("Error al guardar los registros", e);
        }
        return Constantes.lsPATH_USUARIOS_CONSULTA;
    }

    /**
     * Generar un registro de empresa relacionada al usuario y su origen en
     * XxcofidiUsuOriEmpTab
     * 
     * @param toEmpresa
     *            Empresa que se desea relacionar
     * @param toOrigen
     *            Origen que se desea relacionar
     */
    private void registrarEmpresaUsuOriEmp(XxcofidiEmpresaCtTab toEmpresa,
            XxcofidiOrigenCtTab toOrigen) {
        XxcofidiUsuOriEmpTab loUsuOriEmp = new XxcofidiUsuOriEmpTab();
        loUsuOriEmp.setXxcofidiUsuarioTab(getInstance());
        loUsuOriEmp.setXxcofidiOrigenCtTab(toOrigen);
        loUsuOriEmp.setXxcofidiEmpresaCtTab(toEmpresa);

        poEntityManager.persist(loUsuOriEmp);
        poEntityManager.flush();
    }

    /**
     * Generar un registro de relación al usuario-origen en
     * XXCOFIDI_USUARIO_ORIGEN_TAB
     * 
     * @param toUsuario
     *            Usuario que se desea relacionar
     * @param toOrigen
     *            Origen que se desea relacionar
     */
    private void registrarUsuarioOrigen(XxcofidiUsuarioTab toUsuario,
            XxcofidiOrigenCtTab toOrigen) {
        XxcofidiUsuarioOrigenTab loUsrOrigen = new XxcofidiUsuarioOrigenTab();
        loUsrOrigen.setXxcofidiUsuarioTab(toUsuario);
        loUsrOrigen.setXxcofidiOrigenCtTab(toOrigen);

        poEntityManager.persist(loUsrOrigen);
        poEntityManager.flush();

        // Para registrar el evento en bitacora
        registrarBitacoraABC(Constantes.lsEVENTO_CAMBIO,
                "SE ASIGNO EL ORIGEN: " + toOrigen.getOrigen());
    }

    /**
     * Lee de la base de datos los origenes y las empresas relacionadas al
     * usuario especificado (ya no aplica para series)
     */
    public String leerOrigenesEmpresasSeriesUsuario( // DMAP Comment : Dead Code Detected - The Following Method has no reference leerOrigenesEmpresasSeriesUsuario
            XxcofidiUsuarioTab toUsuario) {
        colocaInstancia(toUsuario);
        // origenes del usuario en XXCOFIDI_USUARIO_ORIGEN_TAB
        paOrigenesSelecc = poCommonbd.seleccionarOrigenesByUsuario(toUsuario);
        if (paOrigenesSelecc.isEmpty()) {
            poModeloEmpresa = new ModeloEmpresa();
            paEmpSelecc = new ArrayList<XxcofidiEmpresaCtTab>(0);
        } else {
            buscarEmpresas();
        }

        return "/Pantallas/AgregarEmpresas.seam";
    }

    /**
     * Realiza la actualizacion de la contraseña de un usuario
     * 
     * @param toUsuario
     *            Usuario que se desea modificar
     * @return
     */
    public String cambiarContraseniaUsuario(XxcofidiUsuarioTab toUsuario) { // DMAP Comment : Dead Code Detected - The Following Method has no reference cambiarContraseniaUsuario

        colocaInstancia(toUsuario);

        if (!EncryptUtil.desencriptarContrasenia(toUsuario.getCveUsuario())
                .equals(poDto.getContraseniaActual())) {
            Utils.agregarMsgWarn("La contrasenia actual es incorrecta");
            return Constantes.lsCAD_VACIA;
        }

        if (!poDto.getContrasenia1().equals(poDto.getContrasenia2())) {
            Utils.agregarMsgWarn("Error en la contrasenia,"
                    + " los valores no coinciden");
            return Constantes.lsCAD_VACIA;
        }

        // Encriptar la contrasenia
        poDto.setContrasenia2(EncryptUtil.encriptarContrasenia(
                poDto.getContrasenia1()));
        if (!isPasswordValido()) {
            poDto.setContrasenia2(poDto.getContrasenia1());
            return Constantes.lsCAD_VACIA;
        }

        getInstance().setCveUsuario(poDto.getContrasenia2());
        getInstance().setCambiarContrasenia(false);
        toUsuario.setCveUsuario(poDto.getContrasenia2());
        toUsuario.setCambiarContrasenia(false);

        actualizarUsuario();

        return Constantes.lsPATH_MENU;
    }

    /**
     * Muestra en pantalla el reporte de usuarios
     * 
     * @return
     */
    public String lanzarReporteUsuarios() { // DMAP Comment : Dead Code Detected - The Following Method has no reference lanzarReporteUsuarios

        info("lanzarReporteUsuarios: ");

        List<XxcofidiUsuarioTab> laUsuariosReporte = poCommonbd
                .seleccionarUsuRep();

        Map<String, Object> laFechasUltimoLog = new HashMap<String, Object>(
                laUsuariosReporte.size());

        Map<String, Object> laOrigenUsuario = new HashMap<String, Object>(
                laUsuariosReporte.size());
        XxcofidiUsuarioLoginTab loUsuarioLogin = null;
        List<XxcofidiOrigenCtTab> laOrigenesUsr = null;
        for (XxcofidiUsuarioTab loUsuario : laUsuariosReporte) {
            loUsuarioLogin = poCommonbd.seleccionarUsrLoginByUsu(loUsuario);
            if (loUsuarioLogin != null) {
                laFechasUltimoLog.put(loUsuario.getUserName(), Utils
                        .formatearFecha(loUsuarioLogin.getFecUltimoLogeo(),
                                Utils.liDD_MM_YYYY));
            }
            laOrigenesUsr = poCommonbd.seleccionarOrigenesByUsuario(loUsuario);
            if (laOrigenesUsr.isEmpty()) {
                laOrigenUsuario.put(loUsuario.getUserName(),
                        Constantes.lsCAD_VACIA);
            } else {
                StringBuilder sbOrigenes = new StringBuilder();
                for (XxcofidiOrigenCtTab loOrigenUsr : laOrigenesUsr) {
                    sbOrigenes.append(loOrigenUsr.getOrigen());
                    sbOrigenes.append(",");
                }
                laOrigenUsuario.put(loUsuario.getUserName(),
                        sbOrigenes.substring(0, sbOrigenes.length() - 1));
            }
        }

        Map<String, Object> laParametros = new HashMap<String, Object>(1);
        laParametros.put("fechasUltLog", laFechasUltimoLog);
        laParametros.put("origenes", laOrigenUsuario);
        Reporte loReporte = new Reporte();
        loReporte.generarReporteUsuarios(laUsuariosReporte, laParametros);

        info("Termino, lanzarReporteUsuarios: ");

        return Constantes.lsCAD_VACIA;
    }

    /**
     * Metodo que valida si a un usuario se le puede modificar el permiso del
     * perfil
     * 
     * @return <b>true</b> si el usuario tiene permiso, <b>false</b> en caso
     *         contrario
     */
    public boolean validarPermisoPerfil(int tiPermiso) { // DMAP Comment : Dead Code Detected - The Following Method has no reference validarPermisoPerfil
        switch (getInstance().getXxcofidiRolCtTab().getIdRolPk().intValue()) {
        case Constantes.liROL_ADMIN_USUARIO:
            switch (tiPermiso) {
            case 1:
            case 2:
            case 3:
            case 4:
                return true;
            }
            break;
        case Constantes.liROL_ADMIN_SISTEMA:
            switch (tiPermiso) {
            case 6:
                return true;
            }
            break;
        case Constantes.liROL_CONSULTA:
            switch (tiPermiso) {
            case 5:
                return true;
            }
            break;
        case Constantes.liROL_AUDITORIA:
            switch (tiPermiso) {
            case 2:
            case 4:
                return true;
            }
            break;
        }
        return false;
    }

    /**
     * Metodo validar las modificaciones del perfil del usuario
     * 
     * @return
     */
    public String modificarPerfilUsuario() { // DMAP Comment : Dead Code Detected - The Following Method has no reference modificarPerfilUsuario
        try {
            String lsPerfilModificado = "PERFIL MODIFICADO - ";

            if (getInstance().getConsultarUsuarios() != getPoUsuarioBuscado()
                    .getConsultarUsuarios()) {
                registrarBitacoraABC(
                        Constantes.lsEVENTO_CAMBIO,
                        lsPerfilModificado
                                + Utils.validarSiNO(getInstance()
                                        .getConsultarUsuarios())
                                + " PUEDE CONSULTAR USUARIOS");
            }
            if (getInstance().getGenerarReporteUsuarios()
                != getPoUsuarioBuscado().getGenerarReporteUsuarios()) {
                registrarBitacoraABC(
                        Constantes.lsEVENTO_CAMBIO,
                        lsPerfilModificado
                                + Utils.validarSiNO(getInstance()
                                        .getGenerarReporteUsuarios())
                                + " PUEDE GENERAR REPORTE DE USUARIOS");
            }
            if (getInstance().getAdministrarUsuarios() != getPoUsuarioBuscado()
                    .getAdministrarUsuarios()) {
                registrarBitacoraABC(
                        Constantes.lsEVENTO_CAMBIO,
                        lsPerfilModificado
                                + Utils.validarSiNO(getInstance()
                                        .getAdministrarUsuarios())
                                + " PUEDE ADMINISTRAR USUARIOS");
            }
            if (getInstance().getConsultarBitacora() != getPoUsuarioBuscado()
                    .getConsultarBitacora()) {
                registrarBitacoraABC(
                        Constantes.lsEVENTO_CAMBIO,
                        lsPerfilModificado
                                + Utils.validarSiNO(getInstance()
                                        .getConsultarBitacora())
                                + " PUEDE CONSULTAR BITACORA");
            }
            if (getInstance().getConsultarDocumentos() != getPoUsuarioBuscado()
                    .getConsultarDocumentos()) {
                registrarBitacoraABC(
                        Constantes.lsEVENTO_CAMBIO,
                        lsPerfilModificado
                                + Utils.validarSiNO(getInstance()
                                        .getConsultarDocumentos())
                                + " PUEDE CONSULTAR DOCUMENTOS");
            }
            if (getInstance().getAdministrarCatalogos() != getPoUsuarioBuscado()
                    .getAdministrarCatalogos()) {
                registrarBitacoraABC(
                        Constantes.lsEVENTO_CAMBIO,
                        lsPerfilModificado
                                + Utils.validarSiNO(getInstance()
                                        .getAdministrarCatalogos())
                                + " PUEDE ADMINISTRAR CATALOGOS");
            }
        } catch (Exception e) {
            Utils.agregarMsgError("Error al modificar el perfil del usuario, "
                    + "por favor intente mas tarde");
            error("Error al modificarPerfilUsuario", e);
        }

        return actualizarUsuario();
    }

}
