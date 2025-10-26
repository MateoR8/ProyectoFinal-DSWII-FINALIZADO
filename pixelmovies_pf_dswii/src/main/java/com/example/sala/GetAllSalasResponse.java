//
// Este archivo ha sido generado por Eclipse Implementation of JAXB v3.0.0 
// Visite https://eclipse-ee4j.github.io/jaxb-ri 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2025.10.18 a las 10:39:32 AM PET 
//


package com.example.sala;

import java.util.ArrayList;
import java.util.List;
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
 *         &lt;element name="Salas" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="idsala" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *                   &lt;element name="codsala" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="capacidad" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *                 &lt;/sequence&gt;
 *               &lt;/restriction&gt;
 *             &lt;/complexContent&gt;
 *           &lt;/complexType&gt;
 *         &lt;/element&gt;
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
    "salas"
})
@XmlRootElement(name = "getAllSalasResponse")
public class GetAllSalasResponse {

    @XmlElement(name = "Salas")
    protected List<GetAllSalasResponse.Salas> salas;

    /**
     * Gets the value of the salas property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the salas property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSalas().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GetAllSalasResponse.Salas }
     * 
     * 
     */
    public List<GetAllSalasResponse.Salas> getSalas() {
        if (salas == null) {
            salas = new ArrayList<GetAllSalasResponse.Salas>();
        }
        return this.salas;
    }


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
    public static class Salas {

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

}
