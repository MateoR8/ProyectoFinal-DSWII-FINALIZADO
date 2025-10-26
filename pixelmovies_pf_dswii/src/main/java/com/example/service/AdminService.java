package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Admin;
import com.example.repository.IAdminRepository;

@Service
public class AdminService {

	@Autowired
	private IAdminRepository repo;
	
	public Admin obtenerAdmin(String nombreUsuario, String contrasenia) {
		return repo.findByNombreUsuarioAndContrasenia(nombreUsuario, contrasenia);
	}
	
	public Admin agregarAdmin(Admin admin) {
		return repo.save(admin);
	}
}