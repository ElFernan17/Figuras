package com.krakedev.figuras.test;

import com.krakedev.figuras.Cuadrado;
//import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Triangulo;

public class TestFiguras {

	public static void main(String[] args) {


//		Figura f1 = new Figura("figura", "multicolor");
		
		Cuadrado c1 = new Cuadrado("cuadrado", "rojo", 3);
		
		Triangulo t1 = new Triangulo("triangulo", "verde");
		
//		System.out.println(f1);
		
		System.out.println(c1);
		
		System.out.println(t1);

	}

}
