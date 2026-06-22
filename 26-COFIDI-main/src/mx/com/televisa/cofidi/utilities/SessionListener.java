package mx.com.televisa.cofidi.utilities;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

import mx.com.televisa.cofidi.entity.XxcofidiUsuarioTab;

import org.apache.log4j.Logger;

public class SessionListener implements HttpSessionListener {

    private static Logger                poLOGGER       = Logger.getLogger(SessionListener.class);
    private static Map<Integer, Integer> paMapaSesiones = new HashMap<Integer, Integer>();

    /**
     * Metodo encargado de verificar si un usuario que acaba de entrar al
     * sistema, tiene una sesion activa, sino lo registra
     * 
     * @param tiPkUsuario
     *            Identificador del usuario que inicio sesion
     * 
     * @return false si el usuario no tienen una sesion activa, true en caso
     *         contrario
     */
    public static boolean validarSesion(Integer tiPkUsuario) { // DMAP Comment : Dead Code Detected - The Following Method has no reference validarSesion
        poLOGGER.info("Usuarios Logeados: " + paMapaSesiones.size());
        if (paMapaSesiones.containsKey(tiPkUsuario)) {
            poLOGGER.info("Logeando usuario: " + tiPkUsuario);
            return false;
        }
        // Se registra en las sesiones activas
        paMapaSesiones.put(tiPkUsuario, tiPkUsuario);
        return true;
    }

    /**
     * Elimina al usuario especificado del registro de sesiones activas
     * 
     * @param tiPkUsuario
     *            Identificador del usuario logeado
     */
    public static void eliminarSesion(Integer tiPkUsuario) {
        paMapaSesiones.remove(tiPkUsuario);
    }

    /**
     * Metodo que escucha cuando una sesion es creada
     */
    public void sessionCreated(HttpSessionEvent event) { // DMAP Comment : Dead Code Detected - The Following Method has no reference sessionCreated
        // log.info("Sesion creada...");
        // No utilizado
    }

    /**
     * Metodo que escucha cuando una sesion es destruida
     */
    public void sessionDestroyed(HttpSessionEvent event) { // DMAP Comment : Dead Code Detected - The Following Method has no reference sessionDestroyed
        HttpSession session = event.getSession();
        // poLOGGER.info("Destruyendo session: " + session.getId());
        XxcofidiUsuarioTab usrSesion = (XxcofidiUsuarioTab) session
                .getAttribute("usr");
        if (usrSesion != null) {
            // Si la sesion tiene un usuario logeado, este se tiene que eliminar
            // del registro
            // poLOGGER.info("Eliminando sesion de: " +
            // usrSesion.getUserName());
            eliminarSesion(usrSesion.getIdUsuarioPk().intValue());
        }
    }

}
