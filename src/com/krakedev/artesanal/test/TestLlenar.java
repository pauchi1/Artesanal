package com.krakedev.artesanal.test;

import com.krakedev.artesanal.Maquina;

public class TestLlenar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Maquina rubia = new Maquina("395Q481F","Pilsener", "Cerveza fría", 0.02, 8000);
		
		rubia.imprimir();
		
		rubia.llenarMaquina();
		
		rubia.imprimir();
		
		Maquina negra = new Maquina("394T041G","Club", "Cerveza buena", 0.03);
		
		negra.imprimir();
		
		negra.llenarMaquina();
		
		negra.imprimir();
	}

}
