package com.example.soap;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.example.funcion.ActualizarFuncionRequest;
import com.example.funcion.ActualizarFuncionResponse;
import com.example.funcion.EliminarFuncionRequest;
import com.example.funcion.EliminarFuncionResponse;
import com.example.funcion.GetAllFuncionesRequest;
import com.example.funcion.GetAllFuncionesResponse;
import com.example.funcion.GetFuncionRequest;
import com.example.funcion.GetFuncionResponse;
import com.example.funcion.RegistrarFuncionRequest;
import com.example.funcion.RegistrarFuncionResponse;
import com.example.model.Funcion;
import com.example.repository.FuncionRepository;

@Endpoint
public class FuncionEndpoint {

	private static final String NAMESPACE_URI = "http://example.com/funcion";

	@Autowired
	private FuncionRepository funcionRepository;

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "getFuncionRequest")
	@ResponsePayload
	public GetFuncionResponse obtenerFuncion(@RequestPayload GetFuncionRequest request) {
		GetFuncionResponse response = new GetFuncionResponse();

		Optional<Funcion> funcionOpt = funcionRepository.findById(request.getIdfuncion());

		if (funcionOpt.isPresent()) {
			Funcion funcion = funcionOpt.get();
			response.setIdsala(funcion.getIdsala());
			response.setCodsala(funcion.getCodsala());
			response.setIdpelicula(funcion.getIdpelicula());
			response.setNombrepelicula(funcion.getNombrepelicula());
			response.setFechafuncion(funcion.getFechafuncion().toString());
			response.setHorainicio(funcion.getHorainicio().toString());
		} else {
			response.setNombrepelicula("No encontrado");
		}

		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "registrarFuncionRequest")
	@ResponsePayload
	public RegistrarFuncionResponse registrarFuncion(@RequestPayload RegistrarFuncionRequest request) {
		Funcion funcion = new Funcion();
		funcion.setIdsala(request.getIdsala());
		funcion.setCodsala(request.getCodsala());
		funcion.setIdpelicula(request.getIdpelicula());
		funcion.setNombrepelicula(request.getNombrepelicula());
		funcion.setFechafuncion(LocalDate.parse(request.getFechafuncion()));
		funcion.setHorainicio(LocalTime.parse(request.getHorainicio()));

		funcionRepository.save(funcion);

		RegistrarFuncionResponse response = new RegistrarFuncionResponse();
		response.setMensaje("Función registrada correctamente: " + funcion.getNombrepelicula());
		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "actualizarFuncionRequest")
	@ResponsePayload
	public ActualizarFuncionResponse actualizarFuncion(@RequestPayload ActualizarFuncionRequest request) {
		ActualizarFuncionResponse response = new ActualizarFuncionResponse();

		Optional<Funcion> funcionOpt = funcionRepository.findById(request.getIdfuncion());

		if (funcionOpt.isPresent()) {
			Funcion funcion = funcionOpt.get();
			funcion.setIdsala(request.getIdsala());
			funcion.setCodsala(request.getCodsala());
			funcion.setIdpelicula(request.getIdpelicula());
			funcion.setNombrepelicula(request.getNombrepelicula());
			funcion.setFechafuncion(LocalDate.parse(request.getFechafuncion()));
			funcion.setHorainicio(LocalTime.parse(request.getHorainicio()));

			funcionRepository.save(funcion);
			response.setMensaje("Función actualizada correctamente.");
		} else {
			response.setMensaje("Función no encontrada.");
		}

		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "eliminarFuncionRequest")
	@ResponsePayload
	public EliminarFuncionResponse eliminarFuncion(@RequestPayload EliminarFuncionRequest request) {
		EliminarFuncionResponse response = new EliminarFuncionResponse();

		if (funcionRepository.existsById(request.getIdfuncion())) {
			funcionRepository.deleteById(request.getIdfuncion());
			response.setMensaje("Función eliminada correctamente.");
		} else {
			response.setMensaje("Función no encontrada.");
		}

		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAllFuncionesRequest")
	@ResponsePayload
	public GetAllFuncionesResponse listarFunciones(@RequestPayload GetAllFuncionesRequest request) {
		GetAllFuncionesResponse response = new GetAllFuncionesResponse();

		List<Funcion> lista = funcionRepository.findAll();

		for (Funcion f : lista) {
			GetAllFuncionesResponse.Funciones funcionXML = new GetAllFuncionesResponse.Funciones();
			funcionXML.setIdfuncion(f.getIdfuncion());
			funcionXML.setIdsala(f.getIdsala());
			funcionXML.setCodsala(f.getCodsala());
			funcionXML.setIdpelicula(f.getIdpelicula());
			funcionXML.setNombrepelicula(f.getNombrepelicula());
			funcionXML.setFechafuncion(f.getFechafuncion().toString());
			funcionXML.setHorainicio(f.getHorainicio().toString());

			response.getFunciones().add(funcionXML);
		}

		return response;
	}
}
