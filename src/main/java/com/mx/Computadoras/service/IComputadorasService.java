package com.mx.Computadoras.service;

import java.util.List;

import com.mx.Computadoras.dominio.Computadoras;

public interface IComputadorasService {

	public Computadoras guardar(Computadoras compu);
	
	public Computadoras editar(Computadoras compu);
	
	public Computadoras buscar(int id);
	
	public void eliminar(int id);
	
	public List<Computadoras>listar();
	
}
