//
// Este archivo ha sido generado por Eclipse Implementation of JAXB v3.0.0 
// Visite https://eclipse-ee4j.github.io/jaxb-ri 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2025.10.18 a las 10:39:32 AM PET 
//


package com.example.funcion;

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
 *         &lt;element name="funciones" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="idfuncion" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *                   &lt;element name="idsala" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *                   &lt;element name="codsala" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="idpelicula" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *                   &lt;element name="nombrepelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="fechafuncion" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="horainicio" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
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
    "funciones"
})
@XmlRootElement(name = "getAllFuncionesResponse")
public class GetAllFuncionesResponse {

    protected List<GetAllFuncionesResponse.Funciones> funciones;

    /**
     * Gets the value of the funciones property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the funciones property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFunciones().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GetAllFuncionesResponse.Funciones }
     * 
     * 
     */
    public List<GetAllFuncionesResponse.Funciones> getFunciones() {
        if (funciones == null) {
            funciones = new ArrayList<GetAllFuncionesResponse.Funciones>();
        }
        return this.funciones;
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
     *         &lt;element name="idfuncion" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
     *         &lt;element name="idsala" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
     *         &lt;element name="codsala" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="idpelicula" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
     *         &lt;element name="nombrepelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="fechafuncion" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="horainicio" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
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
        "idfuncion",
        "idsala",
        "codsala",
        "idpelicula",
        "nombrepelicula",
        "fechafuncion",
        "horainicio"
    })
    public static class Funciones {

        protected int idfuncion;
        protected int idsala;
        @XmlElement(required = true)
        protected String codsala;
        protected int idpelicula;
        @XmlElement(required = true)
        protected String nombrepelicula;
        @XmlElement(required = true)
        protected String fechafuncion;
        @XmlElement(required = true)
        protected String horainicio;

        /**
         * Obtiene el valor de la propiedad idfuncion.
         * 
         */
        public int getIdfuncion() {
            return idfuncion;
        }

        /**
         * Define el valor de la propiedad idfuncion.
         * 
         */
        public void setIdfuncion(int value) {
            this.idfuncion = value;
        }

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
         * Obtiene el valor de la propiedad idpelicula.
         * 
         */
        public int getIdpelicula() {
            return idpelicula;
        }

        /**
         * Define el valor de la propiedad idpelicula.
         * 
         */
        public void setIdpelicula(int value) {
            this.idpelicula = value;
        }

        /**
         * Obtiene el valor de la propiedad nombrepelicula.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNombrepelicula() {
            return nombrepelicula;
        }

        /**
         * Define el valor de la propiedad nombrepelicula.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNombrepelicula(String value) {
            this.nombrepelicula = value;
        }

        /**
         * Obtiene el valor de la propiedad fechafuncion.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFechafuncion() {
            return fechafuncion;
        }

        /**
         * Define el valor de la propiedad fechafuncion.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFechafuncion(String value) {
            this.fechafuncion = value;
        }

        /**
         * Obtiene el valor de la propiedad horainicio.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHorainicio() {
            return horainicio;
        }

        /**
         * Define el valor de la propiedad horainicio.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHorainicio(String value) {
            this.horainicio = value;
        }

    }

}
