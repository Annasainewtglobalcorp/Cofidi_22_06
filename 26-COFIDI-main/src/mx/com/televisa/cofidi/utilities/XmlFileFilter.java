/**
 * Project: COFIDI
 * 
 * File: XmlFileFilter.java
 * 
 * Created on: Junio 5, 2015 at 12:15
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.utilities;

import java.io.File;
import java.io.FileFilter;

/**
 * Clase que implementa FileFilter para su uso en la carga de archivos
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
public class XmlFileFilter implements FileFilter {

    @Override
    /**
     * Sobreescritura del metodo accept de la interface
     * 
     * @param loPathName
     *      File apuntando al directorio donde se filtra
     */
    public boolean accept(File loPathName) { // DMAP Comment : Dead Code Detected - The Following Method has no reference accept

        String lsName = loPathName.getName().toLowerCase();

        if (lsName.endsWith("xml")) {

            return true;

        }

        return false;

    }

}
