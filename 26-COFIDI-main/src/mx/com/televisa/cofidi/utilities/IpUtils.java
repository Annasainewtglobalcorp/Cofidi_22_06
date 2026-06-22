/*
 * Project: COFIDI
 * 
 * File: IpUtils.java
 * 
 * Created on: Junio 02, 2015 at 10:00
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.utilities;

import java.util.StringTokenizer;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import org.jboss.seam.web.ServletContexts;

/*
 * Implementación de metodos de obtencion de la ip del cliente
 * 
 * @author ItWeb / Roman Ortiz Sánchez
 * 
 * Obtiene la IP del cliente, unicamente IP v4
 * 
 * @version 1.0.0
 * 
 * @date Junio 02, 2015 at 10:00
 */
public class IpUtils {

    private static final Pattern loPATTERN_IP;

    // Inicializacion de variables estaticas
    static {
        loPATTERN_IP = Pattern
                .compile("^(?:(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)"
                        + "\\.){3}(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$");
    }

    /**
     * Convierte una ip a numero
     * 
     * @param tsIp
     *            Direccion IP a transformar
     * @return
     */
    private static long getIpV4ToLong(String tsIp) {
        String[] laOctetos = tsIp.split("\\.");
        return (Long.parseLong(laOctetos[0]) << 24)
                + (Integer.parseInt(laOctetos[1]) << 16)
                + (Integer.parseInt(laOctetos[2]) << 8)
                + Integer.parseInt(laOctetos[3]);
    }

    /**
     * Define si una IP es o no privada
     * 
     * @param tsIp
     *            Direccion IP a validar
     * @return true si es privada, false en caso contrario
     */
    private static boolean isIPv4Private(String tsIp) {
        long liLongIp = getIpV4ToLong(tsIp);
        return (liLongIp >= getIpV4ToLong("10.0.0.0")
                && liLongIp <= getIpV4ToLong("10.255.255.255"))
                || (liLongIp >= getIpV4ToLong("172.16.0.0")
                && liLongIp <= getIpV4ToLong("172.31.255.255"))
                || liLongIp >= getIpV4ToLong("192.168.0.0")
                && liLongIp <= getIpV4ToLong("192.168.255.255");
    }

    /**
     * Valida si una ip tiene un formato valido
     * 
     * @param tsIp
     *            Direccion IP a validar
     * @return true si es formato valido, false en caso contrario
     */
    private static boolean isIPv4Valid(String tsIp) {
        return loPATTERN_IP.matcher(tsIp).matches();
    }

    /**
     * Obtiene la ip de un cliente a partir del objeto requuest (solicitud)
     * 
     * @return La ip del cliente
     */
    public static String getIpFromRequest() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getIpFromRequest
        HttpServletRequest loRequest = ServletContexts.getInstance()
                .getRequest();
        String lsIpCliente;
        boolean lbValida = false;
        if ((lsIpCliente = loRequest.getHeader("x-forwarded-for")) != null) {
            StringTokenizer loTokenizer = new StringTokenizer(lsIpCliente, ",");
            while (loTokenizer.hasMoreTokens()) {
                lsIpCliente = loTokenizer.nextToken().trim();
                if (isIPv4Valid(lsIpCliente) && !isIPv4Private(lsIpCliente)) {
                    lbValida = true;
                    break;
                }
            }
        }
        if (!lbValida) {
            lsIpCliente = loRequest.getRemoteAddr();
        }
        return lsIpCliente;
    }

}
