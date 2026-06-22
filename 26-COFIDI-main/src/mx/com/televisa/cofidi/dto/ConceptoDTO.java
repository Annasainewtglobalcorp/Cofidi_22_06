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
public class ConceptoDTO {

    private String psCantidad;
    private String psUnidad;
    private String psDescripcion;
    private String psPrecioUnitario;
    private String psImporte;
    private String psClave;

    // Para CFDI version 3.3
    private String psClaveProductoServicio;
    private String psClaveUnidad;
    private String psMaterial;
    private String psPedimento;

    // Los getter y setter son autogenerados por la herramienta
    public String getPsCantidad() {
        return psCantidad;
    }

    public void setPsCantidad(String psCantidad) {
        this.psCantidad = psCantidad;
    }

    public String getPsUnidad() {
        return psUnidad;
    }

    public void setPsUnidad(String psUnidad) {
        this.psUnidad = psUnidad;
    }

    public String getPsDescripcion() {
        return psDescripcion;
    }

    public void setPsDescripcion(String psDescripcion) {
        this.psDescripcion = psDescripcion;
    }

    public String getPsPrecioUnitario() {
        return psPrecioUnitario;
    }

    public void setPsPrecioUnitario(String psPrecioUnitario) {
        this.psPrecioUnitario = psPrecioUnitario;
    }

    public String getPsImporte() {
        return psImporte;
    }

    public void setPsImporte(String psImporte) {
        this.psImporte = psImporte;
    }

    public String getPsClaveProductoServicio() {
        return psClaveProductoServicio;
    }

    public void setPsClaveProductoServicio(String psClaveProductoServicio) {
        this.psClaveProductoServicio = psClaveProductoServicio;
    }

    public String getPsClaveUnidad() {
        return psClaveUnidad;
    }

    public void setPsClaveUnidad(String psClaveUnidad) {
        this.psClaveUnidad = psClaveUnidad;
    }

    public String getPsMaterial() {
        return psMaterial;
    }

    public void setPsMaterial(String psMaterial) {
        this.psMaterial = psMaterial;
    }

    public String getPsClave() {
        return psClave;
    }

    public void setPsClave(String psClave) {
        this.psClave = psClave;
    }

	public String getPsPedimento() {
		return psPedimento;
	}

	public void setPsPedimento(String psPedimento) {
		this.psPedimento = psPedimento;
	}
    

}
