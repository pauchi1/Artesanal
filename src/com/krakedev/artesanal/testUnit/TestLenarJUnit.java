package com.krakedev.artesanal.testUnit;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.artesanal.Maquina;

public class TestLenarJUnit {

	@Test
	public void testLlenarMaquina() {

		Maquina rubia = new Maquina("491F914Kk","Pilsener", "cerveza", 0.02, 8000);

		rubia.llenarMaquina();

		assertEquals(7800, rubia.getCantidadActual(), 0.0001);
	}
}
