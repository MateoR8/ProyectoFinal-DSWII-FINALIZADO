package com.example.soap;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.example.model.Producto;
import com.example.producto.ActualizarProductoRequest;
import com.example.producto.ActualizarProductoResponse;
import com.example.producto.EliminarProductoRequest;
import com.example.producto.EliminarProductoResponse;
import com.example.producto.GetAllProductosRequest;
import com.example.producto.GetAllProductosResponse;
import com.example.producto.GetProductoRequest;
import com.example.producto.GetProductoResponse;
import com.example.producto.RegistrarProductoRequest;
import com.example.producto.RegistrarProductoResponse;
import com.example.repository.ProductoRepository;

@Endpoint
public class ProductoEndpoint {

	private static final String NAMESPACE_URI = "http://example.com/producto";

	@Autowired
	private ProductoRepository productoRepository;

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "getProductoRequest")
	@ResponsePayload
	public GetProductoResponse obtenerProducto(@RequestPayload GetProductoRequest request) {
		Producto producto = productoRepository.findById(request.getIdProducto()).orElse(null);
		GetProductoResponse response = new GetProductoResponse();

		if (producto != null) {
			response.setNombreProducto(producto.getNombreProducto());
			response.setPrecioProducto(producto.getPrecioProducto());
			response.setMarcaProducto(producto.getMarcaProducto());
		} else {
			response.setNombreProducto("No encontrado");
			response.setPrecioProducto(0);
			response.setMarcaProducto("No encontrado");
		}

		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "registrarProductoRequest")
	@ResponsePayload
	public RegistrarProductoResponse registrarProducto(@RequestPayload RegistrarProductoRequest request) {
		Producto producto = new Producto();
		producto.setNombreProducto(request.getNombreProducto());
		producto.setPrecioProducto(request.getPrecioProducto());
		producto.setMarcaProducto(request.getMarcaProducto());
		productoRepository.save(producto);

		RegistrarProductoResponse response = new RegistrarProductoResponse();
		response.setMensaje("Producto registrado correctamente: " + producto.getNombreProducto());
		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "actualizarProductoRequest")
	@ResponsePayload
	public ActualizarProductoResponse actualizarProducto(@RequestPayload ActualizarProductoRequest request) {
		ActualizarProductoResponse response = new ActualizarProductoResponse();

		Optional<Producto> productoOpt = productoRepository.findById(request.getIdProducto());
		if (productoOpt.isPresent()) {
			Producto producto = productoOpt.get();
			producto.setNombreProducto(request.getNombreProducto());
			producto.setPrecioProducto(request.getPrecioProducto());
			producto.setMarcaProducto(request.getMarcaProducto());
			productoRepository.save(producto);
			response.setMensaje("Producto actualizado correctamente.");
		} else {
			response.setMensaje("Producto no encontrado.");
		}

		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "eliminarProductoRequest")
	@ResponsePayload
	public EliminarProductoResponse eliminarProducto(@RequestPayload EliminarProductoRequest request) {
		EliminarProductoResponse response = new EliminarProductoResponse();

		if (productoRepository.existsById(request.getIdProducto())) {
			productoRepository.deleteById(request.getIdProducto());
			response.setMensaje("Producto eliminado correctamente.");
		} else {
			response.setMensaje("Producto no encontrado.");
		}

		return response;
	}

	@PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAllProductosRequest")
	@ResponsePayload
	public GetAllProductosResponse listarProductos(@RequestPayload GetAllProductosRequest request) {
		GetAllProductosResponse response = new GetAllProductosResponse();

		List<Producto> lista = productoRepository.findAll();

		for (Producto p : lista) {
			GetAllProductosResponse.Productos productoXML = new GetAllProductosResponse.Productos();
			productoXML.setIdProducto(p.getIdProducto());
			productoXML.setNombreProducto(p.getNombreProducto());
			productoXML.setPrecioProducto(p.getPrecioProducto());
			productoXML.setMarcaProducto(p.getMarcaProducto());
			response.getProductos().add(productoXML);
		}

		return response;
	}

}