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

    private static final long serialVersionUID = -5885031780835854325L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID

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
    public String getContraseniaActual() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getContraseniaActual
        return psContraseniaActual;
    }

    public void setContraseniaActual(String contraseniaActual) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setContraseniaActual
        this.psContraseniaActual = contraseniaActual;
    }

    public String getContrasenia1() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getContrasenia1
        return psContrasenia1;
    }

    public void setContrasenia1(String contrasenia1) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setContrasenia1
        this.psContrasenia1 = contrasenia1;
    }

    public String getContrasenia2() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getContrasenia2
        return psContrasenia2;
    }

    public void setContrasenia2(String contrasenia2) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setContrasenia2
        this.psContrasenia2 = contrasenia2;
    }

    public String getClaveUsuario() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getClaveUsuario
        return psClaveUsuario;
    }

    public void setClaveUsuario(String claveUsuario) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setClaveUsuario
        this.psClaveUsuario = claveUsuario;
    }

    public boolean isTipoUsuario() { // DMAP Comment : Dead Code Detected - The Following Method has no reference isTipoUsuario
        return pbTipoUsuario;
    }

    public void setTipoUsuario(boolean tipoUsuario) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setTipoUsuario
        this.pbTipoUsuario = tipoUsuario;
    }

    public List<String> getOrigenesUsuario() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getOrigenesUsuario
        return paOrigenesUsuario;
    }

    public void setOrigenesUsuario(List<String> paOrigenesUsuario) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setOrigenesUsuario
        this.paOrigenesUsuario = paOrigenesUsuario;
    }

}
