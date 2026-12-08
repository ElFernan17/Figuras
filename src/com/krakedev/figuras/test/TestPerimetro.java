package com.krakedev.figuras.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Rectangulo;

public class TestPerimetro {

	public static void main(String[] args) {
		
		
		Cuadrado c1 = new Cuadrado("cuadrado", "rojo", 3);
		
		Rectangulo r1 = new Rectangulo("rectangulo", "azul", 4, 6);
		
		System.out.println(c1.calcularPerimetro());
		
		System.out.println(r1.calcularPerimetro());

	}

}
