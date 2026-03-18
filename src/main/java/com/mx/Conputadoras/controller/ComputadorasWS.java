package com.mx.Conputadoras.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Conputadoras.dominio.Computadoras;
import com.mx.Conputadoras.service.IComputadorasService;

@RestController
@RequestMapping(path = "/api/compu")
public class ComputadorasWS {

	@Autowired
	private IComputadorasService service;

	/* URL: protocolo://host:puerto/Path
	 * * Path: RequestMapping/endpoint
	 * * URL: protocolo://host:puerto/RequestMapping/endpoint
	 * * URL: http://localhost:8001/api/Compu/listar
	 */

	//Anotacion que indica el tipo de metodo http que lo consume y define el endpoint del
	// metodo controlador
	@GetMapping(value = "listar")
	public List<Computadoras> listar() {
	    return service.listar();
	
	
	}
	
	/* Serializacion: Java -> JSON
	 * Deserializacion: JSON -> Java
	 * * @RequestBody deserializa el cuerpo de la peticion (JSON) a un objeto Java
	 * Spring hace la serializacion de forma automatica.
	 */
	@PostMapping(value = "guardar")
	public Computadoras guardar(@RequestBody Computadoras compu) {
	    return service.guardar(compu);
	}

	@PutMapping(value = "editar")
	public Computadoras editar(@RequestBody Computadoras compu) {
	    return service.editar(compu);
	}

	@GetMapping(value = "buscar/{id}")
	//@PathVariable obtinen el calor directamente de la url en la peticon
	public Computadoras buscar(@PathVariable int id) {
	    return service.buscar(id);
	}

	@DeleteMapping(value = "eliminar/{id}")
	public void eliminar(@PathVariable int id) {
	    service.eliminar(id);
	}
	
}
