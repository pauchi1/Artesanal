package com.krakedev.artesanal.test;

import com.krakedev.artesanal.Maquina;

public class TestAtributos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Maquina rubia = new Maquina("586A591Q","pilsener", "cerveza rubia", 0.02, 10000);
		rubia.imprimir();
		
		rubia.setNombreCerveza("Golden ale");
		rubia.setDescripcion("Cerveza con aroma más intenso");
		rubia.imprimir();
	}

}
