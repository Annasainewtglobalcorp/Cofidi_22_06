/**
 * Project: COFIDI
 * 
 * File: Constantes.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.utilities;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.faces.model.SelectItem;

import mx.com.televisa.cofidi.entity.XxcofidiEstadoCtTab;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;

/*
 * Clase para el manejo de las constantes generales, contiene valores que No
 * deben ser modificados a lo largo de la corrida del sistema, por lo que solo
 * debe existir una instancia de esta para toda la aplicación.
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
@Name("constantes")
@Scope(ScopeType.APPLICATION)
public class Constantes {

    // Constructor de la clase
    public Constantes() {
    }

    /** Schema de la Base de Datos */
    public static final String              lsSCHEMA                       = "COFIDI";

    /** Constantes de valores devueltos en los movimientos a base se datos */
    public static final String              lsPERSISTED                    = "persisted";
    public static final String              lsUPDATED                      = "updated";
    public static final String              lsERROR                        = "error";

    public static final String              lsCAD_VACIA                    = "";
    public static final String              lsOK                           = "ok";
    public static final String              lsPUNTO                        = ".";
    public static final String              lsCERO                         = "0";
    public static final String              lsSI                           = "SI";
    public static final String              lsNO                           = "NO";
    public static final String              lsCODIFICACION                 = "utf-8";

    /** Usuario tipo Cofidi */
    public static final boolean             lbUSUARIO_COFIDI               = true;
    /** Usuario tipo LDAP */
    public static final boolean             lbUSUARIO_LDAP                 = false;

    // Estatus del sistema
    /** Estatus inical */
    public static final BigDecimal          loSTS_ACTIVO                   = new BigDecimal(
                                                                                   1);
    /** Para cuando vence un usuario temporal */
    public static final BigDecimal          loSTS_INACTIVO                 = new BigDecimal(
                                                                                   2);
    /** Por 3 intentos de acceso fallidos */
    public static final BigDecimal          loSTS_BLOQUEADO                = new BigDecimal(
                                                                                   3);
    /** Operación manual rh */
    public static final BigDecimal          loSTS_BAJA                     = new BigDecimal(
                                                                                   4);
    /** Bloqueado por los 90 días de inactividad */
    public static final BigDecimal          loSTS_BLOQUEDO_POR_INACTIVIDAD =
                                                                               new BigDecimal(
                                                                                       5);
    /** Baja por los 120 días de inactividad */
    public static final BigDecimal          loSTS_BAJA_POR_INACTIVIDAD     =
                                                                               new BigDecimal(
                                                                                       6);

    public static final XxcofidiEstadoCtTab loSTS_ACTIVO_OBJ;
    public static final XxcofidiEstadoCtTab loSTS_INACTIVO_OBJ;
    public static final XxcofidiEstadoCtTab loSTS_BLOQUEADO_OBJ;
    public static final XxcofidiEstadoCtTab loSTS_BAJA_OBJ;
    public static final XxcofidiEstadoCtTab loSTS_BLOQUEDO_POR_INACTIVIDAD_OBJ;
    public static final XxcofidiEstadoCtTab loSTS_BAJA_POR_INACTIVIDAD_OBJ;

    // Roles
    /** Rol Administrador de Usuarios */
    public static final int                 liROL_ADMIN_USUARIO            = 1;
    /** Rol Usuario Adminstrador del sistema */
    public static final int                 liROL_ADMIN_SISTEMA            = 2;
    /** Rol Usuario consulta */
    public static final int                 liROL_CONSULTA                 = 3;
    /** Rol Usuario consulta */
    public static final int                 liROL_AUDITORIA                = 4;

    /** Rol Administrador de Usuarios */
    public static int getRolAdminUsuario() {
        return liROL_ADMIN_USUARIO;
    }

    /** Rol Usuario Administrador del sistema */
    public static int getRolAdminSistema() {
        return liROL_ADMIN_SISTEMA;
    }

    /** Rol Usuario Consulta */
    public static int getRolConsulta() {
        return liROL_CONSULTA;
    }

    /** Rol Usuario Consulta */
    public static int getRolAuditoria() {
        return liROL_AUDITORIA;
    }

    public static String getMsgErrorMail() {
        return lsMSG_ERROR_MAIL;
    }

    public static String getPathMenu() {
        return lsPATH_MENU;
    }

    // Para el control de las recargas de las paginas
    public static final String     lsPATH_MENU                                = "/Pantallas/Menu.seam";
    public static final String     lsPATH_USUARIOS_CONSULTA                   = "/Pantallas/ConsultarUsuarios.seam";
    public static final String     lsPATH_USUARIOS_ALTA                       = "/Pantallas/AltaUsuarios.seam";
    public static final String     lsPATH_USUARIOS_AGREGAR_EMPRESAS           = "/Pantallas/AgregarEmpresas.seam";
    public static final String     lsPATH_USUARIOS_MODIFICAR_PERFIL           = "/Pantallas/ModificarPerfil.seam";

    // Para validar el correo
    public static final String     lsPATERN_CORREO                            = "^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[_A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
    public static final String     lsMSG_ERROR_MAIL                           = "Debe tener el formato de un correo electrónico Ej. (usuario@correo.com)";

    /** Milisegundos correspondientes a un dia */
    public static final long       liUN_DIA                                   = 86400000;
    /** Cadena de caracteres validos para un numero entero */
    public static final String     lsNUMERO_ENTERO                            = "0123456789";
    /** Caracteres válidos para las contrasenias */
    public static final String     lsCARACTERES_VALIDOS                       = "!#$%&/()=¡+-_";

    // Inicializacion de Objetos estaticos
    static {
        loSTS_ACTIVO_OBJ = new XxcofidiEstadoCtTab(loSTS_ACTIVO, "ACTIVO");
        loSTS_INACTIVO_OBJ = new XxcofidiEstadoCtTab(loSTS_INACTIVO,
                "INACTIVO");
        loSTS_BLOQUEADO_OBJ = new XxcofidiEstadoCtTab(loSTS_BLOQUEADO,
                "BLOQUEADO");
        loSTS_BAJA_OBJ = new XxcofidiEstadoCtTab(loSTS_BAJA, "BAJA");
        loSTS_BLOQUEDO_POR_INACTIVIDAD_OBJ = new XxcofidiEstadoCtTab(
                loSTS_BLOQUEDO_POR_INACTIVIDAD, "BLOQUEDO POR INACTIVIDAD");
        loSTS_BAJA_POR_INACTIVIDAD_OBJ = new XxcofidiEstadoCtTab(
                loSTS_BAJA_POR_INACTIVIDAD, "BAJA POR INACTIVIDAD");
    }

    // Parametros

    // descripcion NUMERO DE INTENTOS PARA BLOQUEAR EL USUARIO
    public static final BigDecimal loID_INTENTOS_BLOQUEO_USUARIO              = new BigDecimal(
                                                                                      1);

    // descripcion SOLICITAR CMABIO DE CONTRASENA CADA N DIAS
    public static final BigDecimal loID_DIAS_CAMBIO_CONTRASENA                = new BigDecimal(
                                                                                      2);

    // descripcion CORREO DE NOTIFICACIONES, PARA BLOQUEOS Y BAJAS AUTOMATICAS
    public static final BigDecimal loID_MAIL_NOTIFICACIONES                   = new BigDecimal(
                                                                                      3);

    // descripcion NUMERO DE DIAS PARA BLOQUEAR UN USUARIO POR INACTIVIDAD
    public static final BigDecimal loID_DIAS_BLOQUEO_INACTIVIDAD              = new BigDecimal(
                                                                                      4);

    // descripcion MENSAJE DEL CORREO ENVIADO AL BLOQUEAR POR INACTIVIDAD
    public static final BigDecimal loID_MSJE_BLOQUEO_INACTIVIDAD              = new BigDecimal(
                                                                                      5);

    // descripcion NUMERO DE DIAS PARA DAR DE BAJA UN USUARIO POR INACTIVIDAD
    public static final BigDecimal loID_DIAS_BAJA_INACTIVIDAD                 = new BigDecimal(
                                                                                      6);

    // descripcion MENSAJE DEL CORREO ENVIADO AL DAR DE BAJA POR INACTIVIDAD
    public static final BigDecimal loID_MSJE_BAJA_INACTIVIDAD                 = new BigDecimal(
                                                                                      7);

    // descripcion DIAS PARA NOTIFICAR AL USUARIO ANTES DEL CAMBIO DE
    // CONTRASENIA
    public static final BigDecimal loID_DIAS_NOTIFICACION_CAMBIO_CONTRASENA   = new BigDecimal(
                                                                                      8);

    // descripcion DIAS PARA NOTIFICAR AL USUARIO ANTES DEL BLOQUEO POR
    // INACTIVIDAD
    public static final BigDecimal loID_DIAS_NOTIFICACION_BLOQUEO_INACTIVIDAD = new BigDecimal(
                                                                                      9);

    // descripcion DIAS PARA NOTIFICAR AL USUARIO ANTES DE LA BAJA POR
    // INACTIVIDAD
    public static final BigDecimal loID_DIAS_NOTIFICACION_BAJA_INACTIVIDAD    = new BigDecimal(
                                                                                      10);

    // descripcion DIAS PARA DEPURAR LA BITACORA, SE BORRARAN LOS REGISTROS CON
    // ANTIGUEDAD MAYOR A 90 DIAS
    public static final BigDecimal loID_DIAS_DEPURAR_BITACORA                 = new BigDecimal(
                                                                                      11);

    // descripcion RUTA RAIZ DONDE SE EXTRAEN LOS ARCHIVOS DE LA CARGA CONTINUA
    public static final BigDecimal loID_RUTA_RAIZ_CARGA                       = new BigDecimal(
                                                                                      12);

    // Eventos de bitácora.
    public static final String     lsEVENTO_LOGIN_USR                         = "LOGIN USUARIO";
    public static final String     lsEVENTO_LOGIN_FALLIDO_USR                 = "LOGIN FALLIDO";
    public static final String     lsEVENTO_GENERAR_REPORTE_USUARIO           = "GENERO REPORTE DE USUARIOS";
    public static final String     lsEVENTO_GENERAR_REPORTE_BITACORA          = "GENERO REPORTE DE BITACORA";
    public static final String     lsEVENTO_ELIMINAR_FACTURA                  = "ELIMINA 1 FACTURA";
    public static final String     lsEVENTO_ELIMINAR_MULTIPLES_FACTURAS       = "ELIMINA FACTURAS";
    public static final String     lsEVENTO_DESCARGAR_FACTURA                 = "DESCARGA 1 FACTURA";
    public static final String     lsEVENTO_DESCARGAR_MULTIPLES_FACTURAS      = "DESCARGA DE FACTURAS";

    // Eventos de abc de usuario
    public static final String     lsEVENTO_ALTA                              = "ALTA";
    public static final String     lsEVENTO_BAJA                              = "BAJA";
    public static final String     lsEVENTO_CAMBIO                            = "CAMBIO";

    public static List<SelectItem> loEventos                                  = null;

    /**
     * Genera una lista de eventos registrados por la bitacora
     * 
     * @return Lista de eventos para mostrar en pantalla
     */
    public static List<SelectItem> getEventos() {
        if (loEventos == null) {
            loEventos = new ArrayList<SelectItem>();
            loEventos
                    .add(new SelectItem(lsEVENTO_LOGIN_USR,
                            lsEVENTO_LOGIN_USR));
            loEventos
                    .add(new SelectItem(lsEVENTO_LOGIN_FALLIDO_USR,
                            lsEVENTO_LOGIN_FALLIDO_USR));
            loEventos.add(new SelectItem(lsEVENTO_GENERAR_REPORTE_USUARIO,
                    lsEVENTO_GENERAR_REPORTE_USUARIO));
            loEventos.add(new SelectItem(lsEVENTO_GENERAR_REPORTE_BITACORA,
                    lsEVENTO_GENERAR_REPORTE_BITACORA));
            loEventos.add(new SelectItem(lsEVENTO_ELIMINAR_FACTURA,
                    lsEVENTO_ELIMINAR_FACTURA));
            loEventos.add(new SelectItem(lsEVENTO_ELIMINAR_MULTIPLES_FACTURAS,
                    lsEVENTO_ELIMINAR_MULTIPLES_FACTURAS));
            loEventos.add(new SelectItem(lsEVENTO_DESCARGAR_FACTURA,
                    lsEVENTO_DESCARGAR_FACTURA));
            loEventos.add(new SelectItem(lsEVENTO_DESCARGAR_MULTIPLES_FACTURAS,
                    lsEVENTO_DESCARGAR_MULTIPLES_FACTURAS));
        }
        return loEventos;
    }

    // En desarrollo 1 dias en produccion 3 dias.
    public static final int    liNUMERO_DIAS_LIMPIAR_PROCESADOS = 1;

    public static final String lsRFC_INTERMEX                   = "DIN8705087D7";

    /** Constantes para el tipo de comprobante */
    public static final String lsTIPO_COMPROBANTE_CFDI          = "CFDI";
    public static final String lsTIPO_COMPROBANTE_CFD           = "CFD";
    public static final String lsTIPO_COMPROBANTE_RET           = "RETENCIONES";
    
    public class TipoComprobanteConst {
        
        public static final String lsCOMPROBANTE_INGRESO          = "I";
        public static final String lsCOMPROBANTE_EGRESO           = "E";
        public static final String lsCOMPROBANTE_TRASLADO         = "T";
        public static final String lsCOMPROBANTE_PAGO             = "P";
        
        public static final String lsCOMPROBANTE_INGRESO_DESC     = "ingreso";
        public static final String lsCOMPROBANTE_EGRESO_DESC      = "egreso";
        public static final String lsCOMPROBANTE_TRASLADO_DESC    = "traslado";
        public static final String lsCOMPROBANTE_PAGO_DESC        = "pago";
        
    }
}
