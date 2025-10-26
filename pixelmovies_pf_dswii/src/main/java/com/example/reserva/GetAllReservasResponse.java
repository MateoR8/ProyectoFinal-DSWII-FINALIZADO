//
// Este archivo ha sido generado por Eclipse Implementation of JAXB v3.0.0 
// Visite https://eclipse-ee4j.github.io/jaxb-ri 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2025.10.18 a las 10:22:27 AM PET 
//


package com.example.reserva;

import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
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
 *         &lt;element name="reservas" maxOccurs="unbounded" minOccurs="0"&gt;
 *           &lt;complexType&gt;
 *             &lt;complexContent&gt;
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *                 &lt;sequence&gt;
 *                   &lt;element name="idreserva" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *                   &lt;element name="fechaReserva" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *                   &lt;element name="nombreCliente" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="apellidoPatCliente" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="apellidoMatCliente" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="correoCliente" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="fechaFuncion" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
 *                   &lt;element name="nombrePelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="generoPelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="clasifPelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="sala" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *                   &lt;element name="producto" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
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
    "reservas"
})
@XmlRootElement(name = "getAllReservasResponse")
public class GetAllReservasResponse {

    protected List<GetAllReservasResponse.Reservas> reservas;

    /**
     * Gets the value of the reservas property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the reservas property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getReservas().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GetAllReservasResponse.Reservas }
     * 
     * 
     */
    public List<GetAllReservasResponse.Reservas> getReservas() {
        if (reservas == null) {
            reservas = new ArrayList<GetAllReservasResponse.Reservas>();
        }
        return this.reservas;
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
     *         &lt;element name="idreserva" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
     *         &lt;element name="fechaReserva" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
     *         &lt;element name="nombreCliente" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="apellidoPatCliente" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="apellidoMatCliente" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="correoCliente" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="fechaFuncion" type="{http://www.w3.org/2001/XMLSchema}date"/&gt;
     *         &lt;element name="nombrePelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="generoPelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="clasifPelicula" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="sala" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
     *         &lt;element name="producto" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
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
        "idreserva",
        "fechaReserva",
        "nombreCliente",
        "apellidoPatCliente",
        "apellidoMatCliente",
        "correoCliente",
        "fechaFuncion",
        "nombrePelicula",
        "generoPelicula",
        "clasifPelicula",
        "sala",
        "producto"
    })
    public static class Reservas {

        protected int idreserva;
        @XmlElement(required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fechaReserva;
        @XmlElement(required = true)
        protected String nombreCliente;
        @XmlElement(required = true)
        protected String apellidoPatCliente;
        @XmlElement(required = true)
        protected String apellidoMatCliente;
        @XmlElement(required = true)
        protected String correoCliente;
        @XmlElement(required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar fechaFuncion;
        @XmlElement(required = true)
        protected String nombrePelicula;
        @XmlElement(required = true)
        protected String generoPelicula;
        @XmlElement(required = true)
        protected String clasifPelicula;
        @XmlElement(required = true)
        protected String sala;
        @XmlElement(required = true)
        protected String producto;

        /**
         * Obtiene el valor de la propiedad idreserva.
         * 
         */
        public int getIdreserva() {
            return idreserva;
        }

        /**
         * Define el valor de la propiedad idreserva.
         * 
         */
        public void setIdreserva(int value) {
            this.idreserva = value;
        }

        /**
         * Obtiene el valor de la propiedad fechaReserva.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFechaReserva() {
            return fechaReserva;
        }

        /**
         * Define el valor de la propiedad fechaReserva.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFechaReserva(XMLGregorianCalendar value) {
            this.fechaReserva = value;
        }

        /**
         * Obtiene el valor de la propiedad nombreCliente.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNombreCliente() {
            return nombreCliente;
        }

        /**
         * Define el valor de la propiedad nombreCliente.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNombreCliente(String value) {
            this.nombreCliente = value;
        }

        /**
         * Obtiene el valor de la propiedad apellidoPatCliente.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getApellidoPatCliente() {
            return apellidoPatCliente;
        }

        /**
         * Define el valor de la propiedad apellidoPatCliente.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setApellidoPatCliente(String value) {
            this.apellidoPatCliente = value;
        }

        /**
         * Obtiene el valor de la propiedad apellidoMatCliente.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getApellidoMatCliente() {
            return apellidoMatCliente;
        }

        /**
         * Define el valor de la propiedad apellidoMatCliente.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setApellidoMatCliente(String value) {
            this.apellidoMatCliente = value;
        }

        /**
         * Obtiene el valor de la propiedad correoCliente.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCorreoCliente() {
            return correoCliente;
        }

        /**
         * Define el valor de la propiedad correoCliente.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCorreoCliente(String value) {
            this.correoCliente = value;
        }

        /**
         * Obtiene el valor de la propiedad fechaFuncion.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFechaFuncion() {
            return fechaFuncion;
        }

        /**
         * Define el valor de la propiedad fechaFuncion.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFechaFuncion(XMLGregorianCalendar value) {
            this.fechaFuncion = value;
        }

        /**
         * Obtiene el valor de la propiedad nombrePelicula.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNombrePelicula() {
            return nombrePelicula;
        }

        /**
         * Define el valor de la propiedad nombrePelicula.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNombrePelicula(String value) {
            this.nombrePelicula = value;
        }

        /**
         * Obtiene el valor de la propiedad generoPelicula.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGeneroPelicula() {
            return generoPelicula;
        }

        /**
         * Define el valor de la propiedad generoPelicula.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGeneroPelicula(String value) {
            this.generoPelicula = value;
        }

        /**
         * Obtiene el valor de la propiedad clasifPelicula.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getClasifPelicula() {
            return clasifPelicula;
        }

        /**
         * Define el valor de la propiedad clasifPelicula.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setClasifPelicula(String value) {
            this.clasifPelicula = value;
        }

        /**
         * Obtiene el valor de la propiedad sala.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSala() {
            return sala;
        }

        /**
         * Define el valor de la propiedad sala.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSala(String value) {
            this.sala = value;
        }

        /**
         * Obtiene el valor de la propiedad producto.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getProducto() {
            return producto;
        }

        /**
         * Define el valor de la propiedad producto.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setProducto(String value) {
            this.producto = value;
        }

    }

}
