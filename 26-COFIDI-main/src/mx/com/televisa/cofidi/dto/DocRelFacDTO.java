/*
 * Project: COFIDI
 * 
 * File: ConceptoDTO.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.dto;

/*
 * Clase de transeporte de datos para generar el reporte generico de facturas
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
public class DocRelFacDTO {

    private String psIdFactura;
    private String psDocumentoNombre;
    private String psDocumentoPk;

    public String getPsIdFactura() {
        return psIdFactura;
    }

    public void setPsIdFactura(String psIdFactura) {
        this.psIdFactura = psIdFactura;
    }

    public String getPsDocumentoNombre() {
        return psDocumentoNombre;
    }

    public void setPsDocumentoNombre(String psDocumentoNombre) {
        this.psDocumentoNombre = psDocumentoNombre;
    }

    public String getPsDocumentoPk() {
        return psDocumentoPk;
    }

    public void setPsDocumentoPk(String psDocumentoPk) {
        this.psDocumentoPk = psDocumentoPk;
    }

    // Los getter y setter son autogenerados por la herramienta

}
