package com.krakedev.artesanal.testUnit;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.artesanal.Cliente;
import com.krakedev.artesanal.Negocio;

public class TestAsignarCodigoCliente {

	@Test
	public void asignarCodigo() {
		
		Negocio barDeMoe = new Negocio();
		
		Cliente mario = new Cliente("Mario", "4918355123");
		Cliente Andres = new Cliente("Andres", "545354324276");
		
		barDeMoe.asignarCodigoCliente(mario);
		barDeMoe.asignarCodigoCliente(Andres);
		
		assertEquals(100, mario.getCodigo());
		assertEquals(101, Andres.getCodigo());
	}
}
