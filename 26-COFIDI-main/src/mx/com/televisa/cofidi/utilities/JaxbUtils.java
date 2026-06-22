/*
 * Project: COFIDI
 * 
 * File: JaxbUtils.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - Televisa- 2015
 */
package mx.com.televisa.cofidi.utilities;

import java.io.File;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import mx.com.televisa.cofidi.cfd.Comprobante;
import mx.com.televisa.cofidi.cfd.ObjectFactory;
import mx.com.televisa.cofidi.retenciones.Retenciones;

/*
 * Implementación de metodos de conversion JAXB
 * 
 * @author ItWeb / Ramsses Solis Hernandez
 * 
 * Se implementan los metodos para hacer el proceso de unmarshaller y convertir
 * los archviso XML en Objetos java.
 * 
 * @version 1.0.0
 * 
 * @date Marzo 12, 2015 at 16:17
 */
public class JaxbUtils {

    /**
     * Convierte un archivo XML a un objeto Comprobante de tipo CFD
     * 
     * @param tsFilePath
     *            La ruta del XML a transformar
     * @return
     *         Objeto Comprobante
     * 
     * @throws JAXBException
     *             Si el archivo no cumple con el scheme
     */
    public static Comprobante convertXmltoComprobanteCfd(String tsFilePath) // DMAP Comment : Dead Code Detected - The Following Method has no reference convertXmltoComprobanteCfd
            throws JAXBException {

        JAXBContext loJaxbContext = JAXBContext
                .newInstance(ObjectFactory.class);
        Unmarshaller loUnmarshaller = loJaxbContext.createUnmarshaller();
        Comprobante loCfd = (Comprobante) loUnmarshaller.unmarshal(new File(
                tsFilePath));

        return loCfd;

    }

    /**
     * Convierte un archivo XML a un objeto Comprobante de tipo CFDI
     * 
     * @param tsFilePath
     *            La ruta del XML a transformar
     * @return
     *         Objeto Comprobante
     * 
     * @throws JAXBException
     *             Si el archivo no cumple con el scheme
     */
    public static mx.com.televisa.cofidi.cfdi.Comprobante
            convertXmltoComprobanteCfdi(String tsFilePath) // DMAP Comment : Dead Code Detected - The Following Method has no reference convertXmltoComprobanteCfdi
                    throws JAXBException {

        JAXBContext loJaxbContext = JAXBContext
                .newInstance(mx.com.televisa.cofidi.cfdi.ObjectFactory.class);
        Unmarshaller loUnmarshaller = loJaxbContext.createUnmarshaller();
        mx.com.televisa.cofidi.cfdi.Comprobante loCfdi =
            (mx.com.televisa.cofidi.cfdi.Comprobante) loUnmarshaller
                    .unmarshal(new File(tsFilePath));

        return loCfdi;

    }

    /**
     * Convierte un archivo XML a un objeto Comprobante de tipo Retenciones
     * 
     * @param tsFilePath
     *            La ruta del XML a transformar
     * 
     * @return
     *         Objeto Comprobante
     * 
     * @throws JAXBException
     *             Si el archivo no cumple con el scheme
     */
    public static Retenciones convertXmltoComprobanteRetenciones( // DMAP Comment : Dead Code Detected - The Following Method has no reference convertXmltoComprobanteRetenciones
            String tsFilePath)
            throws JAXBException {

        JAXBContext loJaxbContext = JAXBContext.newInstance(
                mx.com.televisa.cofidi.retenciones.ObjectFactory.class);
        Unmarshaller loUnmarshaller = loJaxbContext.createUnmarshaller();
        Retenciones loRetenciones = (Retenciones) loUnmarshaller
                .unmarshal(new File(tsFilePath));

        return loRetenciones;

    }

    /**
     * Convierte un archivo XML a un objeto Comprobante de tipo CFDI version 3.3
     * 
     * @param tsFilePath
     *            La ruta del XML a transformar
     * @return Objeto Comprobante version 3.3
     * 
     * @throws JAXBException
     *             Si el archivo no cumple con el scheme
     */
    public static mx.com.televisa.cofidi.cfdi33.Comprobante 
            convertXmltoComprobanteCfdi33( // DMAP Comment : Dead Code Detected - The Following Method has no reference convertXmltoComprobanteCfdi33
            String tsFilePath) throws JAXBException {

        JAXBContext loJaxbContext33 = JAXBContext
                .newInstance(mx.com.televisa.cofidi.cfdi33.ObjectFactory.class);
        Unmarshaller loUnmarshaller = loJaxbContext33.createUnmarshaller();
        mx.com.televisa.cofidi.cfdi33.Comprobante loCfdi33 = 
                (mx.com.televisa.cofidi.cfdi33.Comprobante) loUnmarshaller
                .unmarshal(new File(tsFilePath));

        return loCfdi33;

    }

}
