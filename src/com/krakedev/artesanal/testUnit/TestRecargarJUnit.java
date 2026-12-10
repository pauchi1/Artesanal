package com.krakedev.artesanal.testUnit;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

import org.junit.jupiter.api.Test;

import com.krakedev.artesanal.Maquina;

public class TestRecargarJUnit {
	
	@Test
	public void testRecargaExitosa() {
		
		
		Maquina rubia = new Maquina("491L575G","Pilsener", "cerveza", 0.02, 8000);
		
		boolean resultado = rubia.recargarCerveza(7800);
		
		assertTrue(resultado);
		assertEquals(7800, rubia.getCantidadActual(), 0.0001);
		
	}
	
	@Test
	public void testRecargaFallidaPorDesborde() {
		
		
		Maquina negra = new Maquina("401L593Ñ","Club", "cerveza fria", 0.03, 8000);
		
		negra.recargarCerveza(7000);
		
		boolean resultado = negra.recargarCerveza(900);
		
		assertFalse(resultado);
		assertEquals(7000, negra.getCantidadActual(), 0.0001);
		
	}
	
}
