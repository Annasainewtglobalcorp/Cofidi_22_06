/*
 * Project: COFIDI
 * 
 * File: UsuarioDTO.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.dto;

import java.io.Serializable;
import java.util.List;

import mx.com.televisa.cofidi.utilities.Constantes;

/*
 * Clase de transeporte de datos para la consulta de usuarios
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
public class UsuarioDTO implements Serializable {

    private static final long serialVersionUID = -5885031780835854325L;

    public UsuarioDTO() {
        pbTipoUsuario = Constantes.lbUSUARIO_COFIDI;
    }

    private String       psContraseniaActual;
    private String       psContrasenia1;
    private String       psContrasenia2;
    private String       psClaveUsuario;
    private boolean      pbTipoUsuario;
    private List<String> paOrigenesUsuario;

    // Los getter y setter son autogenerados por la herramienta
    public String getContraseniaActual() {
        return psContraseniaActual;
    }

    public void setContraseniaActual(String contraseniaActual) {
        this.psContraseniaActual = contraseniaActual;
    }

    public String getContrasenia1() {
        return psContrasenia1;
    }

    public void setContrasenia1(String contrasenia1) {
        this.psContrasenia1 = contrasenia1;
    }

    public String getContrasenia2() {
        return psContrasenia2;
    }

    public void setContrasenia2(String contrasenia2) {
        this.psContrasenia2 = contrasenia2;
    }

    public String getClaveUsuario() {
        return psClaveUsuario;
    }

    public void setClaveUsuario(String claveUsuario) {
        this.psClaveUsuario = claveUsuario;
    }

    public boolean isTipoUsuario() {
        return pbTipoUsuario;
    }

    public void setTipoUsuario(boolean tipoUsuario) {
        this.pbTipoUsuario = tipoUsuario;
    }

    public List<String> getOrigenesUsuario() {
        return paOrigenesUsuario;
    }

    public void setOrigenesUsuario(List<String> paOrigenesUsuario) {
        this.paOrigenesUsuario = paOrigenesUsuario;
    }

}
