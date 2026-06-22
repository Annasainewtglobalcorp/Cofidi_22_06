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
    public String getPsEncabezado() {
        return psEncabezado;
    }

    public void setPsEncabezado(String psEncabezado) {
        this.psEncabezado = psEncabezado;
    }

    public String getPsDireccion() {
        return psDireccion;
    }

    public void setPsDireccion(String psDireccion) {
        this.psDireccion = psDireccion;
    }

    public String getPsRfc() {
        return psRfc;
    }

    public void setPsRfc(String psRfc) {
        this.psRfc = psRfc;
    }

    public String getPsLugarExpedicion() {
        return psLugarExpedicion;
    }

    public void setPsLugarExpedicion(String psLugarExpedicion) {
        this.psLugarExpedicion = psLugarExpedicion;
    }

    public String getPsNumeroCertificadoDigital() {
        return psNumeroCertificadoDigital;
    }

    public void setPsNumeroCertificadoDigital(String psNumeroCertificadoDigital) {
        this.psNumeroCertificadoDigital = psNumeroCertificadoDigital;
    }

    public String getPsClaveCliente() {
        return psClaveCliente;
    }

    public void setPsClaveCliente(String psClaveCliente) {
        this.psClaveCliente = psClaveCliente;
    }

    public String getPsSerie() {
        return psSerie;
    }

    public void setPsSerie(String psSerie) {
        this.psSerie = psSerie;
    }

    public String getPsNumeroFatura() {
        return psNumeroFatura;
    }

    public void setPsNumeroFatura(String psNumeroFatura) {
        this.psNumeroFatura = psNumeroFatura;
    }

    public String getPsFechaEmision() {
        return psFechaEmision;
    }

    public void setPsFechaEmision(String psFechaEmision) {
        this.psFechaEmision = psFechaEmision;
    }

    public String getPsFolio() {
        return psFolio;
    }

    public void setPsFolio(String psFolio) {
        this.psFolio = psFolio;
    }

    public String getPsFolioFiscal() {
        return psFolioFiscal;
    }

    public void setPsFolioFiscal(String psFolioFiscal) {
        this.psFolioFiscal = psFolioFiscal;
    }

    public String getPsClienteNombre() {
        return psClienteNombre;
    }

    public void setPsClienteNombre(String psClienteNombre) {
        this.psClienteNombre = psClienteNombre;
    }

    public String getPsClienteRfc() {
        return psClienteRfc;
    }

    public void setPsClienteRfc(String psClienteRfc) {
        this.psClienteRfc = psClienteRfc;
    }

    public String getPsClienteCalle() {
        return psClienteCalle;
    }

    public void setPsClienteCalle(String psClienteCalle) {
        this.psClienteCalle = psClienteCalle;
    }

    public String getPsClienteNumeroExterior() {
        return psClienteNumeroExterior;
    }

    public void setPsClienteNumeroExterior(String psClienteNumeroExterior) {
        this.psClienteNumeroExterior = psClienteNumeroExterior;
    }

    public String getPsClienteNumeroInterior() {
        return psClienteNumeroInterior;
    }

    public void setPsClienteNumeroInterior(String psClienteNumeroInterior) {
        this.psClienteNumeroInterior = psClienteNumeroInterior;
    }

    public String getPsClienteColonia() {
        return psClienteColonia;
    }

    public void setPsClienteColonia(String psClienteColonia) {
        this.psClienteColonia = psClienteColonia;
    }

    public String getPsClienteDelegacion() {
        return psClienteDelegacion;
    }

    public void setPsClienteDelegacion(String psClienteDelegacion) {
        this.psClienteDelegacion = psClienteDelegacion;
    }

    public String getPsClienteCiudad() {
        return psClienteCiudad;
    }

    public void setPsClienteCiudad(String psClienteCiudad) {
        this.psClienteCiudad = psClienteCiudad;
    }

    public String getPsClienteEstado() {
        return psClienteEstado;
    }

    public void setPsClienteEstado(String psClienteEstado) {
        this.psClienteEstado = psClienteEstado;
    }

    public String getPsClienteCodigoPostal() {
        return psClienteCodigoPostal;
    }

    public void setPsClienteCodigoPostal(String psClienteCodigoPostal) {
        this.psClienteCodigoPostal = psClienteCodigoPostal;
    }

    public String getPsClienteMetodoPago() {
        return psClienteMetodoPago;
    }

    public void setPsClienteMetodoPago(String psClienteMetodoPago) {
        this.psClienteMetodoPago = psClienteMetodoPago;
    }

    public String getPsClienteNumeroCuentaPago() {
        return psClienteNumeroCuentaPago;
    }

    public void setPsClienteNumeroCuentaPago(String psClienteNumeroCuentaPago) {
        this.psClienteNumeroCuentaPago = psClienteNumeroCuentaPago;
    }

    public String getPsClienteRegimenFiscal() {
        return psClienteRegimenFiscal;
    }

    public void setPsClienteRegimenFiscal(String psClienteRegimenFiscal) {
        this.psClienteRegimenFiscal = psClienteRegimenFiscal;
    }

    public List<ConceptoDTO> getPaConceptos() {
        return paConceptos;
    }

    public void setPaConceptos(List<ConceptoDTO> paConceptos) {
        this.paConceptos = paConceptos;
    }

    public String getPsImporteSubtotal() {
        return psImporteSubtotal;
    }

    public void setPsImporteSubtotal(String psImporteSubtotal) {
        this.psImporteSubtotal = psImporteSubtotal;
    }

    public String getPsImporteIva() {
        return psImporteIva;
    }

    public void setPsImporteIva(String psImporteIva) {
        this.psImporteIva = psImporteIva;
    }

    public String getPsImporteTotal() {
        return psImporteTotal;
    }

    public void setPsImporteTotal(String psImporteTotal) {
        this.psImporteTotal = psImporteTotal;
    }

    public String getPsCompaniaEquivalente() {
        return psCompaniaEquivalente;
    }

    public void setPsCompaniaEquivalente(String psCompaniaEquivalente) {
        this.psCompaniaEquivalente = psCompaniaEquivalente;
    }

    public String getPsImporteTotalLetra() {
        return psImporteTotalLetra;
    }

    public void setPsImporteTotalLetra(String psImporteTotalLetra) {
        this.psImporteTotalLetra = psImporteTotalLetra;
    }

    public String getPsCadenaOriginalCertificado() {
        return psCadenaOriginalCertificado;
    }

    public void setPsCadenaOriginalCertificado(
            String psCadenaOriginalCertificado) {
        this.psCadenaOriginalCertificado = psCadenaOriginalCertificado;
    }

    public String getPsSelloDigitalEmisor() {
        return psSelloDigitalEmisor;
    }

    public void setPsSelloDigitalEmisor(String psSelloDigitalEmisor) {
        this.psSelloDigitalEmisor = psSelloDigitalEmisor;
    }

    public String getPsSelloDigitalSat() {
        return psSelloDigitalSat;
    }

    public void setPsSelloDigitalSat(String psSelloDigitalSat) {
        this.psSelloDigitalSat = psSelloDigitalSat;
    }

    public String getPsCertificadoSat() {
        return psCertificadoSat;
    }

    public void setPsCertificadoSat(String psCertificadoSat) {
        this.psCertificadoSat = psCertificadoSat;
    }

    public String getPsFechaCertificadoCFDI() {
        return psFechaCertificadoCFDI;
    }

    public void setPsFechaCertificadoCFDI(String psFechaCertificadoCFDI) {
        this.psFechaCertificadoCFDI = psFechaCertificadoCFDI;
    }

    public String getPsTasaImpuesto() {
        return psTasaImpuesto;
    }

    public void setPsTasaImpuesto(String psTasaImpuesto) {
        this.psTasaImpuesto = psTasaImpuesto;
    }

    public String getPsDescripcionTipoComprobante() {
        return psDescripcionTipoComprobante;
    }

    public void setPsDescripcionTipoComprobante(
            String psDescripcionTipoComprobante) {
        this.psDescripcionTipoComprobante = psDescripcionTipoComprobante;
    }

    public String getPsPath() {
        return psPath;
    }

    public void setPsPath(String psPath) {
        this.psPath = psPath;
    }

    public String getPsReferenciaDeposito() {
        return psReferenciaDeposito;
    }

    public void setPsReferenciaDeposito(String psReferenciaDeposito) {
        this.psReferenciaDeposito = psReferenciaDeposito;
    }

    public String getPsTipoDocumento() {
        return psTipoDocumento;
    }

    public void setPsTipoDocumento(String psTipoDocumento) {
        this.psTipoDocumento = psTipoDocumento;
    }

    public String getPsClienteDireccion() {
        return psClienteDireccion;
    }

    public void setPsClienteDireccion(String psClienteDireccion) {
        this.psClienteDireccion = psClienteDireccion;
    }

    public String getPsTaxId() {
        return psTaxId;
    }

    public void setPsTaxId(String psTaxId) {
        this.psTaxId = psTaxId;
    }

    public String getPsNumeroContrato() {
        return psNumeroContrato;
    }

    public void setPsNumeroContrato(String psNumeroContrato) {
        this.psNumeroContrato = psNumeroContrato;
    }

    public String getPsTipoComprobante() {
        return psTipoComprobante;
    }

    public void setPsTipoComprobante(String psTipoComprobante) {
        this.psTipoComprobante = psTipoComprobante;
    }

    public String getPsUsoCfdi() {
        return psUsoCfdi;
    }

    public void setPsUsoCfdi(String psUsoCfdi) {
        this.psUsoCfdi = psUsoCfdi;
    }

    public String getPsClienteFormaPago() {
        return psClienteFormaPago;
    }

    public void setPsClienteFormaPago(String psClienteFormaPago) {
        this.psClienteFormaPago = psClienteFormaPago;
    }

    public String getPsClaveConfirmacion() {
        return psClaveConfirmacion;
    }

    public void setPsClaveConfirmacion(String psClaveConfirmacion) {
        this.psClaveConfirmacion = psClaveConfirmacion;
    }

    public String getPsVia() {
        return psVia;
    }

    public void setPsVia(String psVia) {
        this.psVia = psVia;
    }

    public String getPsAtencion() {
        return psAtencion;
    }

    public void setPsAtencion(String psAtencion) {
        this.psAtencion = psAtencion;
    }

    public String getPsCfdiRelacionado() {
        return psCfdiRelacionado;
    }

    public void setPsCfdiRelacionado(String psCfdiRelacionado) {
        this.psCfdiRelacionado = psCfdiRelacionado;
    }

    public String getPsAdvertiser() {
        return psAdvertiser;
    }

    public void setPsAdvertiser(String psAdvertiser) {
        this.psAdvertiser = psAdvertiser;
    }

    public String getPsPorConductoDe() {
        return psPorConductoDe;
    }

    public void setPsPorConductoDe(String psPorConductoDe) {
        this.psPorConductoDe = psPorConductoDe;
    }

    public String getPsCuentaPredial() {
        return psCuentaPredial;
    }

    public void setPsCuentaPredial(String psCuentaPredial) {
        this.psCuentaPredial = psCuentaPredial;
    }

    public String getPsPedimentoAduanal() {
        return psPedimentoAduanal;
    }

    public void setPsPedimentoAduanal(String psPedimentoAduanal) {
        this.psPedimentoAduanal = psPedimentoAduanal;
    }

    public String getPsVendedor() {
        return psVendedor;
    }

    public void setPsVendedor(String psVendedor) {
        this.psVendedor = psVendedor;
    }

    public String getPsTipoDeCambio() {
        return psTipoDeCambio;
    }

    public void setPsTipoDeCambio(String psTipoDeCambio) {
        this.psTipoDeCambio = psTipoDeCambio;
    }

    public String getPsObservaciones() {
        return psObservaciones;
    }

    public void setPsObservaciones(String psObservaciones) {
        this.psObservaciones = psObservaciones;
    }

    public String getPsIcia() {
        return psIcia;
    }

    public void setPsIcia(String psIcia) {
        this.psIcia = psIcia;
    }

	public InputStream getPsStreamCodigoQr() {
		return psStreamCodigoQr;
	}

	public void setPsStreamCodigoQr(InputStream psStreamCodigoQr) {
		this.psStreamCodigoQr = psStreamCodigoQr;
	}
    
    

}
