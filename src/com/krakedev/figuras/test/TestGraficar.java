package com.krakedev.figuras.test;

import com.krakedev.figuras.Cuadrado;
//import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Hexagono;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.TrianguloRectangulo;

public class TestGraficar {

	public static void main(String[] args) {
		
		Graficador g1 = new Graficador();
		
		TrianguloRectangulo tr1 = new TrianguloRectangulo("triangulo rectangulo", "amarillo", 8, 6, 10);
		
//		Figura f1 = new Figura("figura", "multicolor");
		
		Cuadrado c1 = new Cuadrado("cuadrado", "rojo", 3);
		
		Rectangulo r1 = new Rectangulo("rectangulo", "azul", 4, 6);
		
		Hexagono h1 = new Hexagono("hexagono", "morado", 4);

		
		
//		g1.graficar(f1);
		g1.graficar(c1);
		g1.graficar(r1);
		g1.graficar(tr1);
		g1.graficar(h1);
		
		
		
	}

}
