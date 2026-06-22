/**
 * Project: COFIDI
 * 
 * File: LDAP.java
 * 
 * Created on: Abril 28, 2015 at 17:01
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.ldap;

/**
 * Clase utilizada para realizar la busqueda de un usuario en los distintos
 * sitios del directorio activo de la institucion
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Abril 28, 2015 at 17:01
 */
import java.security.PrivilegedExceptionAction;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.directory.Attributes;												
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.ldap.InitialLdapContext;
import javax.naming.ldap.LdapContext;
//import javax.security.auth.Subject;
import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.NameCallback;
import javax.security.auth.callback.PasswordCallback;
import javax.security.auth.login.AppConfigurationEntry;
import javax.security.auth.login.AppConfigurationEntry.LoginModuleControlFlag;
import javax.security.auth.login.Configuration;
//import javax.security.auth.login.LoginContext;
//import javax.security.auth.login.LoginException;

import mx.com.televisa.cofidi.entity.XxcofidiUsuarioLdapTab;
import mx.com.televisa.cofidi.utilities.Constantes;
import mx.com.televisa.cofidi.utilities.EncryptUtil;
import mx.com.televisa.cofidi.utilities.Utils;

import org.apache.log4j.Logger;

public class LDAP implements PrivilegedExceptionAction<String> {

    private static final Logger              poLOGGER = Logger
                                                              .getLogger(
                                                              LDAP.class);
    private static final Map<String, String> paOptions;

    static {
        // Se inicializan las opciones
        paOptions = new HashMap<String, String>(2);
        paOptions.put("client", "true");
        paOptions.put("refreshKrb5Config", "true");
    }

    private String                 psUsuarioLdap;
    private XxcofidiUsuarioLdapTab poUsuarioLdapTab;

    // Constructor de la clase
    public LDAP(XxcofidiUsuarioLdapTab toUsuarioLdap) {
        poUsuarioLdapTab = toUsuarioLdap;
        System.setProperty("java.security.krb5.kdc", toUsuarioLdap.getHost());
        System.setProperty("java.security.krb5.realm",
                toUsuarioLdap.getDominio());
    }

    // Metodo sobreescrito
    /**
     * Realiza la Busqueda en el directorio activo de la configuracion actual
     */
    @Override
    public String run() throws Exception { // DMAP Comment : Dead Code Detected - The Following Method has no reference run
        Hashtable<String, Object> laParams = new Hashtable<String, Object>();
        laParams.put(Context.INITIAL_CONTEXT_FACTORY,
                "com.sun.jndi.ldap.LdapCtxFactory");
        laParams.put(Context.SECURITY_AUTHENTICATION,
                poUsuarioLdapTab.getTipoAutenticacion());
        laParams.put(Context.SECURITY_PRINCIPAL, getPrincipal());
        laParams.put(Context.SECURITY_CREDENTIALS, EncryptUtil
                .desencriptarContrasenia(poUsuarioLdapTab.getCveUsuarioLdap()));
        laParams.put(Context.PROVIDER_URL, getUrlProvider());

        LdapContext loContextoLdap = new InitialLdapContext(laParams, null);
        poLOGGER.info("Login LDAP Successful/////////////////////////");

        SearchControls loSearchControl = new SearchControls();
        loSearchControl.setSearchScope(SearchControls.SUBTREE_SCOPE);
        loSearchControl.setCountLimit(1);
        NamingEnumeration<SearchResult> loNamingEnumeration = loContextoLdap
                .search(getSearchDC(), "(sAMAccountName=" + psUsuarioLdap + ")",
                        null, loSearchControl);

        if (loNamingEnumeration.hasMoreElements()) {
            poLOGGER.info("SI EXISTE *************************************");
            SearchResult loSearchResult = loNamingEnumeration.next();
            Attributes loAttrs = loSearchResult.getAttributes();
            return loAttrs.get("displayname").get().toString();
        }

        poLOGGER.info("NO SE ENCUENTRA -----------------------------------");
        return Constantes.lsCAD_VACIA;
    }

    /**
     * Genera el principal name para esta configuracion
     * 
     * @return
     */
    private String getPrincipal() {
        StringBuilder loSb = new StringBuilder(
                poUsuarioLdapTab.getNomUsuarioLdap());
        loSb.append("@");
        loSb.append(poUsuarioLdapTab.getDominio());
        return loSb.toString();
    }

    /**
     * Genera la url para esta configuracion
     * 
     * @return
     */
    private String getUrlProvider() {
        StringBuilder loSb = new StringBuilder("LDAP://");
        loSb.append(poUsuarioLdapTab.getHost());
        loSb.append(":");
        loSb.append(poUsuarioLdapTab.getPuerto());
        return loSb.toString();
    }

    /**
     * Genera el Search DC para esta configuracion (cadena de configuracion para
     * la busqueda dentro del arbol del LDAP)
     * 
     * @return
     */
    private String getSearchDC() {
        StringBuilder loSb = new StringBuilder();
        if (!Utils.isNullOrEmpty(poUsuarioLdapTab.getDc1())) {
            loSb.append(",DC=");
            loSb.append(poUsuarioLdapTab.getDc1());
        }
        if (!Utils.isNullOrEmpty(poUsuarioLdapTab.getDc2())) {
            loSb.append(",DC=");
            loSb.append(poUsuarioLdapTab.getDc2());
        }
        if (!Utils.isNullOrEmpty(poUsuarioLdapTab.getDc3())) {
            loSb.append(",DC=");
            loSb.append(poUsuarioLdapTab.getDc3());
        }
        if (!Utils.isNullOrEmpty(poUsuarioLdapTab.getDc4())) {
            loSb.append(",DC=");
            loSb.append(poUsuarioLdapTab.getDc4());
        }
        if (loSb.length() == 0) {
            return Constantes.lsCAD_VACIA;
        }
        return loSb.toString().substring(1);
    }

    /**
     * Genera el callback para el usuario y el password especificado
     * 
     * @param tsUsername
     *            Usuario a validar
     * @param tsPassword
     *            Password a validar
     * @return
     */
    private CallbackHandler getUsernamePasswordHandler(final String tsUsername, // DMAP Comment : Dead Code Detected - The Following Method has no reference getUsernamePasswordHandler
            final String tsPassword) {

        final CallbackHandler loCallbackHandler = new CallbackHandler() {

            @Override
            public void handle(final Callback[] taCallback) { // DMAP Comment : Dead Code Detected - The Following Method has no reference handle
                for(int i = 0; i < taCallback.length; i ++) {
                    if (taCallback[i] instanceof NameCallback) {
                        final NameCallback loNameCallback = (NameCallback)
                            taCallback[i];
                        loNameCallback.setName(tsUsername);
                    } else if (taCallback[i] instanceof PasswordCallback) {
                        final PasswordCallback loPassCallback =
                            (PasswordCallback) taCallback[i];
                        loPassCallback.setPassword(tsPassword.toCharArray());
                    } else {
                        poLOGGER.error("Unsupported Callback: "
                                + taCallback[i].getClass().getName());
                    }
                }
            }
        };

        return loCallbackHandler;
    }

    /**
     * Genera la configuracion correspondiente al modulo de Kerberos, la cual
     * servira para poder logearse y lanzar una busqueda al LDAP
     * 
     * @return
     */
    private Configuration getKrb5Configuration() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getKrb5Configuration

        return new Configuration() {

            @Override
            public AppConfigurationEntry[] getAppConfigurationEntry( // DMAP Comment : Dead Code Detected - The Following Method has no reference getAppConfigurationEntry
                    String tsName) {
                return new AppConfigurationEntry[] { new AppConfigurationEntry(
                        "com.sun.security.auth.module.Krb5LoginModule",
                        LoginModuleControlFlag.REQUIRED, paOptions) };
            }
        };
    }

    /**
     * Realiza la busqueda de un usuario en el LDAP de la configuracion actual
     * 
     * @param tsUsuarioLdap
     *            Usuario que se desea buscar (username)
     * 
     * @return null en caso de error, Cadena vacia en caso de no encontrar al
     *         usuario y el Nombre completo del usuario en caso de encontrar el
     *         usuario especificado
     */
    public String buscarUsuarioLdap(String tsUsuarioLdap) { // DMAP Comment : Dead Code Detected - The Following Method has no reference buscarUsuarioLdap
        psUsuarioLdap = tsUsuarioLdap;

		/*
		APSI
		240209
		JASB
        String lsRes = Constantes.lsCAD_VACIA;
		
        // Login de Kerberos
        LoginContext loLoginContext = validarUsuario();
        if (loLoginContext == null) {
            return null;
        }
        try {
            // Ejecutar la busqueda en el LDAP
            lsRes = Subject.doAs(loLoginContext.getSubject(), this);

            poLOGGER.error(
                    new StringBuilder("Resultado de la busqueda Kerberos '")
                    .append(psUsuarioLdap).append("': '")
                    .append(lsRes).append("'").toString());

        } catch (Exception e) {
            poLOGGER.error("*** ERROR: " + e);
        }
        try {
            loLoginContext.logout();
            loLoginContext = null;
        } catch (LoginException e) {
            poLOGGER.error("*** ERROR en logout Kerberos: " + e);
        }
        return lsRes;
		*/
		try {
        	String strUsuario = encontrarUsuarioLDAP();
			if(strUsuario!=""){
			    return strUsuario;
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			poLOGGER.error("*** ERROR en buscar Usuario Ldap: " + e);
		}
		return null;
    }

    /**
     * Verifica que un usuario se logee en el directorio
     * 
     * @return
     */
	/*
	APSI
	240209
	Se cambia por metodo nuevo
	JASB
    public LoginContext validarUsuario() {
        // Login de Kerberos
        LoginContext loLoginContext = null;
        try {
            loLoginContext = new LoginContext("doesn't matter", null,
                    getUsernamePasswordHandler(poUsuarioLdapTab
                            .getNomUsuarioLdap(), EncryptUtil
                            .desencriptarContrasenia(poUsuarioLdapTab
                                    .getCveUsuarioLdap())),
                    getKrb5Configuration());
            // Descomentar para validar las credenciales de Kerberos, si se
            // comenta unicamente valida el usuario (no toma en cuenta la
            // contraseña del mismo)
            loLoginContext.login();
        } catch (LoginException e) {
            poLOGGER.error("*** ERROR Kerberos: " + e);
            if (e.getMessage() != null
                    && "Receive timed out".equalsIgnoreCase(e.getMessage())) {
                Utils.agregarMsgFatal("El directorio activo no responde o "
                        + "está inactivo, por favor intente más tarde");
            }
            loLoginContext = null;
        }
        return loLoginContext;
    }
	*/																 
/**
     * Verifica que un usuario se logee en el directorio
     * 
     * @return
     */
	/*
	APSI
	240209
	JASB
	Nuevo metodo
	*/
    public boolean validarUsuario() { // DMAP Comment : Dead Code Detected - The Following Method has no reference validarUsuario
        try {        	
        	
        	Hashtable<String, Object> env = new Hashtable<String, Object>();
            env.put(Context.INITIAL_CONTEXT_FACTORY,"com.sun.jndi.ldap.LdapCtxFactory");
            env.put(Context.PROVIDER_URL, "LDAP://" + poUsuarioLdapTab.getHost()+":"+poUsuarioLdapTab.getPuerto());
//            env.put(Context.PROVIDER_URL, "LDAP://10.134.0.51:389");
            env.put(Context.SECURITY_AUTHENTICATION, "simple"); //"simple"
            env.put(Context.SECURITY_PRINCIPAL, poUsuarioLdapTab.getNomUsuarioLdap()+"@"+poUsuarioLdapTab.getDominio());
            env.put(Context.SECURITY_CREDENTIALS, EncryptUtil
                    .desencriptarContrasenia(poUsuarioLdapTab
                            .getCveUsuarioLdap()));
            LdapContext loContextoLdap = new InitialLdapContext(env, null);
            // Si llega a este punto, quiere decir que ya paso por el LDAP
    		return true;
    		
        } catch (Exception e) {
            poLOGGER.error("*** ERROR Validar Usuario LDAP: " + e);
            if (e.getMessage() != null
                    && "Receive timed out".equalsIgnoreCase(e.getMessage())) {
                Utils.agregarMsgFatal("El directorio activo no responde o "
                        + "está inactivo, por favor intente más tarde");
            }
        }
        return false;
    }
     
	/* Busca un usuario en el directorio Activo
     * 
     * @return String
     */
	/*
	APSI
	240209
	JASB
	Nuevo metodo para encontrar un usuario en el directorio activo
	*/    
    public String encontrarUsuarioLDAP() throws Exception {
        Hashtable<String, Object> laParams = new Hashtable<String, Object>();
        laParams.put(Context.INITIAL_CONTEXT_FACTORY,
                "com.sun.jndi.ldap.LdapCtxFactory");
        laParams.put(Context.SECURITY_AUTHENTICATION,
                poUsuarioLdapTab.getTipoAutenticacion());
        laParams.put(Context.SECURITY_PRINCIPAL, getPrincipal());
        laParams.put(Context.SECURITY_CREDENTIALS, EncryptUtil
                .desencriptarContrasenia(poUsuarioLdapTab.getCveUsuarioLdap()));
        laParams.put(Context.PROVIDER_URL, getUrlProvider());

        LdapContext loContextoLdap = new InitialLdapContext(laParams, null);
        poLOGGER.info("Login LDAP Successful/////////////////////////");

        SearchControls loSearchControl = new SearchControls();
        loSearchControl.setSearchScope(SearchControls.SUBTREE_SCOPE);
        loSearchControl.setCountLimit(1);
        NamingEnumeration<SearchResult> loNamingEnumeration = loContextoLdap
                .search(getSearchDC(), "(sAMAccountName=" + psUsuarioLdap + ")",
                        null, loSearchControl);

        if (loNamingEnumeration.hasMoreElements()) {
            poLOGGER.info("SI EXISTE *************************************");
            SearchResult loSearchResult = loNamingEnumeration.next();
            Attributes loAttrs = loSearchResult.getAttributes();
            return loAttrs.get("displayname").get().toString();
        }
        poLOGGER.info("NO SE ENCUENTRA -----------------------------------");
        return "";
        
    }																		

}
