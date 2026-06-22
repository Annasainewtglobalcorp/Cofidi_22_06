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
    public String getPsCantidad() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsCantidad
        return psCantidad;
    }

    public void setPsCantidad(String psCantidad) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsCantidad
        this.psCantidad = psCantidad;
    }

    public String getPsUnidad() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsUnidad
        return psUnidad;
    }

    public void setPsUnidad(String psUnidad) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsUnidad
        this.psUnidad = psUnidad;
    }

    public String getPsDescripcion() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsDescripcion
        return psDescripcion;
    }

    public void setPsDescripcion(String psDescripcion) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsDescripcion
        this.psDescripcion = psDescripcion;
    }

    public String getPsPrecioUnitario() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsPrecioUnitario
        return psPrecioUnitario;
    }

    public void setPsPrecioUnitario(String psPrecioUnitario) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsPrecioUnitario
        this.psPrecioUnitario = psPrecioUnitario;
    }

    public String getPsImporte() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsImporte
        return psImporte;
    }

    public void setPsImporte(String psImporte) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsImporte
        this.psImporte = psImporte;
    }

    public String getPsClaveProductoServicio() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClaveProductoServicio
        return psClaveProductoServicio;
    }

    public void setPsClaveProductoServicio(String psClaveProductoServicio) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClaveProductoServicio
        this.psClaveProductoServicio = psClaveProductoServicio;
    }

    public String getPsClaveUnidad() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClaveUnidad
        return psClaveUnidad;
    }

    public void setPsClaveUnidad(String psClaveUnidad) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClaveUnidad
        this.psClaveUnidad = psClaveUnidad;
    }

    public String getPsMaterial() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsMaterial
        return psMaterial;
    }

    public void setPsMaterial(String psMaterial) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsMaterial
        this.psMaterial = psMaterial;
    }

    public String getPsClave() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClave
        return psClave;
    }

    public void setPsClave(String psClave) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClave
        this.psClave = psClave;
    }

	public String getPsPedimento() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsPedimento
		return psPedimento;
	}

	public void setPsPedimento(String psPedimento) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsPedimento
		this.psPedimento = psPedimento;
	}
    

}
