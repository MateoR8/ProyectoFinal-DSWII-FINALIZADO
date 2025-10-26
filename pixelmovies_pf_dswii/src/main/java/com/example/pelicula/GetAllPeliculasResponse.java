//
// Este archivo ha sido generado por Eclipse Implementation of JAXB v3.0.0 
// Visite https://eclipse-ee4j.github.io/jaxb-ri 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2025.10.18 a las 10:39:32 AM PET 
//


package com.example.pelicula;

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
 *         &lt;element name="peliculas" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="idpelicula" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *                   &lt;element name="nombrepelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="directorpelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="generopelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="duracionpelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="idiomaPelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="clasificacionpelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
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
    "peliculas"
})
@XmlRootElement(name = "getAllPeliculasResponse")
public class GetAllPeliculasResponse {

    protected List<GetAllPeliculasResponse.Peliculas> peliculas;

    /**
     * Gets the value of the peliculas property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the peliculas property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPeliculas().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GetAllPeliculasResponse.Peliculas }
     * 
     * 
     */
    public List<GetAllPeliculasResponse.Peliculas> getPeliculas() {
        if (peliculas == null) {
            peliculas = new ArrayList<GetAllPeliculasResponse.Peliculas>();
        }
        return this.peliculas;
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
     *         &lt;element name="idpelicula" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
     *         &lt;element name="nombrepelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="directorpelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="generopelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="duracionpelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="idiomaPelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="clasificacionpelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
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
        "idpelicula",
        "nombrepelicula",
        "directorpelicula",
        "generopelicula",
        "duracionpelicula",
        "idiomaPelicula",
        "clasificacionpelicula"
    })
    public static class Peliculas {

        protected int idpelicula;
        @XmlElement(required = true)
        protected String nombrepelicula;
        @XmlElement(required = true)
        protected String directorpelicula;
        @XmlElement(required = true)
        protected String generopelicula;
        @XmlElement(required = true)
        protected String duracionpelicula;
        @XmlElement(required = true)
        protected String idiomaPelicula;
        @XmlElement(required = true)
        protected String clasificacionpelicula;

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
         * Obtiene el valor de la propiedad directorpelicula.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDirectorpelicula() {
            return directorpelicula;
        }

        /**
         * Define el valor de la propiedad directorpelicula.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDirectorpelicula(String value) {
            this.directorpelicula = value;
        }

        /**
         * Obtiene el valor de la propiedad generopelicula.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGeneropelicula() {
            return generopelicula;
        }

        /**
         * Define el valor de la propiedad generopelicula.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGeneropelicula(String value) {
            this.generopelicula = value;
        }

        /**
         * Obtiene el valor de la propiedad duracionpelicula.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDuracionpelicula() {
            return duracionpelicula;
        }

        /**
         * Define el valor de la propiedad duracionpelicula.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDuracionpelicula(String value) {
            this.duracionpelicula = value;
        }

        /**
         * Obtiene el valor de la propiedad idiomaPelicula.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIdiomaPelicula() {
            return idiomaPelicula;
        }

        /**
         * Define el valor de la propiedad idiomaPelicula.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIdiomaPelicula(String value) {
            this.idiomaPelicula = value;
        }

        /**
         * Obtiene el valor de la propiedad clasificacionpelicula.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getClasificacionpelicula() {
            return clasificacionpelicula;
        }

        /**
         * Define el valor de la propiedad clasificacionpelicula.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setClasificacionpelicula(String value) {
            this.clasificacionpelicula = value;
        }

    }

}
