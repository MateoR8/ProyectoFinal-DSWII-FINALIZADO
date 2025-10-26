package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.model.Admin;

public interface IAdminRepository extends JpaRepository<Admin, Integer>{
	
	Admin findByNombreUsuarioAndContrasenia(String nombreUsuario, String contrasenia);

}
