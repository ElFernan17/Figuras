package com.krakedev.figuras;

public abstract class Figura {

	private String nombre;
	private String color;

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Figura(String nombre, String color) {

		this.nombre = nombre;
		this.color = color;

	}

	@Override
	public String toString() {

		String imprimir = ("Nombre: " + nombre + " Color: " + color);

		return imprimir;
	}

	public abstract int calcularPerimetro();
	

	public abstract double calcularArea();
	
}
