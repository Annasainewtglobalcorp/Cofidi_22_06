/*
 * Project: COFIDI
 * 
 * File: ReporteGenericoDTO.java
 * 
 * Created on: Marzo 12, 2015 at 16:17
 * 
 * Copyright (c) - ItWeb- 2015
 */
package mx.com.televisa.cofidi.dto;

import java.io.InputStream;
import java.util.List;

/*
 * Clase de transporte de datos utilizada para generar un reporte pdf que no
 * existe
 * 
 * @author ItWeb
 * 
 * @version 1.0.0
 * 
 * @date Marzo 13, 2015 at 16:40
 */
public class ReporteGenericoDTO {

    // Nombre de la empresa
    private String            psEncabezado;
    private String            psDireccion;
    private String            psRfc;
    private String            psLugarExpedicion;
    private String            psNumeroCertificadoDigital;
    private String            psClaveCliente;
    private String            psSerie;
    private String            psNumeroFatura;
    private String            psFechaEmision;
    private String            psFolio;
    private String            psFolioFiscal;
    private String            psClienteNombre;
    private String            psClienteRfc;
    private String            psClienteCalle;
    private String            psClienteNumeroExterior;
    private String            psClienteNumeroInterior;
    private String            psClienteColonia;
    private String            psClienteDelegacion;
    private String            psClienteCiudad;
    private String            psClienteEstado;
    private String            psClienteCodigoPostal;
    private String            psClienteMetodoPago;
    private String            psClienteNumeroCuentaPago;
    private String            psClienteRegimenFiscal;

    // Conceptos de la factura
    private List<ConceptoDTO> paConceptos;

    // Fin, estos pueden ser una lista
    private String            psImporteSubtotal;
    private String            psImporteIva;
    private String            psImporteTotal;

    private String            psCompaniaEquivalente;
    private String            psImporteTotalLetra;
    private String            psCadenaOriginalCertificado;
    private String            psSelloDigitalEmisor;
    private String            psSelloDigitalSat;

    // Datos timbrado
    private String            psCertificadoSat;
    // private String psFolioFiscal;
    private String            psFechaCertificadoCFDI;

    private String            psTasaImpuesto;
    private String            psDescripcionTipoComprobante;
    
    
    // Campos para la version 3.3 de CFDI's
    private String            psPath;
    private String            psReferenciaDeposito;
    private String            psTipoDocumento;
 // Detalles1
    private String            psClienteDireccion;
    private String            psTaxId;
    private String            psNumeroContrato;
    private String            psTipoComprobante;
    private String            psUsoCfdi;
    private String            psClienteFormaPago;
    private String            psClaveConfirmacion;
    private String            psVia;
    private String            psAtencion;
    private String            psCfdiRelacionado;
    private String            psAdvertiser;
    private String            psPorConductoDe;
    private String            psCuentaPredial;
    private String            psPedimentoAduanal;
    // Termina Detalles 1

    // pie de tabla
    private String            psVendedor;
    private String            psTipoDeCambio;
    private String            psObservaciones;
    private String            psIcia;

    //Codigo QR
    private InputStream psStreamCodigoQr;
    
    // Los getter y setter son autogenerados por la herramienta
    public String getPsEncabezado() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsEncabezado
        return psEncabezado;
    }

    public void setPsEncabezado(String psEncabezado) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsEncabezado
        this.psEncabezado = psEncabezado;
    }

    public String getPsDireccion() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsDireccion
        return psDireccion;
    }

    public void setPsDireccion(String psDireccion) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsDireccion
        this.psDireccion = psDireccion;
    }

    public String getPsRfc() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsRfc
        return psRfc;
    }

    public void setPsRfc(String psRfc) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsRfc
        this.psRfc = psRfc;
    }

    public String getPsLugarExpedicion() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsLugarExpedicion
        return psLugarExpedicion;
    }

    public void setPsLugarExpedicion(String psLugarExpedicion) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsLugarExpedicion
        this.psLugarExpedicion = psLugarExpedicion;
    }

    public String getPsNumeroCertificadoDigital() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsNumeroCertificadoDigital
        return psNumeroCertificadoDigital;
    }

    public void setPsNumeroCertificadoDigital(String psNumeroCertificadoDigital) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsNumeroCertificadoDigital
        this.psNumeroCertificadoDigital = psNumeroCertificadoDigital;
    }

    public String getPsClaveCliente() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClaveCliente
        return psClaveCliente;
    }

    public void setPsClaveCliente(String psClaveCliente) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClaveCliente
        this.psClaveCliente = psClaveCliente;
    }

    public String getPsSerie() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsSerie
        return psSerie;
    }

    public void setPsSerie(String psSerie) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsSerie
        this.psSerie = psSerie;
    }

    public String getPsNumeroFatura() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsNumeroFatura
        return psNumeroFatura;
    }

    public void setPsNumeroFatura(String psNumeroFatura) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsNumeroFatura
        this.psNumeroFatura = psNumeroFatura;
    }

    public String getPsFechaEmision() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsFechaEmision
        return psFechaEmision;
    }

    public void setPsFechaEmision(String psFechaEmision) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsFechaEmision
        this.psFechaEmision = psFechaEmision;
    }

    public String getPsFolio() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsFolio
        return psFolio;
    }

    public void setPsFolio(String psFolio) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsFolio
        this.psFolio = psFolio;
    }

    public String getPsFolioFiscal() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsFolioFiscal
        return psFolioFiscal;
    }

    public void setPsFolioFiscal(String psFolioFiscal) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsFolioFiscal
        this.psFolioFiscal = psFolioFiscal;
    }

    public String getPsClienteNombre() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteNombre
        return psClienteNombre;
    }

    public void setPsClienteNombre(String psClienteNombre) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteNombre
        this.psClienteNombre = psClienteNombre;
    }

    public String getPsClienteRfc() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteRfc
        return psClienteRfc;
    }

    public void setPsClienteRfc(String psClienteRfc) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteRfc
        this.psClienteRfc = psClienteRfc;
    }

    public String getPsClienteCalle() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteCalle
        return psClienteCalle;
    }

    public void setPsClienteCalle(String psClienteCalle) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteCalle
        this.psClienteCalle = psClienteCalle;
    }

    public String getPsClienteNumeroExterior() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteNumeroExterior
        return psClienteNumeroExterior;
    }

    public void setPsClienteNumeroExterior(String psClienteNumeroExterior) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteNumeroExterior
        this.psClienteNumeroExterior = psClienteNumeroExterior;
    }

    public String getPsClienteNumeroInterior() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteNumeroInterior
        return psClienteNumeroInterior;
    }

    public void setPsClienteNumeroInterior(String psClienteNumeroInterior) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteNumeroInterior
        this.psClienteNumeroInterior = psClienteNumeroInterior;
    }

    public String getPsClienteColonia() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteColonia
        return psClienteColonia;
    }

    public void setPsClienteColonia(String psClienteColonia) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteColonia
        this.psClienteColonia = psClienteColonia;
    }

    public String getPsClienteDelegacion() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteDelegacion
        return psClienteDelegacion;
    }

    public void setPsClienteDelegacion(String psClienteDelegacion) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteDelegacion
        this.psClienteDelegacion = psClienteDelegacion;
    }

    public String getPsClienteCiudad() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteCiudad
        return psClienteCiudad;
    }

    public void setPsClienteCiudad(String psClienteCiudad) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteCiudad
        this.psClienteCiudad = psClienteCiudad;
    }

    public String getPsClienteEstado() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteEstado
        return psClienteEstado;
    }

    public void setPsClienteEstado(String psClienteEstado) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteEstado
        this.psClienteEstado = psClienteEstado;
    }

    public String getPsClienteCodigoPostal() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteCodigoPostal
        return psClienteCodigoPostal;
    }

    public void setPsClienteCodigoPostal(String psClienteCodigoPostal) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteCodigoPostal
        this.psClienteCodigoPostal = psClienteCodigoPostal;
    }

    public String getPsClienteMetodoPago() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteMetodoPago
        return psClienteMetodoPago;
    }

    public void setPsClienteMetodoPago(String psClienteMetodoPago) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteMetodoPago
        this.psClienteMetodoPago = psClienteMetodoPago;
    }

    public String getPsClienteNumeroCuentaPago() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteNumeroCuentaPago
        return psClienteNumeroCuentaPago;
    }

    public void setPsClienteNumeroCuentaPago(String psClienteNumeroCuentaPago) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteNumeroCuentaPago
        this.psClienteNumeroCuentaPago = psClienteNumeroCuentaPago;
    }

    public String getPsClienteRegimenFiscal() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteRegimenFiscal
        return psClienteRegimenFiscal;
    }

    public void setPsClienteRegimenFiscal(String psClienteRegimenFiscal) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteRegimenFiscal
        this.psClienteRegimenFiscal = psClienteRegimenFiscal;
    }

    public List<ConceptoDTO> getPaConceptos() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPaConceptos
        return paConceptos;
    }

    public void setPaConceptos(List<ConceptoDTO> paConceptos) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPaConceptos
        this.paConceptos = paConceptos;
    }

    public String getPsImporteSubtotal() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsImporteSubtotal
        return psImporteSubtotal;
    }

    public void setPsImporteSubtotal(String psImporteSubtotal) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsImporteSubtotal
        this.psImporteSubtotal = psImporteSubtotal;
    }

    public String getPsImporteIva() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsImporteIva
        return psImporteIva;
    }

    public void setPsImporteIva(String psImporteIva) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsImporteIva
        this.psImporteIva = psImporteIva;
    }

    public String getPsImporteTotal() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsImporteTotal
        return psImporteTotal;
    }

    public void setPsImporteTotal(String psImporteTotal) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsImporteTotal
        this.psImporteTotal = psImporteTotal;
    }

    public String getPsCompaniaEquivalente() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsCompaniaEquivalente
        return psCompaniaEquivalente;
    }

    public void setPsCompaniaEquivalente(String psCompaniaEquivalente) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsCompaniaEquivalente
        this.psCompaniaEquivalente = psCompaniaEquivalente;
    }

    public String getPsImporteTotalLetra() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsImporteTotalLetra
        return psImporteTotalLetra;
    }

    public void setPsImporteTotalLetra(String psImporteTotalLetra) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsImporteTotalLetra
        this.psImporteTotalLetra = psImporteTotalLetra;
    }

    public String getPsCadenaOriginalCertificado() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsCadenaOriginalCertificado
        return psCadenaOriginalCertificado;
    }

    public void setPsCadenaOriginalCertificado( // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsCadenaOriginalCertificado
            String psCadenaOriginalCertificado) {
        this.psCadenaOriginalCertificado = psCadenaOriginalCertificado;
    }

    public String getPsSelloDigitalEmisor() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsSelloDigitalEmisor
        return psSelloDigitalEmisor;
    }

    public void setPsSelloDigitalEmisor(String psSelloDigitalEmisor) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsSelloDigitalEmisor
        this.psSelloDigitalEmisor = psSelloDigitalEmisor;
    }

    public String getPsSelloDigitalSat() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsSelloDigitalSat
        return psSelloDigitalSat;
    }

    public void setPsSelloDigitalSat(String psSelloDigitalSat) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsSelloDigitalSat
        this.psSelloDigitalSat = psSelloDigitalSat;
    }

    public String getPsCertificadoSat() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsCertificadoSat
        return psCertificadoSat;
    }

    public void setPsCertificadoSat(String psCertificadoSat) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsCertificadoSat
        this.psCertificadoSat = psCertificadoSat;
    }

    public String getPsFechaCertificadoCFDI() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsFechaCertificadoCFDI
        return psFechaCertificadoCFDI;
    }

    public void setPsFechaCertificadoCFDI(String psFechaCertificadoCFDI) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsFechaCertificadoCFDI
        this.psFechaCertificadoCFDI = psFechaCertificadoCFDI;
    }

    public String getPsTasaImpuesto() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsTasaImpuesto
        return psTasaImpuesto;
    }

    public void setPsTasaImpuesto(String psTasaImpuesto) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsTasaImpuesto
        this.psTasaImpuesto = psTasaImpuesto;
    }

    public String getPsDescripcionTipoComprobante() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsDescripcionTipoComprobante
        return psDescripcionTipoComprobante;
    }

    public void setPsDescripcionTipoComprobante( // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsDescripcionTipoComprobante
            String psDescripcionTipoComprobante) {
        this.psDescripcionTipoComprobante = psDescripcionTipoComprobante;
    }

    public String getPsPath() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsPath
        return psPath;
    }

    public void setPsPath(String psPath) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsPath
        this.psPath = psPath;
    }

    public String getPsReferenciaDeposito() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsReferenciaDeposito
        return psReferenciaDeposito;
    }

    public void setPsReferenciaDeposito(String psReferenciaDeposito) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsReferenciaDeposito
        this.psReferenciaDeposito = psReferenciaDeposito;
    }

    public String getPsTipoDocumento() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsTipoDocumento
        return psTipoDocumento;
    }

    public void setPsTipoDocumento(String psTipoDocumento) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsTipoDocumento
        this.psTipoDocumento = psTipoDocumento;
    }

    public String getPsClienteDireccion() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteDireccion
        return psClienteDireccion;
    }

    public void setPsClienteDireccion(String psClienteDireccion) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteDireccion
        this.psClienteDireccion = psClienteDireccion;
    }

    public String getPsTaxId() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsTaxId
        return psTaxId;
    }

    public void setPsTaxId(String psTaxId) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsTaxId
        this.psTaxId = psTaxId;
    }

    public String getPsNumeroContrato() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsNumeroContrato
        return psNumeroContrato;
    }

    public void setPsNumeroContrato(String psNumeroContrato) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsNumeroContrato
        this.psNumeroContrato = psNumeroContrato;
    }

    public String getPsTipoComprobante() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsTipoComprobante
        return psTipoComprobante;
    }

    public void setPsTipoComprobante(String psTipoComprobante) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsTipoComprobante
        this.psTipoComprobante = psTipoComprobante;
    }

    public String getPsUsoCfdi() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsUsoCfdi
        return psUsoCfdi;
    }

    public void setPsUsoCfdi(String psUsoCfdi) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsUsoCfdi
        this.psUsoCfdi = psUsoCfdi;
    }

    public String getPsClienteFormaPago() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClienteFormaPago
        return psClienteFormaPago;
    }

    public void setPsClienteFormaPago(String psClienteFormaPago) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClienteFormaPago
        this.psClienteFormaPago = psClienteFormaPago;
    }

    public String getPsClaveConfirmacion() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsClaveConfirmacion
        return psClaveConfirmacion;
    }

    public void setPsClaveConfirmacion(String psClaveConfirmacion) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsClaveConfirmacion
        this.psClaveConfirmacion = psClaveConfirmacion;
    }

    public String getPsVia() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsVia
        return psVia;
    }

    public void setPsVia(String psVia) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsVia
        this.psVia = psVia;
    }

    public String getPsAtencion() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsAtencion
        return psAtencion;
    }

    public void setPsAtencion(String psAtencion) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsAtencion
        this.psAtencion = psAtencion;
    }

    public String getPsCfdiRelacionado() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsCfdiRelacionado
        return psCfdiRelacionado;
    }

    public void setPsCfdiRelacionado(String psCfdiRelacionado) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsCfdiRelacionado
        this.psCfdiRelacionado = psCfdiRelacionado;
    }

    public String getPsAdvertiser() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsAdvertiser
        return psAdvertiser;
    }

    public void setPsAdvertiser(String psAdvertiser) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsAdvertiser
        this.psAdvertiser = psAdvertiser;
    }

    public String getPsPorConductoDe() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsPorConductoDe
        return psPorConductoDe;
    }

    public void setPsPorConductoDe(String psPorConductoDe) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsPorConductoDe
        this.psPorConductoDe = psPorConductoDe;
    }

    public String getPsCuentaPredial() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsCuentaPredial
        return psCuentaPredial;
    }

    public void setPsCuentaPredial(String psCuentaPredial) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsCuentaPredial
        this.psCuentaPredial = psCuentaPredial;
    }

    public String getPsPedimentoAduanal() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsPedimentoAduanal
        return psPedimentoAduanal;
    }

    public void setPsPedimentoAduanal(String psPedimentoAduanal) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsPedimentoAduanal
        this.psPedimentoAduanal = psPedimentoAduanal;
    }

    public String getPsVendedor() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsVendedor
        return psVendedor;
    }

    public void setPsVendedor(String psVendedor) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsVendedor
        this.psVendedor = psVendedor;
    }

    public String getPsTipoDeCambio() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsTipoDeCambio
        return psTipoDeCambio;
    }

    public void setPsTipoDeCambio(String psTipoDeCambio) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsTipoDeCambio
        this.psTipoDeCambio = psTipoDeCambio;
    }

    public String getPsObservaciones() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsObservaciones
        return psObservaciones;
    }

    public void setPsObservaciones(String psObservaciones) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsObservaciones
        this.psObservaciones = psObservaciones;
    }

    public String getPsIcia() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsIcia
        return psIcia;
    }

    public void setPsIcia(String psIcia) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsIcia
        this.psIcia = psIcia;
    }

	public InputStream getPsStreamCodigoQr() { // DMAP Comment : Dead Code Detected - The Following Method has no reference getPsStreamCodigoQr
		return psStreamCodigoQr;
	}

	public void setPsStreamCodigoQr(InputStream psStreamCodigoQr) { // DMAP Comment : Dead Code Detected - The Following Method has no reference setPsStreamCodigoQr
		this.psStreamCodigoQr = psStreamCodigoQr;
	}
    
    

}
