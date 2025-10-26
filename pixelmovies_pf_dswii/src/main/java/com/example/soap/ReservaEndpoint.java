package com.example.soap;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.example.model.Reserva;
import com.example.repository.ReservaRepository;
import com.example.reserva.ActualizarReservaRequest;
import com.example.reserva.ActualizarReservaResponse;
import com.example.reserva.EliminarReservaRequest;
import com.example.reserva.EliminarReservaResponse;
import com.example.reserva.ListarReservasRequest;
import com.example.reserva.ListarReservasResponse;
import com.example.reserva.RegistrarReservaRequest;
import com.example.reserva.RegistrarReservaResponse;
import com.example.reserva.ReservaInfo;

@Endpoint
public class ReservaEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/reserva";

    @Autowired
    private ReservaRepository reservaRepository;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d/M/yyyy");

    
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "registrarReservaRequest")
    @ResponsePayload
    public RegistrarReservaResponse registrarReserva(@RequestPayload RegistrarReservaRequest request) {

        Reserva reserva = new Reserva();
        reserva.setFechaReserva(LocalDate.parse(request.getFechaReserva(), formatter));
        reserva.setNombreCliente(request.getNombreCliente());
        reserva.setApellidoPatCliente(request.getApellidoPatCliente());
        reserva.setApellidoMatCliente(request.getApellidoMatCliente());
        reserva.setCorreoCliente(request.getCorreoCliente());
        reserva.setFechaFuncion(LocalDate.parse(request.getFechaFuncion(), formatter));
        reserva.setNombrePelicula(request.getNombrePelicula());
        reserva.setGeneroPelicula(request.getGeneroPelicula());
        reserva.setClasifPelicula(request.getClasifPelicula());
        reserva.setSala(request.getSala());
        reserva.setProducto(request.getProducto());

        reservaRepository.save(reserva);

        RegistrarReservaResponse response = new RegistrarReservaResponse();
        response.setMensaje("Reserva registrada correctamente");
        response.setNombreCliente(reserva.getNombreCliente());
        response.setNombrePelicula(reserva.getNombrePelicula());
        response.setFechaReserva(reserva.getFechaReserva().format(formatter));
        response.setFechaFuncion(reserva.getFechaFuncion().format(formatter));

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "listarReservasRequest")
    @ResponsePayload
    public ListarReservasResponse listarReservas(@RequestPayload ListarReservasRequest request) {
        ListarReservasResponse response = new ListarReservasResponse();
        List<Reserva> lista = reservaRepository.findAll();

        for (Reserva r : lista) {
            ReservaInfo info = new ReservaInfo();
            info.setIdReserva(r.getIdreserva());
            info.setNombreCliente(r.getNombreCliente());
            info.setApellidoPatCliente(r.getApellidoPatCliente());
            info.setApellidoMatCliente(r.getApellidoMatCliente());
            info.setCorreoCliente(r.getCorreoCliente());
            info.setFechaReserva(r.getFechaReserva().format(formatter));
            info.setFechaFuncion(r.getFechaFuncion().format(formatter));
            info.setNombrePelicula(r.getNombrePelicula());
            info.setGeneroPelicula(r.getGeneroPelicula());
            info.setClasifPelicula(r.getClasifPelicula());
            info.setSala(r.getSala());
            info.setProducto(r.getProducto());

            response.getReservas().add(info);
        }

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "actualizarReservaRequest")
    @ResponsePayload
    public ActualizarReservaResponse actualizarReserva(@RequestPayload ActualizarReservaRequest request) {
        ActualizarReservaResponse response = new ActualizarReservaResponse();

        Reserva reserva = reservaRepository.findById(request.getIdReserva()).orElse(null);

        if (reserva != null) {
            reserva.setNombreCliente(request.getNombreCliente());
            reserva.setApellidoPatCliente(request.getApellidoPatCliente());
            reserva.setApellidoMatCliente(request.getApellidoMatCliente());
            reserva.setCorreoCliente(request.getCorreoCliente());
            reserva.setFechaReserva(LocalDate.parse(request.getFechaReserva(), formatter));
            reserva.setFechaFuncion(LocalDate.parse(request.getFechaFuncion(), formatter));
            reserva.setNombrePelicula(request.getNombrePelicula());
            reserva.setGeneroPelicula(request.getGeneroPelicula());
            reserva.setClasifPelicula(request.getClasifPelicula());
            reserva.setSala(request.getSala());
            reserva.setProducto(request.getProducto());

            reservaRepository.save(reserva);

            response.setMensaje("Reserva actualizada correctamente");
        } else {
            response.setMensaje("Reserva no encontrada");
        }

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "eliminarReservaRequest")
    @ResponsePayload
    public EliminarReservaResponse eliminarReserva(@RequestPayload EliminarReservaRequest request) {
        EliminarReservaResponse response = new EliminarReservaResponse();

        if (reservaRepository.existsById(request.getIdReserva())) {
            reservaRepository.deleteById(request.getIdReserva());
            response.setMensaje("Reserva eliminada correctamente");
        } else {
            response.setMensaje("No se encontró la reserva");
        }

        return response;
    }
}
