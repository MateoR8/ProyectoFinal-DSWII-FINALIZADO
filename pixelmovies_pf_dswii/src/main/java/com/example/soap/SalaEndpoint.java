package com.example.soap;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.example.model.Sala;
import com.example.repository.SalaRepository;
import com.example.sala.ActualizarSalaRequest;
import com.example.sala.ActualizarSalaResponse;
import com.example.sala.EliminarSalaRequest;
import com.example.sala.EliminarSalaResponse;
import com.example.sala.GetAllSalasRequest;
import com.example.sala.GetAllSalasResponse;
import com.example.sala.GetSalaRequest;
import com.example.sala.GetSalaResponse;
import com.example.sala.RegistrarSalaRequest;
import com.example.sala.RegistrarSalaResponse;

@Endpoint
public class SalaEndpoint {

	private static final String NAMESPACE_URI = "http://example.com/sala";

	@Autowired
	private SalaRepository salaRepository;

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "getSalaRequest")
	@ResponsePayload
	public GetSalaResponse obtenerSala(@RequestPayload GetSalaRequest request) {
		Sala sala = salaRepository.findById(request.getIdsala()).orElse(null);
		GetSalaResponse response = new GetSalaResponse();

		if (sala != null) {
			response.setCodsala(sala.getCodsala());
			response.setCapacidad(sala.getCapacidad());
		} else {
			response.setCodsala("No encontrado");
			response.setCapacidad(0);
		}

		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "registrarSalaRequest")
	@ResponsePayload
	public RegistrarSalaResponse registrarSala(@RequestPayload RegistrarSalaRequest request) {
		Sala sala = new Sala();
		sala.setCodsala(request.getCodsala());
		sala.setCapacidad(request.getCapacidad());
		salaRepository.save(sala);

		RegistrarSalaResponse response = new RegistrarSalaResponse();
		response.setMensaje("Sala registrada correctamente: " + sala.getCodsala());
		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "actualizarSalaRequest")
	@ResponsePayload
	public ActualizarSalaResponse actualizarSala(@RequestPayload ActualizarSalaRequest request) {
		ActualizarSalaResponse response = new ActualizarSalaResponse();

		Optional<Sala> salaOpt = salaRepository.findById(request.getIdsala());
		if (salaOpt.isPresent()) {
			Sala sala = salaOpt.get();
			sala.setCodsala(request.getCodsala());
			sala.setCapacidad(request.getCapacidad());
			salaRepository.save(sala);
			response.setMensaje("Sala actualizada correctamente.");
		} else {
			response.setMensaje("Sala no encontrada.");
		}

		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "eliminarSalaRequest")
	@ResponsePayload
	public EliminarSalaResponse eliminarSala(@RequestPayload EliminarSalaRequest request) {
		EliminarSalaResponse response = new EliminarSalaResponse();

		if (salaRepository.existsById(request.getIdsala())) {
			salaRepository.deleteById(request.getIdsala());
			response.setMensaje("Sala eliminada correctamente.");
		} else {
			response.setMensaje("Sala no encontrada.");
		}

		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAllSalasRequest")
	@ResponsePayload
	public GetAllSalasResponse listarSalas(@RequestPayload GetAllSalasRequest request) {
		GetAllSalasResponse response = new GetAllSalasResponse();

		List<Sala> lista = salaRepository.findAll();

		for (Sala s : lista) {
			GetAllSalasResponse.Salas salaXML = new GetAllSalasResponse.Salas();
			salaXML.setIdsala(s.getIdsala());
			salaXML.setCodsala(s.getCodsala());
			salaXML.setCapacidad(s.getCapacidad());
			response.getSalas().add(salaXML);
		}

		return response;
	}

}