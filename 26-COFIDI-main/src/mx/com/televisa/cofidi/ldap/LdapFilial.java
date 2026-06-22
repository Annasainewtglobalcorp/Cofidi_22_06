package mx.com.televisa.cofidi.ldap;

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
import javax.security.auth.Subject;
import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.NameCallback;
import javax.security.auth.callback.PasswordCallback;
import javax.security.auth.login.AppConfigurationEntry;
import javax.security.auth.login.AppConfigurationEntry.LoginModuleControlFlag;
import javax.security.auth.login.Configuration;
import javax.security.auth.login.LoginContext;
import javax.security.auth.login.LoginException;

public class LdapFilial implements
        PrivilegedExceptionAction<Object> {

    public static void main(String[] argv) {
        System.out.println("kerbFile: "
                + System.getProperty("ava.security.krb5.conf"));
        System.out.println("realm: "
                + System.getProperty("java.security.krb5.realm"));
        System.out.println("kdc: "
                + System.getProperty("java.security.krb5.kdc"));
        System.out.println("YYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYY");

        // LdapContinuationDemoAction.probar();
        probarFilial();

        System.clearProperty("java.security.krb5.kdc");
        System.clearProperty("java.security.krb5.realm");
        System.clearProperty("java.security.krb5.conf");

        System.out.println("kerbFile: "
                + System.getProperty("java.security.krb5.conf"));
        System.out.println("realm: "
                + System.getProperty("java.security.krb5.realm"));
        System.out.println("kdc: "
                + System.getProperty("java.security.krb5.kdc"));
        // System.setProperty("java.security.krb5.kdc","");
        // System.setProperty("java.security.krb5.realm","");
        System.out.println("YYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYY");

        System.out
                .println("probando CORP...OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO");
        LdapContinuationDemoAction.probar();
        // probarFilial();

        System.out.println("kerbFile: "
                + System.getProperty("java.security.krb5.conf"));
        System.out.println("realm: "
                + System.getProperty("java.security.krb5.realm"));
        System.out.println("kdc: "
                + System.getProperty("java.security.krb5.kdc"));
        System.out.println("YYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYYY");
    }

    public static void probarFilial() {

        try {
            String username = "cofidi_bestel";
            String password = "Televisa.15";

            // String pwd = System.getProperty("user.dir");
            // String krb5Conf = new java.io.File(pwd,
            // "/KerberosFiles/krb5.ini").getAbsolutePath();
            // System.setProperty("java.security.krb5.conf", krb5Conf);
            // System.out.println("krb5Conf: " + krb5Conf);

            System.setProperty("sun.security.krb5.debug", "true");
            System.setProperty("java.security.krb5.kdc",
                    "filial.televisa.com.mx");
            System.setProperty("java.security.krb5.realm",
                    "FILIAL.TELEVISA.COM.MX");
            // System.setProperty("java.security.krb5.conf",
            // "D:/Ambiente/Workspace/COFIDI/KerberosFiles/krb5Filial.ini");

            // Login to the domain via Kerberos
            LoginContext loginCtx = new LoginContext("doesn't matter", null,
                    getUsernamePasswordHandler(username, password),
                    getKrb5Configuration());

            System.out.println("********************************");
            System.out.println("      KRB5 Login");
            System.out.println("********************************");

            Subject subject = loginCtx.getSubject();
            System.out.println("subject; " + subject);

            loginCtx.login();

            System.out
                    .println("Login Successful/////////////////////////////////");

            // Execute the LDAP search as the user logged in above
            LdapFilial action = new LdapFilial();

            Subject.doAs(loginCtx.getSubject(), action);
            try {
                loginCtx.logout();
            } catch (LoginException e) {
                System.out.println("*** ERROR en logout Kerberos: " + e);
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("*** ERROR: " + e);
        }

    }

    private LdapFilial() {
    }

    @Override
    public Object run() throws Exception { // DMAP Comment : Dead Code Detected - The Following Method has no reference run
        System.out.println("********************************");
        System.out.println("      LDAP Login");
        System.out.println("********************************");

        // Setup the directory context environment
        Hashtable<String, Object> env = new Hashtable<String, Object>();
        env.put(Context.INITIAL_CONTEXT_FACTORY,
                "com.sun.jndi.ldap.LdapCtxFactory");
        env.put(Context.SECURITY_AUTHENTICATION, "Simple");
        env.put(Context.SECURITY_PRINCIPAL,
                "cofidi_bestel@FILIAL.TELEVISA.COM.MX");
        env.put(Context.SECURITY_CREDENTIALS, "Televisa.15");
        env.put(Context.PROVIDER_URL, "LDAP://filial.televisa.com.mx:389");

        LdapContext dirCtx = new InitialLdapContext(env, null);
        System.out.println("dirCtx: " + dirCtx);

        SearchControls searchControls = new SearchControls();
        searchControls.setSearchScope(SearchControls.SUBTREE_SCOPE);
        searchControls.setCountLimit(1);
        NamingEnumeration<SearchResult> enumeration = dirCtx.search(
                "DC=filial,DC=televisa,DC=com,DC=mx",
                // "(mailNickname=rguillenv)", null,
                "(mailNickname=japerezcor)", null,
                // "(mailNickname=Jromeroq)", null,
                // "(displayName=Perez Coronado Jared Areli)", null,
                // "(displayName=Ocampo Urban Joel)", null,
                // "(givenName=rguillenv)", null,
                // "(mail=jocampour@televisa.com.mx)", null,
                // "(mail=Asanchez1@televisa.com.mx)", null,
                // "(sn=Ocampo Urban)", null,
                // sn=sn: Romero Quiroz
                // "(samaccountname=Asanchez1)", null,
                // "(sAMAccountName=Asanchez1)", null,
                // samaccountname=sAMAccountName: jocampour
                // samaccountname=sAMAccountName: Jromeroq
                // "(userPrincipalName=asanchez1@televisa.com.mx)", null,
                // userprincipalname=userPrincipalName:
                // jocampour@corp.televisa.com.mx

                searchControls);

        if (enumeration.hasMoreElements()) {
            System.out
                    .println("\nSI EXISTE ***************************************\n\n");
            SearchResult result = null;
            // while((result= enumeration.next())!=null) {
            if ((result = enumeration.next()) != null) {
                Attributes attrs = result.getAttributes();
                System.out.println(String.format("DAtos: %s, %s, %s, %s, %s",
                        attrs.get("mailNickname"), attrs.get("samaccountname"),
                        attrs.get("user"),
                        attrs.get("givenName"), attrs.get("displayname")));
                // System.out.println("DATOS2: " + attrs);
            }
            return result;
        }

        System.err
                .println("\nNO SE ENCUENTROA -------------------------------------\n\n");
        return null;
    }

    // JAAS callback handler for username and password Kerberos authn
    private static CallbackHandler getUsernamePasswordHandler(
            final String username, final String password) {

        final CallbackHandler handler = new CallbackHandler() {

            @Override
            public void handle(final Callback[] callback) { // DMAP Comment : Dead Code Detected - The Following Method has no reference handle
                for(int i = 0; i < callback.length; i ++) {
                    if (callback[i] instanceof NameCallback) {
                        final NameCallback nameCallback = (NameCallback) callback[i];
                        nameCallback.setName(username);
                    } else if (callback[i] instanceof PasswordCallback) {
                        final PasswordCallback passCallback = (PasswordCallback) callback[i];
                        passCallback.setPassword(password.toCharArray());
                    } else {
                        System.err.println("Unsupported Callback: "
                                + callback[i].getClass().getName());
                    }
                }
            }
        };

        return handler;
    }

    private static Configuration getKrb5Configuration() {
        return new Configuration() {

            @Override
            public AppConfigurationEntry[] getAppConfigurationEntry(String name) { // DMAP Comment : Dead Code Detected - The Following Method has no reference getAppConfigurationEntry
                Map<String, String> options = new HashMap<String, String>();
                options.put("client", "true");
                options.put("refreshKrb5Config", "true");
                return new AppConfigurationEntry[] {
                        new AppConfigurationEntry(
                                "com.sun.security.auth.module.Krb5LoginModule",
                                LoginModuleControlFlag.REQUIRED, options)
                };
            }
        };
    }

}
