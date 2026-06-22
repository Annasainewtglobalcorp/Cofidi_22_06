/*
 * Project: COFIDI
 * 
 * File: RecuperarContrasenia.java
 * 
 * Created on: Abril 17, 2015 at 08:48
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.utilities;

import java.io.Serializable;
import java.util.List;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

import mx.com.televisa.cofidi.commonbd.Commonbd;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioCorreoTab;
import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;

import org.hibernate.validator.constraints.Email;
import org.hibernate.validator.constraints.Length;
import org.jboss.seam.annotations.In;
import org.jboss.seam.annotations.Name;

/*
 * Clase utilizada para la recuperacion de contrasenia
 * 
 * @author ItWeb / Roman Ortiz Sánchez
 * 
 * Utiliza el correo corporativo para el envio de la contrasenia
 * 
 * @version 1.0.0
 * 
 * @date Marzo 12, 2015 at 16:17
 */
@Name("recuperarContrasenia")
public class RecuperarContrasenia implements Serializable {

    // Variable autogenerada por la herramienta
    private static final long serialVersionUID = -5847802653277424962L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID

    @In(value = "#{commonbd}")
    private Commonbd          poCommonbd;

    private String            psCorreo;
    private String            psUserName;

    // getters y setters generados automaticamente por la herramienta
    @Email
    @NotNull
    @Length(max = 150)
    @Pattern(regexp = Constantes.lsPATERN_CORREO,
            message = Constantes.lsMSG_ERROR_MAIL)
    public String getPsCorreo() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsCorreo
        return psCorreo;
    }

    public void setPsCorreo(String psCorreo) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsCorreo
        this.psCorreo = psCorreo;
    }

    @NotNull
    public String getPsUserName() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsUserName
        return psUserName;
    }

    public void setPsUserName(String psUserName) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsUserName
        this.psUserName = psUserName;
    }

    /**
     * Metodo que realiza el envio de la contrasenia al usuario especificado
     * 
     * @return
     */
    public String enviarContrasenia() { // DMAP Comment : Dead Code Detected - The Following Method has no reference enviarContrasenia
        String lsResultado = Constantes.lsERROR;
        XxcofidiUsuarioTab loUsuario = poCommonbd
                .seleccionarUsuById(psUserName);
        if (loUsuario == null) {
            Utils.agregarMsgWarn("El usuario no es válido");
            psCorreo = null;
        } else if (loUsuario.getTipoUsuario() == Constantes.lbUSUARIO_LDAP) {
            Utils.agregarMsgWarn("Esta opción solo esta disponible para "
                    + "usuarios locales, Para ingresar utilice su usario y "
                    + "contraseña de red corporativa");
            psCorreo = null;
        } else if (loUsuario.getCorreoElectronico().equals(psCorreo)) {
            StringBuilder loSbCuerpo = new StringBuilder();
            loSbCuerpo.append("<!DOCTYPE html PUBLIC '-//W3C//DTD XHTML 1.0 ");
            loSbCuerpo.append("Transitional//EN' 'http://www.w3.org/TR/xhtml1");
            loSbCuerpo.append("/DTD/xhtml1-transitional.dtd'><html xmlns=");
            loSbCuerpo.append("'http://www.w3.org/1999/xhtml'><head>");
            loSbCuerpo.append("<meta http-equiv='Content-Type' content=");
            loSbCuerpo.append("'text/html; charset=utf-8' /><title>COFIDI");
            loSbCuerpo.append("</title></head><body><p>Usuario: ");
            loSbCuerpo.append(Utils.getNombreCompleto(loUsuario));
            loSbCuerpo.append(", su contraseña solicitada de COFIDI es:");
            loSbCuerpo.append("</p></br><table><tbody><tr><td>•</td><td>");
            loSbCuerpo.append("<strong>Contraseña:</strong></td><td>");
            loSbCuerpo.append(EncryptUtil.desencriptarContrasenia(
                    loUsuario.getCveUsuario()));
            loSbCuerpo.append("</br></td></tr></tbody></table><br /><br />");
            loSbCuerpo.append("<hr color='#0000FF' /><p><span lang='ES-MX' ");
            loSbCuerpo.append("xml:lang='ES-MX'>El contenido de este mensaje ");
            loSbCuerpo.append("es confidencial. Si usted ha recibido este ");
            loSbCuerpo.append("mensaje por error, le ruego que no lo reenvíe ");
            loSbCuerpo.append("y lo borre inmediatamente.</span></p><p>The ");
            loSbCuerpo.append("contents of this message are confidential. If ");
            loSbCuerpo.append("message has been received in error, please do");
            loSbCuerpo.append(" not forward and destroy immediately.</p>");
            loSbCuerpo.append("<hr color='#FF6600' /></body></html>");

            List<XxcofidiUsuarioCorreoTab> laUsuariosCorreo = poCommonbd
                    .seleccionarUsuariosCorreo();

            if (laUsuariosCorreo.isEmpty()) {
                return lsResultado;
            }
            XxcofidiUsuarioCorreoTab loUsuarioCorreo = laUsuariosCorreo.get(0);
            Mailer loMailer = new Mailer();
            loMailer.setCorreo(loUsuario.getCorreoElectronico());
            loMailer.setAsunto("Televisa - Recuperar contrasenia COFIDI");
            loMailer.setCuerpo(loSbCuerpo.toString());

            if (loMailer.enviarCorreo(loUsuarioCorreo)) {
                Utils.agregarMsgInfo("Correo enviado satisfactoriamente");
                lsResultado = Constantes.lsOK;
                psUserName = null;
                psCorreo = null;
            } else {
                Utils.agregarMsgError(new StringBuilder(
                        "Ocurrio un error al enviar el correo a la cuenta '")
                        .append(loUsuario.getCorreoElectronico())
                        .append("', favor de intertar mas tarde").toString());
            }
        } else {
            Utils.agregarMsgInfo("El correo electrónico no es correcto");
            psUserName = null;
        }

        return lsResultado;
    }

}
