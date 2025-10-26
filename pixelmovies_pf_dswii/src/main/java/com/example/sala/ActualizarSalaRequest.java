//
// Este archivo ha sido generado por Eclipse Implementation of JAXB v3.0.0 
// Visite https://eclipse-ee4j.github.io/jaxb-ri 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2025.10.18 a las 10:39:32 AM PET 
//


package com.example.sala;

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
 *         &lt;element name="idsala" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *         &lt;element name="codsala" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="capacidad" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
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
    "idsala",
    "codsala",
    "capacidad"
})
@XmlRootElement(name = "actualizarSalaRequest")
public class ActualizarSalaRequest {

    protected int idsala;
    @XmlElement(required = true)
    protected String codsala;
    protected int capacidad;

    /**
     * Obtiene el valor de la propiedad idsala.
     * 
     */
    public int getIdsala() {
        return idsala;
    }

    /**
     * Define el valor de la propiedad idsala.
     * 
     */
    public void setIdsala(int value) {
        this.idsala = value;
    }

    /**
     * Obtiene el valor de la propiedad codsala.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCodsala() {
        return codsala;
    }

    /**
     * Define el valor de la propiedad codsala.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCodsala(String value) {
        this.codsala = value;
    }

    /**
     * Obtiene el valor de la propiedad capacidad.
     * 
     */
    public int getCapacidad() {
        return capacidad;
    }

    /**
     * Define el valor de la propiedad capacidad.
     * 
     */
    public void setCapacidad(int value) {
        this.capacidad = value;
    }

}
