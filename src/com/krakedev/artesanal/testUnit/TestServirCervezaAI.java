package com.krakedev.artesanal.testUnit;

import com.krakedev.artesanal.Maquina;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
public class TestServirCervezaAI {

    // Tolerancia para comparar valores double
    private static final double DELTA = 0.0001;

    @Test
    public void testServirCervezaConstructorCompleto() {

        // Valida el servicio correcto utilizando el constructor de cuatro parámetros.
        Maquina maquina = new Maquina("419O310A","Pilsener", "Cerveza rubia", 0.05, 5000);

        maquina.recargarCerveza(1000);

        double resultado = maquina.servirCerveza(200);

        // Valida el valor que debe pagar el cliente.
        assertEquals(10.0, resultado, DELTA);

        // Valida que se descuente la cantidad servida.
        assertEquals(800.0, maquina.getCantidadActual(), DELTA);
    }

    @Test
    public void testServirCervezaConstructorSimple() {

        // Valida el servicio correcto utilizando el constructor de tres parámetros.
        Maquina maquina = new Maquina("540P593G","Club", "Cerveza clara", 0.10);

        maquina.recargarCerveza(1000);

        double resultado = maquina.servirCerveza(300);

        // Valida el valor a pagar.
        assertEquals(30.0, resultado, DELTA);

        // Valida que la cantidad actual se haya reducido correctamente.
        assertEquals(700.0, maquina.getCantidadActual(), DELTA);
    }

    @Test
    public void testServirTodaLaCervezaDisponible() {

        // Valida que se pueda servir exactamente toda la cerveza disponible.
        Maquina maquina = new Maquina("419O310A","Pilsener", "Cerveza rubia", 0.05, 5000);

        maquina.recargarCerveza(500);

        double resultado = maquina.servirCerveza(500);

        // Valida el valor a pagar.
        assertEquals(25.0, resultado, DELTA);

        // Valida que no quede cerveza disponible.
        assertEquals(0.0, maquina.getCantidadActual(), DELTA);
    }

    @Test
    public void testServirMasCervezaDeLaDisponible() {

        // Valida que no se sirva cerveza cuando la cantidad solicitada
        // supera la cantidad disponible.
        Maquina maquina = new Maquina("540P593G","Club", "Cerveza clara", 0.10, 5000);

        maquina.recargarCerveza(200);

        double resultado = maquina.servirCerveza(300);

        // Valida que el método retorne cero.
        assertEquals(0.0, resultado, DELTA);

        // Valida que la cantidad actual no se modifique.
        assertEquals(200.0, maquina.getCantidadActual(), DELTA);
    }

    @Test
    public void testServirSinCervezaDisponible() {

        // Valida que la máquina no pueda servir cerveza cuando está vacía.
        Maquina maquina = new Maquina("419O310A","Pilsener", "Cerveza rubia", 0.05, 5000);

        double resultado = maquina.servirCerveza(100);

        // Valida que no exista ningún valor por pagar.
        assertEquals(0.0, resultado, DELTA);

        // Valida que la cantidad actual continúe en cero.
        assertEquals(0.0, maquina.getCantidadActual(), DELTA);
    }

    @Test
    public void testServirCantidadCero() {

        // Valida que solicitar cero mililitros no genere un cobro
        // ni modifique la cantidad disponible.
        Maquina maquina = new Maquina("540P593G","Club", "Cerveza clara", 0.10, 5000);

        maquina.recargarCerveza(500);

        double resultado = maquina.servirCerveza(0);

        assertEquals(0.0, resultado, DELTA);

        assertEquals(500.0, maquina.getCantidadActual(), DELTA);
    }

    @Test
    public void testServirVariasVeces() {

        // Valida que la máquina actualice correctamente su cantidad
        // después de realizar varios servicios consecutivos.
        Maquina maquina = new Maquina("419O310A","Pilsener", "Cerveza rubia", 0.05, 5000);

        maquina.recargarCerveza(1000);

        double primerServicio = maquina.servirCerveza(200);

        assertEquals(10.0, primerServicio, DELTA);
        assertEquals(800.0, maquina.getCantidadActual(), DELTA);

        double segundoServicio = maquina.servirCerveza(300);

        assertEquals(15.0, segundoServicio, DELTA);
        assertEquals(500.0, maquina.getCantidadActual(), DELTA);
    }

    @Test
    public void testNoModificarCantidadCuandoNoPuedeServir() {

        Maquina maquina = new Maquina("540P593G","Club", "Cerveza clara", 0.10, 5000);

        maquina.recargarCerveza(400);

        double primerServicio = maquina.servirCerveza(500);

        assertEquals(0.0, primerServicio, DELTA);
        assertEquals(400.0, maquina.getCantidadActual(), DELTA);

        double segundoServicio = maquina.servirCerveza(200);

        assertEquals(20.0, segundoServicio, DELTA);
        assertEquals(200.0, maquina.getCantidadActual(), DELTA);
    
    }

}
