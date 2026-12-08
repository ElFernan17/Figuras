package com.krakedev.figuras.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Rectangulo;

public class TestGraficar {

	public static void main(String[] args) {
		
		Graficador g1 = new Graficador();
		
		Figura f1 = new Figura("figura", "multicolor");
		
		Cuadrado c1 = new Cuadrado("cuadrado", "rojo", 3);
		
		Rectangulo r1 = new Rectangulo("rectangulo", "azul", 4, 6);

		
		
		g1.graficar(f1);
		g1.graficar(c1);
		g1.graficar(r1);
	}

}
