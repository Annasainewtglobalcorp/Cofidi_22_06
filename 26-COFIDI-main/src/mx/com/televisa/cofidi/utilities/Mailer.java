/**
 * Project: COFIDI
 * 
 * File: Mailer.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.utilities;

import java.io.Serializable;
import java.util.Date;
import java.util.Properties;

import javax.mail.Address;
import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import mx.com.televisa.cofidi.entity.XxcofidiUsuarioCorreoTab;

import org.apache.log4j.Logger;
import org.jboss.seam.annotations.Name;

/**
 * Implementación del envio de correos electronicos
 * 
 * @author ItWeb / Roman Ortiz Sánchez
 * 
 *         Utiliza una configuracion SMTP para envio de correos electronicos
 * 
 * @version 1.0.0
 * 
 * @date Marzo 12, 2015 at 16:17
 */
@Name("mailer")
public class Mailer implements Serializable {

    // Variable autogenerada por la herramienta
    private static final long   serialVersionUID = -8993429785728160385L; // DMAP Comment : Dead Code Detected - The Following Field has no reference serialVersionUID
    private static final Logger poLOGGER         = Logger.getLogger(
                                                         Mailer.class);

    private String              psCorreo;
    private String              psAsunto;
    private String              psCuerpo;

    // Constructor de la clase
    public Mailer() {

    }

    /**
     * Metodo que realiza el envio de un correo electronico
     * 
     * @param toUsuarioCorreo
     *            Datos de conexion de correo
     * 
     * @return true, si el correo fue enviado correctamente, false en caso
     *         contrario
     */
    public boolean enviarCorreo(XxcofidiUsuarioCorreoTab toUsuarioCorreo) { // DMAP Comment : Dead Code Detected - The Following Method has no reference enviarCorreo
        boolean lbResultado = false;
        poLOGGER.info("Enviando a: " + psCorreo);
        try {

            Session loSession = configurarSMTP(toUsuarioCorreo);

            MimeMessage loMimeMessage = configurarFromReply(loSession,
                    psAsunto, psCorreo, toUsuarioCorreo);

            // ENVOLTURA
            MimeBodyPart loBodyPartWrap = new MimeBodyPart();

            // TEXT/HTML TEXTO ALTERNATIVO
            BodyPart loBodyPart = new MimeBodyPart();
            loBodyPart.setContent(psCuerpo, "text/html; charset=utf-8");
            Multipart loMultipart = new MimeMultipart("alternative");
            MimeBodyPart loBodyPartText = new MimeBodyPart();
            loBodyPartText.setText(psCuerpo, Constantes.lsCODIFICACION);
            loMultipart.addBodyPart(loBodyPartText);
            loMultipart.addBodyPart(loBodyPart);
            loBodyPartWrap.setContent(loMultipart);

            MimeMultipart loMultipartContent = new MimeMultipart("related");
            loMimeMessage.setContent(loMultipartContent);
            loMultipartContent.addBodyPart(loBodyPartWrap);

            // ENVIAR MENSAJE
            loMimeMessage.setSentDate(new Date());
            Transport.send(loMimeMessage);
            lbResultado = true;
        } catch (AddressException e) {
            lbResultado = false;
            poLOGGER.error("Error de puertos: ", e);
        } catch (MessagingException e) {
            lbResultado = false;
            poLOGGER.error("Error de envio: ", e);
        } catch (Exception e) {
            lbResultado = false;
            poLOGGER.error("Error desconocido: ", e);
        }
        poLOGGER.info("Resultado, enviarCorreo: " + lbResultado);

        return lbResultado;
    }

    /**
     * Contiene la configuracion del correo SMTP
     * 
     * @param toUsuarioCorreo
     * 
     * @return Objeto Session con las credenciales de autenticacion del SMTP
     */
    private Session configurarSMTP(
            XxcofidiUsuarioCorreoTab toUsuarioCorreo) {
        Properties loProperties = new Properties();
        loProperties.put("mail.smtp.host", toUsuarioCorreo.getHost());
        loProperties.put("mail.smtp.port", toUsuarioCorreo.getPuerto());
        loProperties.put("mail.smtp.auth", toUsuarioCorreo.getAutenticacion());

        final String lsUsuario = toUsuarioCorreo.getNomUsuarioCorreo();
        final String lsClave = EncryptUtil.desencriptarContrasenia(
                toUsuarioCorreo.getCveUsuarioCorreo());
        Session loSession = Session.getInstance(loProperties,
                new Authenticator() {

                    protected PasswordAuthentication getPasswordAuthentication() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPasswordAuthentication
                        return new PasswordAuthentication(lsUsuario, lsClave);
                    }
                });
        return loSession;
    }

    /**
     * Contiene la configuracion de los datos para respuesta del correo
     * 
     * @param toSession
     *            Objeto con las credenciales del SMTP
     * @param tsAsunto
     *            El asunto del correo electronico
     * @param tsPara
     *            Cuenta de correo a la que se desea hacer el envio
     * @param toUsuarioCorreo
     * @return Objeto MimeMessage con la configuracion establecida
     * 
     * @throws MessagingException
     */
    private MimeMessage configurarFromReply(Session toSession, String tsAsunto,
            String tsPara, XxcofidiUsuarioCorreoTab toUsuarioCorreo)
            throws MessagingException {
        MimeMessage loMimeMessage = new MimeMessage(toSession);

        loMimeMessage.setSubject(tsAsunto, Constantes.lsCODIFICACION);
        loMimeMessage
                .setFrom(new InternetAddress(toUsuarioCorreo.getRemitente()));
        loMimeMessage.setReplyTo(new Address[] { new InternetAddress(
                toUsuarioCorreo.getRemitenteNoEnviar()) });
        loMimeMessage.setRecipients(Message.RecipientType.TO,
                InternetAddress.parse(tsPara));
        return loMimeMessage;
    }

    // Getter's y Setter's generados automaticamente
    public String getCuerpo() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getCuerpo
        return psCuerpo;
    }

    public void setCuerpo(String cuerpo) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setCuerpo
        this.psCuerpo = cuerpo;
    }

    public String getAsunto() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getAsunto
        return psAsunto;
    }

    public void setAsunto(String asunto) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setAsunto
        this.psAsunto = asunto;
    }

    public String getCorreo() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getCorreo
        return psCorreo;
    }

    public void setCorreo(String correo) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setCorreo
        this.psCorreo = correo;
    }

}
