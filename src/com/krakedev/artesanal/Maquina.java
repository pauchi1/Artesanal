package com.krakedev.artesanal;

public class Maquina {

	private String nombreCerveza;
	private String descripcion;
	private String Codigo;
	private double precioPorMl;
	private double capacidadMaxima;
	private double cantidadActual;

	public Maquina(String Codigo, String nombreCerveza, String descripcion, double precioPorMl, double capacidadMaxima) {
		
		this.Codigo = Codigo;
		this.nombreCerveza = nombreCerveza;
		this.descripcion = descripcion;
		this.precioPorMl = precioPorMl;
		this.capacidadMaxima = capacidadMaxima;
		this.cantidadActual = 0;
		
	}
	
	public Maquina(String Codigo, String nombreCerveza, String descripcion, double precioPorMl) {
		
		this.Codigo = Codigo;
		this.nombreCerveza = nombreCerveza;
		this.descripcion = descripcion;
		this.precioPorMl = precioPorMl;
		this.capacidadMaxima = 10000;
		this.cantidadActual = 0;
		
	}
	
	public String getCodigo() {
		return Codigo;
	}
	public String getNombreCerveza() {
		return nombreCerveza;
	}

	public void setNombreCerveza(String nombreCerveza) {
		this.nombreCerveza = nombreCerveza;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public double getPrecioPorMl() {
		return precioPorMl;
	}

	public void setPrecioPorMl(double precioPorMl) {
		this.precioPorMl = precioPorMl;
	}

	public double getCapacidadMaxima() {
		return capacidadMaxima;
	}

	public double getCantidadActual() {
		return cantidadActual;
	}

	public void imprimir() {
		String mensaje;
		mensaje ="Código: "+ Codigo + " , Nombre cerveza; " + nombreCerveza + " , Descripción; " + descripcion + ", Precio por M1: "
				+ precioPorMl + ", Capacidad Máxima: " + capacidadMaxima + ", Cantidad Actual: " + cantidadActual;
		System.out.println(mensaje);
	}
	
	public void llenarMaquina() {
		this.cantidadActual = this.capacidadMaxima - 200;
		
	}
	
	public boolean recargarCerveza(double cantidad) {
		double limitePermitido = capacidadMaxima - 200;
		
		if(cantidadActual + cantidad <= limitePermitido) {
			
			cantidadActual = cantidadActual + cantidad;
			return true;
		} else {
			return false;
		}
	}
	
	public double servirCerveza(double cantidad) {
		if(cantidadActual >= cantidad) {
			cantidadActual = cantidadActual - cantidad;
			
			double valor = cantidad * precioPorMl;
			return valor;
		} else {
			return 0;
		}
	}
		
}
