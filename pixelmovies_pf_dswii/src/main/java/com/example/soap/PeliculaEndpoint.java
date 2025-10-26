package com.example.soap;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.example.model.Pelicula;
import com.example.pelicula.ActualizarPeliculaRequest;
import com.example.pelicula.ActualizarPeliculaResponse;
import com.example.pelicula.EliminarPeliculaRequest;
import com.example.pelicula.EliminarPeliculaResponse;
import com.example.pelicula.GetAllPeliculasRequest;
import com.example.pelicula.GetAllPeliculasResponse;
import com.example.pelicula.GetPeliculaRequest;
import com.example.pelicula.GetPeliculaResponse;
import com.example.pelicula.RegistrarPeliculaRequest;
import com.example.pelicula.RegistrarPeliculaResponse;
import com.example.repository.PeliculaRepository;

@Endpoint
public class PeliculaEndpoint {
	
	private static final String NAMESPACE_URI = "http://example.com/pelicula";

	@Autowired
	private PeliculaRepository peliculaRepository;

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "getPeliculaRequest")
	@ResponsePayload
	public GetPeliculaResponse obtenerPelicula(@RequestPayload GetPeliculaRequest request) {
		Pelicula pelicula = peliculaRepository.findById(request.getIdpelicula()).orElse(null);
		GetPeliculaResponse response = new GetPeliculaResponse();

		if (pelicula != null) {
			response.setNombrepelicula(pelicula.getNombrepelicula());
			response.setDirectorpelicula(pelicula.getDirectorpelicula());
			response.setGeneropelicula(pelicula.getGeneropelicula());
			response.setDuracionpelicula(pelicula.getDuracionpelicula());
			response.setIdiomaPelicula(pelicula.getIdiomapelicula());
			response.setClasificacionpelicula(pelicula.getClasificacionpelicula());
		} else {
			response.setNombrepelicula("No encontrado");
			response.setDirectorpelicula("No encontrado");
			response.setGeneropelicula("No encontrado");
			response.setDuracionpelicula("No encontrado");
			response.setIdiomaPelicula("No encontrado");
			response.setClasificacionpelicula("No encontrado");
		}

		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "registrarPeliculaRequest")
	@ResponsePayload
	public RegistrarPeliculaResponse registrarPelicula(@RequestPayload RegistrarPeliculaRequest request) {
		Pelicula pelicula = new Pelicula();
		pelicula.setNombrepelicula(request.getNombrepelicula());
		pelicula.setDirectorpelicula(request.getDirectorpelicula());
		pelicula.setGeneropelicula(request.getGeneropelicula());
		pelicula.setDuracionpelicula(request.getDuracionpelicula());
		pelicula.setIdiomapelicula(request.getIdiomaPelicula());
		pelicula.setClasificacionpelicula(request.getClasificacionpelicula());
		peliculaRepository.save(pelicula);

		RegistrarPeliculaResponse response = new RegistrarPeliculaResponse();
		response.setMensaje("Película registrada correctamente: " + pelicula.getNombrepelicula());
		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "actualizarPeliculaRequest")
	@ResponsePayload
	public ActualizarPeliculaResponse actualizarPelicula(@RequestPayload ActualizarPeliculaRequest request) {
		ActualizarPeliculaResponse response = new ActualizarPeliculaResponse();

		Optional<Pelicula> peliculaOpt = peliculaRepository.findById(request.getIdpelicula());
		if (peliculaOpt.isPresent()) {
			Pelicula pelicula = peliculaOpt.get();
			pelicula.setNombrepelicula(request.getNombrepelicula());
			pelicula.setDirectorpelicula(request.getDirectorpelicula());
			pelicula.setGeneropelicula(request.getGeneropelicula());
			pelicula.setDuracionpelicula(request.getDuracionpelicula());
			pelicula.setIdiomapelicula(request.getIdiomaPelicula());
			pelicula.setClasificacionpelicula(request.getClasificacionpelicula());
			peliculaRepository.save(pelicula);
			response.setMensaje("Película actualizada correctamente.");
		} else {
			response.setMensaje("Película no encontrada.");
		}

		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "eliminarPeliculaRequest")
	@ResponsePayload
	public EliminarPeliculaResponse eliminarPelicula(@RequestPayload EliminarPeliculaRequest request) {
		EliminarPeliculaResponse response = new EliminarPeliculaResponse();

		if (peliculaRepository.existsById(request.getIdpelicula())) {
			peliculaRepository.deleteById(request.getIdpelicula());
			response.setMensaje("Película eliminada correctamente.");
		} else {
			response.setMensaje("Película no encontrada.");
		}

		return response;
	}
	
	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAllPeliculasRequest")
	@ResponsePayload
	public GetAllPeliculasResponse listarPeliculas(@RequestPayload GetAllPeliculasRequest request) {
	    GetAllPeliculasResponse response = new GetAllPeliculasResponse();

	    List<Pelicula> lista = peliculaRepository.findAll();

	    for (Pelicula p : lista) {
	        GetAllPeliculasResponse.Peliculas peliculaXML = new GetAllPeliculasResponse.Peliculas();
	        peliculaXML.setIdpelicula(p.getIdpelicula());
	        peliculaXML.setNombrepelicula(p.getNombrepelicula());
	        peliculaXML.setDirectorpelicula(p.getDirectorpelicula());
	        peliculaXML.setGeneropelicula(p.getGeneropelicula());
	        peliculaXML.setDuracionpelicula(p.getDuracionpelicula());
	        peliculaXML.setIdiomaPelicula(p.getIdiomapelicula());
	        peliculaXML.setClasificacionpelicula(p.getClasificacionpelicula());
	        response.getPeliculas().add(peliculaXML);
	    }

	    return response;
	}

}
