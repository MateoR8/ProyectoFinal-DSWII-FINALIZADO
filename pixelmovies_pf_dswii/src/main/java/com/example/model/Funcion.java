package com.example.model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "funciones")
public class Funcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idfuncion;
    private int idsala;
    private String codsala;
    private int idpelicula;
    private String nombrepelicula;
    private LocalDate fechafuncion;
    private LocalTime horainicio;
	public int getIdfuncion() {
		return idfuncion;
	}
	public void setIdfuncion(int idfuncion) {
		this.idfuncion = idfuncion;
	}
	public int getIdsala() {
		return idsala;
	}
	public void setIdsala(int idsala) {
		this.idsala = idsala;
	}
	public String getCodsala() {
		return codsala;
	}
	public void setCodsala(String codsala) {
		this.codsala = codsala;
	}
	public int getIdpelicula() {
		return idpelicula;
	}
	public void setIdpelicula(int idpelicula) {
		this.idpelicula = idpelicula;
	}
	public String getNombrepelicula() {
		return nombrepelicula;
	}
	public void setNombrepelicula(String nombrepelicula) {
		this.nombrepelicula = nombrepelicula;
	}
	public LocalDate getFechafuncion() {
		return fechafuncion;
	}
	public void setFechafuncion(LocalDate fechafuncion) {
		this.fechafuncion = fechafuncion;
	}
	public LocalTime getHorainicio() {
		return horainicio;
	}
	public void setHorainicio(LocalTime horainicio) {
		this.horainicio = horainicio;
	}

   
}
