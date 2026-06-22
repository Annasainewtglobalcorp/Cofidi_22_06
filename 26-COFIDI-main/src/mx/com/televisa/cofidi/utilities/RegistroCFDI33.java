package mx.com.televisa.cofidi.utilities;

import javax.persistence.EntityManager;

import mx.com.televisa.cofidi.cfdi33.Comprobante;
import mx.com.televisa.cofidi.cfdi33.Comprobante.CfdiRelacionados;
import mx.com.televisa.cofidi.cfdi33.Comprobante.CfdiRelacionados.CfdiRelacionado;
import mx.com.televisa.cofidi.cfdi33.Comprobante.Complemento;
import mx.com.televisa.cofidi.cfdi33.Comprobante.Conceptos.Concepto;
import mx.com.televisa.cofidi.cfdi33.Comprobante.Conceptos.Concepto.Impuestos.Retenciones.Retencion;
import mx.com.televisa.cofidi.cfdi33.Comprobante.Impuestos.Traslados.Traslado;
import mx.com.televisa.cofidi.entity.XxcofidiCfdiConceptoTab;
import mx.com.televisa.cofidi.entity.XxcofidiCfdiEmisorRecepTab;
import mx.com.televisa.cofidi.entity.XxcofidiCfdiImpuestoConTab;
import mx.com.televisa.cofidi.entity.XxcofidiCfdiPagoTab;
import mx.com.televisa.cofidi.entity.XxcofidiCfdiRelacionadoTab;
import mx.com.televisa.cofidi.entity.XxcofidiFacturaTab;

import org.apache.log4j.Logger;
import org.apache.xerces.dom.ElementNSImpl;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class RegistroCFDI33 {

    private static final Logger poLOGGER = Logger
            .getLogger(RegistroCFDI33.class);

    private EntityManager poEntityManager;
    private XxcofidiFacturaTab poFactura;
    private Comprobante poCfdi33;

    public RegistroCFDI33(EntityManager toEntityManager,
            XxcofidiFacturaTab toFactura,
            mx.com.televisa.cofidi.cfdi33.Comprobante toCfdi33) {
        poEntityManager = toEntityManager;
        poFactura = toFactura;
        poCfdi33 = toCfdi33;
    }

    /**
     * Meotodo que genera la relacion de los documentos relacionados para los
     * CFDI's version 3.3
     * 
     */
    public void registrarCFDI33() { // DMAP Comment : Dead Code Detected - The Following Method has no reference registrarCFDI33

        String lsTipoComprobante = poCfdi33.getTipoDeComprobante().value();

        poLOGGER.info("lsTipoComprobante: " + lsTipoComprobante);

        // Para los CFDI's relacionados a la factura
        guardarCFDIRelacionadoCFDI33();

        // Para Emisor
        guardarEmisorCFDI33();

        // Para Receptor
        guardarReceptorCFDI33();

        // Conceptos
        guardarConceptosCFDI33();

        // Impuestos CFDI 3.3
        guardarImpuestosCFDI33();

        // Complemento cfdi 3.3
        guardarComplementosCFDI33();

        // Adenda cfdi 3.3
        // No se tiene informacion de este nodo
        // poCfdi33.getAddenda()

    }

    /**
     * Registra los CFDI relaciondados de una factura version 3.3
     * 
     */
    private void guardarCFDIRelacionadoCFDI33() {

        XxcofidiCfdiRelacionadoTab loCfdiRel;
        CfdiRelacionados loCFDI33Rel = poCfdi33.getCfdiRelacionados();
        if (loCFDI33Rel != null) {
            for (CfdiRelacionado loCfdiRelacionado : loCFDI33Rel
                    .getCfdiRelacionado()) {
                loCfdiRel = new XxcofidiCfdiRelacionadoTab();
                loCfdiRel.setXxcofidiFacturaTab(poFactura);
                loCfdiRel.setTipoComprobante(poCfdi33.getTipoDeComprobante()
                        .value());
                loCfdiRel.setTipoRelacion(loCFDI33Rel.getTipoRelacion());
                loCfdiRel.setUuid(loCfdiRelacionado.getUUID());

                poEntityManager.persist(loCfdiRel);
                poEntityManager.flush();
            }
        }
    }
    
    /**
     * Registra el Emisor del CFDI version 3.3
     * 
     */
    private void guardarEmisorCFDI33() {

        XxcofidiCfdiEmisorRecepTab loEmisor;
        loEmisor = new XxcofidiCfdiEmisorRecepTab();
        loEmisor.setXxcofidiFacturaTab(poFactura);
        loEmisor.setEmisor(true);

        loEmisor.setRfc(poCfdi33.getEmisor().getRfc());
        loEmisor.setNombre(poCfdi33.getEmisor().getNombre());
        loEmisor.setRegimenFiscal(poCfdi33.getEmisor().getRegimenFiscal());
        // loEmisor.setNumRegIdTrib(poCfdi33.getEmisor().getnu);
        // loEmisor.setUsoCfdi(poCfdi33.getEmisor().getuso);

        poEntityManager.persist(loEmisor);
        poEntityManager.flush();
    }

    /**
     * Registra el Receptor del CFDI version 3.3
     * 
     */
    private void guardarReceptorCFDI33() {

        XxcofidiCfdiEmisorRecepTab loReceptor;
        loReceptor = new XxcofidiCfdiEmisorRecepTab();
        loReceptor.setXxcofidiFacturaTab(poFactura);
        loReceptor.setEmisor(false);

        loReceptor.setRfc(poCfdi33.getReceptor().getRfc());
        loReceptor.setNombre(poCfdi33.getReceptor().getNombre());
        if (poCfdi33.getReceptor().getResidenciaFiscal() != null) {
            loReceptor.setResidenciaFiscal(poCfdi33.getReceptor()
                    .getResidenciaFiscal().value());
        }
        loReceptor.setNumRegIdTrib(poCfdi33.getReceptor().getNumRegIdTrib());
        loReceptor.setUsoCfdi(poCfdi33.getReceptor().getUsoCFDI().value());

        poEntityManager.persist(loReceptor);
        poEntityManager.flush();
    }

    

    /**
     * Guarda los impuestos del CFDI version 3.3
     * 
     * @param toCfdi33
     */
    private void guardarImpuestosCFDI33() {
        XxcofidiCfdiImpuestoConTab loImpuesto = null;

        if (poCfdi33.getImpuestos() == null) {
            return;
        }

        // Para retenciones
        if (poCfdi33.getImpuestos().getRetenciones() != null) {
            for (mx.com.televisa.cofidi.cfdi33.Comprobante.Impuestos.Retenciones.Retencion loRetencion : poCfdi33
                    .getImpuestos().getRetenciones().getRetencion()) {
                loImpuesto = new XxcofidiCfdiImpuestoConTab(poFactura);
                // False para retenciones
                loImpuesto.setTraslado(false);
                loImpuesto.setImpuesto(loRetencion.getImpuesto());
                loImpuesto.setImporte(loRetencion.getImporte().toString());
            }
        }
        // Para Traslados
        if (poCfdi33.getImpuestos().getTraslados() != null) {
            for (Traslado loTraslado : poCfdi33.getImpuestos().getTraslados()
                    .getTraslado()) {
                loImpuesto = new XxcofidiCfdiImpuestoConTab(poFactura);
                // True para traslados
                loImpuesto.setTraslado(true);
                loImpuesto.setImpuesto(loTraslado.getImpuesto());
                loImpuesto.setImporte(loTraslado.getImporte().toString());
                loImpuesto.setTasaOCuota(loTraslado.getTasaOCuota().toString());
                loImpuesto.setTipoFactor(loTraslado.getTipoFactor().toString());
            }
        }
    }

    /**
     * Guarda todos los conceptos relacionados al CFDI version 3.3
     */
    private void guardarConceptosCFDI33() {
        for (Concepto loConcepto : poCfdi33.getConceptos().getConcepto()) {
            // Validar y guardar conceptos uno a uno
            guardarConcepto(loConcepto);
        }
    }

    /**
     * Guarda la relacion de conceptos para la version CFDI version 3.3
     * 
     * @param toConceptoCFDI33
     */
    private void guardarConcepto(Concepto toConceptoCFDI33) {

        XxcofidiCfdiConceptoTab loConceptoCofidi = new XxcofidiCfdiConceptoTab();
        loConceptoCofidi.setXxcofidiFacturaTab(poFactura);
        
        loConceptoCofidi.setClaveProdServ(toConceptoCFDI33.getClaveProdServ());
        loConceptoCofidi.setNoIdentificacion(toConceptoCFDI33
                .getNoIdentificacion());
        loConceptoCofidi.setCantidad(toConceptoCFDI33.getCantidad().toString());
        loConceptoCofidi.setClaveUnidad(toConceptoCFDI33.getClaveUnidad());
        loConceptoCofidi.setUnidad(toConceptoCFDI33.getUnidad());
        loConceptoCofidi.setDescripcion(toConceptoCFDI33.getDescripcion());
        loConceptoCofidi.setValorUnitario(toConceptoCFDI33.getValorUnitario()
                .toString());
        loConceptoCofidi.setImporte(toConceptoCFDI33.getImporte().toString());
        loConceptoCofidi.setDescuento(Utils.getValorNoNull(
                toConceptoCFDI33.getDescuento()).toString());

        // Primero se registra el concepto, como registro principal
        poEntityManager.persist(loConceptoCofidi);
        poEntityManager.flush();


//        if (toConceptoCFDI33.getImporte().doubleValue() == 0.0d
//                && toConceptoCFDI33.getValorUnitario().doubleValue() == 0.0d) {
//            // Si el importe y el valor unitario son cero, entonces es
//            // un complemento de pago
//            XxcofidiCfdiRelacionadoTab loCfdiRel = new XxcofidiCfdiRelacionadoTab();
//            loCfdiRel.setXxcofidiFacturaTab(poFactura);
//            // El numero de factura viene por cada pago
//            // loCfdiRel.setUuid(toCfdiRelacionado.getUUID());
//            loCfdiRel
//                    .setTipoComprobante(TipoComprobanteConst.lsCOMPROBANTE_PAGO);
//
//            poEntityManager.persist(loCfdiRel);
//            poEntityManager.flush();
//
//        }

        // No se solicito este nodo
//        ComplementoConcepto loComplementoConcepto;
//        loComplementoConcepto = toConceptoCFDI33.getComplementoConcepto();
//        if (loComplementoConcepto != null) {
//            // no viene informacion de este nodo
//            // guardarComplementoConcepto(poEntityManager, loCfdiRel,
//            // loComplementoConcepto.getAny());
//        }

        // Para el registro de los Impuestos del concepto
        XxcofidiCfdiImpuestoConTab loImpuestoConcepto = null;
        if (toConceptoCFDI33.getImpuestos() != null) {
            // Para retenciones
            if (toConceptoCFDI33.getImpuestos().getRetenciones() != null) {
                for (Retencion loRetencion : toConceptoCFDI33.getImpuestos()
                        .getRetenciones().getRetencion()) {
                    loImpuestoConcepto = new XxcofidiCfdiImpuestoConTab(poFactura);
                    // False para retenciones
                    loImpuestoConcepto.setTraslado(false);
                    loImpuestoConcepto.setImpuesto(loRetencion.getImpuesto());
                    loImpuestoConcepto.setImporte(loRetencion.getImporte()
                            .toString());
                    loImpuestoConcepto
                            .setBase(loRetencion.getBase().toString());
                    
                    poEntityManager.persist(loImpuestoConcepto);
                    poEntityManager.flush();

                }
            }
            // Para Traslados
            if (toConceptoCFDI33.getImpuestos().getTraslados() != null) {
                for (mx.com.televisa.cofidi.cfdi33.Comprobante.Conceptos.
                        Concepto.Impuestos.Traslados.Traslado 
                        loTraslado : toConceptoCFDI33.getImpuestos().
                        getTraslados().getTraslado()) {
                    loImpuestoConcepto = new XxcofidiCfdiImpuestoConTab(poFactura);
                    // True para traslados
                    loImpuestoConcepto.setTraslado(true);
                    loImpuestoConcepto.setImpuesto(loTraslado.getImpuesto());
                    loImpuestoConcepto.setImporte(Utils.getValorNoNull(
                            loTraslado.getImporte()).toString());
                    loImpuestoConcepto.setTasaOCuota(Utils.getValorNoNull(
                            loTraslado.getTasaOCuota()).toString());
                    loImpuestoConcepto.setTipoFactor(loTraslado.getTipoFactor()
                            .value());
                    loImpuestoConcepto.setBase(loTraslado.getBase().toString());
                    
                    poEntityManager.persist(loImpuestoConcepto);
                    poEntityManager.flush();
                }
            }
        }// fin Impuestos

        // Para la Concepto.InformacionAduanera, No se solicito este nodo
//        if (toConcepto.getInformacionAduanera() != null) {
//            // Informacion aduanera del concepto
//            for (InformacionAduanera loInformacionAduanera : toConcepto
//                    .getInformacionAduanera()) {
//                loInformacionAduanera.getNumeroPedimento();
//            }
//        }

        // Para el nodo llamado cfdi:Parte, no se solicito este nodo
//        if (toConcepto.getParte() != null) {
//            for (Parte loParte : toConcepto.getParte()) {
//                loParte.getClaveProdServ();
//                loParte.getCantidad();
//                loParte.getUnidad();
//                loParte.getNoIdentificacion();
//                loParte.getDescripcion();
//                loParte.getValorUnitario();
//                loParte.getImporte();
//
//                if (loParte.getInformacionAduanera() != null) {
//                    // Para Concepto.Parte.InformacionAduanera
//                    for (mx.com.televisa.cofidi.cfdi33.Comprobante.Conceptos.Concepto.Parte.InformacionAduanera loInformacionAduaneraParte : loParte
//                            .getInformacionAduanera()) {
//                        loInformacionAduaneraParte.getNumeroPedimento();
//                    }
//                }
//            }
//        } // fin cfdi:Parte
    }

    /**
     * Guardar el complemento del CFDI version 3.3
     */
    private void guardarComplementosCFDI33() {
        // Validar e iterar la lista
        if (poCfdi33.getComplemento() != null) {
            for (Complemento loCompl : poCfdi33.getComplemento()) {
                guardarComplementoCFDI33(loCompl);
            }
        }
    }

    /**
     * Realiza el guardado del complemento CFDI version 3.3
     */
    private void guardarComplementoCFDI33(Complemento toComplemento) {
        
        // Realizar la busqueda por nodo tipo Any
        for (Object loObjPago10Pagos : toComplemento.getAny()) {

            if (loObjPago10Pagos instanceof ElementNSImpl) {
                ElementNSImpl loElemento = (ElementNSImpl) loObjPago10Pagos;
                poLOGGER.info("Elemento hijo: " + loElemento.getLength());

                if (loElemento.getLength() == 0) {
                    // Si no tiene elementos hijo, No se hace nada
                    return;
                }
                // Nivel1 = <cfdi:Complemento><pago10:Pagos 
                NodeList loNodoNivel1 = loElemento.getChildNodes();

                for (int x = 0; x < loNodoNivel1.getLength(); x++) {

                    // Nivel2 = <cfdi:Complemento><pago10:Pagos><pago10:x
                    NodeList loNodoNivel2 = loNodoNivel1.item(x).getChildNodes();
                    for (int y = 0; y < loNodoNivel2.getLength(); y++) {
                        Node loNodoPago10 = loNodoNivel2.item(y);
                        poLOGGER.info("getNodeName(): "+ loNodoPago10.getNodeName());
                        poLOGGER.info("getTextContent(): "+ loNodoPago10.getTextContent());

                        NamedNodeMap loAttrNodoPago10 = loNodoPago10
                                .getAttributes();

                        if (loNodoPago10.getNodeName().contains(
                                "DoctoRelacionado")) {
                            // Registrar los documentos relacionados
                            guardarComplementoCFDI33DocRel(loAttrNodoPago10);
                        } 
                        // Solo se solicitaron los documentos relacionados
//                        else if (loNodoPago10.getNodeName().contains(
//                                "Impuestos")) {
//                            // Registrar los impuestos
//                            guardarComplementoCFDI33Impuestos(loAttrNodoPago10);
//                        }
                    }
                }
            }
        }
    }

    /**
     * Guarda un documento relacionado que se encuentra dentro del complemento
     * del CFDI version 3.3
     * 
     * @param toAttrNodoPago10
     */
    private void guardarComplementoCFDI33DocRel(NamedNodeMap toAttrNodoPago10) {

        XxcofidiCfdiPagoTab loCfdiPagoDocRel = new XxcofidiCfdiPagoTab();
        loCfdiPagoDocRel.setXxcofidiFacturaTab(poFactura);

        for (int i = 0; i < toAttrNodoPago10.getLength(); i++) {
            Node loNodoDocRel = toAttrNodoPago10.item(i);
            poLOGGER.info("loNodoDocRel: " + loNodoDocRel.getNodeName());
            poLOGGER.info("loNodoDocRel: " + loNodoDocRel.getTextContent());
            if (loNodoDocRel.getNodeName().contains("IdDocumento")) {
                // UUID de la factura que se esta pagando
                loCfdiPagoDocRel.setUuid(loNodoDocRel.getTextContent());
            } else if (loNodoDocRel.getNodeName().contains("ImpPagado")) {
                loCfdiPagoDocRel.setImportePagado(loNodoDocRel.getTextContent());
            } else if (loNodoDocRel.getNodeName().contains("ImpSaldoAnt")) {
                loCfdiPagoDocRel
                        .setImporteSaldoAnt(loNodoDocRel.getTextContent());
            } else if (loNodoDocRel.getNodeName().contains("ImpSaldoInsoluto")) {
                loCfdiPagoDocRel.setImporteSaldoInsoluto(loNodoDocRel
                        .getTextContent());
            } else if (loNodoDocRel.getNodeName().contains("MetodoDePagoDR")) {
                loCfdiPagoDocRel.setMetodoPagoDr(loNodoDocRel.getTextContent());
            } else if (loNodoDocRel.getNodeName().contains("MonedaDR")) {
                loCfdiPagoDocRel.setMonedaDr(loNodoDocRel.getTextContent());
            } else if (loNodoDocRel.getNodeName().contains("NumParcialidad")) {
                loCfdiPagoDocRel.setNumParcialidad(loNodoDocRel.getTextContent());
            } else if (loNodoDocRel.getNodeName().contains("TipoCambioDR")) {
                loCfdiPagoDocRel.setTipoCambioDr(loNodoDocRel.getTextContent());
            }
        }

        // Una vez setteadas las propiedades, se realiza la insercion a la BD
        poEntityManager.persist(loCfdiPagoDocRel);
        poEntityManager.flush();
    }

    /**
     * No se solicito esta nodo por ahora Guarda los Impuestos del nivel
     * complemento: <cfdi:Complemento><pago10:Pagos><pago10:Impuestos>
     * 
     * @param toAttrNodoPago10
     */
    public void guardarComplementoCFDI33Impuestos(NamedNodeMap toAttrNodoPago10) { // DMAP Comment : Dead Code Detected - The Following Method has no reference guardarComplementoCFDI33Impuestos

        // toAttrNodoPago10, se recibe al nivel:
        // <cfdi:Complemento><pago10:Pagos><pago10:Impuestos>

        XxcofidiCfdiPagoTab loCfdiPago = new XxcofidiCfdiPagoTab();
        loCfdiPago.setXxcofidiFacturaTab(poFactura);
        
        for (int i = 0; i < toAttrNodoPago10.getLength(); i++) {
            Node loNodoImpuestos = toAttrNodoPago10.item(i);
            poLOGGER.info("NodoImpuestos, Nombre: " + loNodoImpuestos.getNodeName());
            poLOGGER.info("NodoImpuestos, Valor: " + loNodoImpuestos.getTextContent());

            if (loNodoImpuestos.getNodeName().contains("Retenciones")) {
                // Nivel3 = <cfdi:Complemento><pago10:Pagos><pago10:Impuestos>
                // <pago10:Retenciones><pago10:Retencion>
                
                // Se busca el nodo Retencion
                Node loNodoRetencion = toAttrNodoPago10.item(0);
                if (loNodoRetencion != null) {
                    poLOGGER.info("loNodoRetencion, Nombre: " + loNodoRetencion.getNodeName());
                    poLOGGER.info("loNodoRetencion, Valor: " + loNodoRetencion.getTextContent());
                    NodeList laHijosNodoRetencion = loNodoRetencion.getChildNodes();
                    for (int r = 0; r < laHijosNodoRetencion.getLength(); r++) {
                        Node loHijoNodoRetencion = laHijosNodoRetencion.item(r);
                        poLOGGER.info("loHijoNodoRetencion, Nombre: " + loHijoNodoRetencion.getNodeName());
                        poLOGGER.info("loHijoNodoRetencion, Valor: " + loHijoNodoRetencion.getTextContent());
                        if (loHijoNodoRetencion.getNodeName().contains("Impuesto")) {
                            loCfdiPago.setImportePagado(loHijoNodoRetencion
                                    .getTextContent());
                        } else if (loHijoNodoRetencion.getNodeName().contains("Importe")) {
                            loCfdiPago.setImporteSaldoAnt(loHijoNodoRetencion
                                    .getTextContent());
                        }
                    }
                }
            } else   {
//                validar en este else los Traslados
            }
        }

        // Una vez setteadas las propiedades, se realiza la insercion a la BD
        poEntityManager.persist(loCfdiPago);
        poEntityManager.flush();
    }
}
