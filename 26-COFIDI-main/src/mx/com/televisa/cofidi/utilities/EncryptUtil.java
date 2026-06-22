/*
 * Project: COFIDI
 * 
 * File: EncryptUtil.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.utilities;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;

/*
 * Implementación de la encriptación requerida para el proyecto
 * 
 * @author ItWeb / Roman Ortiz Sánchez
 * 
 * Utiliza una encriptación MD5 para las contraseñas
 * 
 * @version 1.0.0
 * 
 * @date Marzo 12, 2015 at 16:17
 */
public class EncryptUtil {

    private static final Logger  poLOGGER         = Logger.getLogger(
                                                          EncryptUtil.class);
    private static final String  psLLAVE_SECRETA  = "TelevisaCOFIDI";
    private static MessageDigest poENCRIPTADOR;
    private static final String  psTIPO_ALGORITMO = "DESede";

    /**
     * Inicializa las variables estaticas que no se pueden inicializar
     * directamente en la declaracion
     */
    static {
        try {
            poENCRIPTADOR = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            poLOGGER.error("Error al instanciar MessageDigest: ", e);
        }
    }

    /**
     * Realiza la encriptación del texto especificado
     * 
     * @param tsTexto
     *            El texto que se desea encriptar
     * 
     * @return Texto encriptado
     */
    public static String encriptarContrasenia(String tsTexto) {
        String lsCadenaEncriptada = null;
        try {
            byte[] laPasswordDigest = poENCRIPTADOR.digest(psLLAVE_SECRETA
                    .getBytes(Constantes.lsCODIFICACION));
            byte[] laLlaveBytes = Arrays.copyOf(laPasswordDigest, 24);

            SecretKey loLlaveSecreta = new SecretKeySpec(laLlaveBytes,
                    psTIPO_ALGORITMO);
            Cipher loCifra = Cipher.getInstance(psTIPO_ALGORITMO);
            loCifra.init(Cipher.ENCRYPT_MODE, loLlaveSecreta);

            byte[] laTextoPlano = tsTexto.getBytes(Constantes.lsCODIFICACION);
            byte[] laBuffer = loCifra.doFinal(laTextoPlano);
            byte[] laBase64 = Base64.encodeBase64(laBuffer);
            lsCadenaEncriptada = new String(laBase64);

        } catch (Exception e) {
            poLOGGER.error("Error en encriptar()", e);
        }
        return lsCadenaEncriptada;
    }

    /**
     * Realiza la desencriptación del texto especificado
     * 
     * @param tsTextoEncriptado
     *            Texto que se desea desencriptar
     * 
     * @return Texto desencriptado
     */
    public static String desencriptarContrasenia(String tsTextoEncriptado) { // DMAP Comment : Dead Code Detected - The Following Method has no reference desencriptarContrasenia
        String lsCadenaDesencriptada = null;
        try {
            byte[] laMensage = Base64.decodeBase64(tsTextoEncriptado
                    .getBytes(Constantes.lsCODIFICACION));
            byte[] laPasswordDigest = poENCRIPTADOR.digest(psLLAVE_SECRETA
                    .getBytes(Constantes.lsCODIFICACION));
            byte[] laLlaveBytes = Arrays.copyOf(laPasswordDigest, 24);
            SecretKey loLlaveSecreta = new SecretKeySpec(laLlaveBytes,
                    psTIPO_ALGORITMO);
            Cipher loCifra = Cipher.getInstance(psTIPO_ALGORITMO);
            loCifra.init(Cipher.DECRYPT_MODE, loLlaveSecreta);
            byte[] laTextoPlano = loCifra.doFinal(laMensage);

            lsCadenaDesencriptada = new String(laTextoPlano,
                    Constantes.lsCODIFICACION);
            poLOGGER.info("lsCadenaDesencriptada: " + lsCadenaDesencriptada);

        } catch (Exception e) {
            poLOGGER.error("Error en desencriptar()", e);
        }
        return lsCadenaDesencriptada;
    }

    public static void main(String[] args) {
		System.out.println(encriptarContrasenia("P0kew3b14071976"));
	}
    
}
