/**
 * Project: COFIDI
 * 
 * File: GenerarQr.java
 * 
 * Created on: Julio 21, 2017 at 15:17
 * 
 * Copyright (c) - ItWeb- 2017
 */
package mx.com.televisa.cofidi.utilities;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

import mx.com.televisa.cofidi.dto.ReporteGenericoDTO;
import net.glxn.qrgen.core.image.ImageType;
import net.glxn.qrgen.javase.QRCode;

import org.jboss.seam.ScopeType;
import org.jboss.seam.annotations.Name;
import org.jboss.seam.annotations.Scope;

/*
 * Clase para generar el codigo QR de los CFDI
 *Esta clase contiene los metodos para generar los codigos QR a partir de
 *Reporte, se llena acorde la version de CFDI. 
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Julio 21, 2017 at 15:17
 */

@Name("generaQr")
@Scope(ScopeType.APPLICATION)
public class GenerarQr {

    public void generarQr() { // DMAP Comment : Dead Code Detected - The Following Method has no reference generarQr
    }

    /**
     * Funcion que Genera Codigo QR para CFDI 3.3 Retorna InputStream que sera
     * enviado al reporte para que cosntruya la imagen
     * 
     * @param toReporte
     * @return codigoQr
     * */
    public static InputStream generaCodigoQr33(ReporteGenericoDTO toReporte) { // DMAP Comment : Dead Code Detected - The Following Method has no reference generaCodigoQr33

        StringBuilder loSB;
        loSB = new StringBuilder(
                "https://verificacfdi.facturaelectronica.sat.gob.mx/default.aspx");
        loSB.append("&id=");
        loSB.append(toReporte.getPsFolioFiscal());
        loSB.append("&re=");
        loSB.append(toReporte.getPsRfc());
        loSB.append("&rr=");
        loSB.append(toReporte.getPsClienteRfc());
        loSB.append("&tt=");
        loSB.append(toReporte.getPsImporteTotal());
        loSB.append("&fe=");
        loSB.append(toReporte.getPsSelloDigitalEmisor().substring(
                toReporte.getPsSelloDigitalEmisor().length() - 8));

        ByteArrayOutputStream codigoQrStream = null;
        InputStream codigoQr = null;
        try {
            codigoQrStream = QRCode.from(loSB.toString()).withSize(300, 300)
                    .to(ImageType.PNG).stream();
            codigoQr = new ByteArrayInputStream(codigoQrStream.toByteArray());
        } catch (Exception e) {
            e.printStackTrace();
        }

        return codigoQr;

    }
}
