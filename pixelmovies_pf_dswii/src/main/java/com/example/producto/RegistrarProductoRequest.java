//
// Este archivo ha sido generado por Eclipse Implementation of JAXB v3.0.0 
// Visite https://eclipse-ee4j.github.io/jaxb-ri 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2025.10.18 a las 10:39:32 AM PET 
//


package com.example.producto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="nombreProducto" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="precioProducto" type="{http://www.w3.org/2001/XMLSchema}double"/&gt;
 *         &lt;element name="marcaProducto" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "nombreProducto",
    "precioProducto",
    "marcaProducto"
})
@XmlRootElement(name = "registrarProductoRequest")
public class RegistrarProductoRequest {

    @XmlElement(required = true)
    protected String nombreProducto;
    protected double precioProducto;
    @XmlElement(required = true)
    protected String marcaProducto;

    /**
     * Obtiene el valor de la propiedad nombreProducto.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNombreProducto() {
        return nombreProducto;
    }

    /**
     * Define el valor de la propiedad nombreProducto.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNombreProducto(String value) {
        this.nombreProducto = value;
    }

    /**
     * Obtiene el valor de la propiedad precioProducto.
     * 
     */
    public double getPrecioProducto() {
        return precioProducto;
    }

    /**
     * Define el valor de la propiedad precioProducto.
     * 
     */
    public void setPrecioProducto(double value) {
        this.precioProducto = value;
    }

    /**
     * Obtiene el valor de la propiedad marcaProducto.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMarcaProducto() {
        return marcaProducto;
    }

    /**
     * Define el valor de la propiedad marcaProducto.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMarcaProducto(String value) {
        this.marcaProducto = value;
    }

}
