package com.mx.Conputadoras.dominio;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;


@Entity //esta anotacion indica que la clase sera una entidad
//de persistencia, es decir que se va a guardad en la base de datos

//ANOTACION QUE SE ESPECIFICA EL NOMBRE QUE TENDRA EN LA TABLA EN LA DB
@Table (name = "COMPUTADORAS_DB") 
public class Computadoras {
	
	@Id //Define la pk
	private int id;
	//indica el nombre de la columna en la tabla en la db
	@Column(name = "MARCA")
	private String marca;
	@Column(name = "MODELO")
	private String modelo;
	@Column(name = "RAM")
	private int ram;
	@Column(name = "PRECIO")
	private double precio;
	
	
	public Computadoras(int id, String marca, String modelo, int ram, double precio) {
		super();
		this.id = id;
		this.marca = marca;
		this.modelo = modelo;
		this.ram = ram;
		this.precio = precio;
	}


	public Computadoras() {
		super();
	}


	@Override
	public String toString() {
		return "Computadoras [id=" + id + ", marca=" + marca + ", modelo=" + modelo + ", ram=" + ram + ", precio="
				+ precio + "]";
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getMarca() {
		return marca;
	}


	public void setMarca(String marca) {
		this.marca = marca;
	}


	public String getModelo() {
		return modelo;
	}


	public void setModelo(String modelo) {
		this.modelo = modelo;
	}


	public int getRam() {
		return ram;
	}


	public void setRam(int ram) {
		this.ram = ram;
	}


	public double getPrecio() {
		return precio;
	}


	public void setPrecio(double precio) {
		this.precio = precio;
	}

	
	
	
}
