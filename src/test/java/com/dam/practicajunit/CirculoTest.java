/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.dam.practicajunit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author guzman.diazlago
 */
public class CirculoTest {
    
    public CirculoTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }
    
    @Test
public void testConstructorVacio() {
    Circulo c = new Circulo();
    assertEquals(0.0, c.getRadio(), 0.0);
}

    /**
     * Test of calcularArea method, of class Circulo.
     */
    @Test
public void testCalcularArea() {
    Circulo c = new Circulo(1);
    double esperado = Math.PI * 1 * 1;
    double real = c.calcularArea();
    assertEquals(esperado, real, 0.0);
}

    /**
     * Test of calcularPerimetro method, of class Circulo.
     */
    @Test
public void testCalcularPerimetro() {
    Circulo c = new Circulo(2);
    double esperado = 2 * Math.PI * 2;
    double real = c.calcularPerimetro();
    assertEquals(esperado, real, 0.01);
}

    /**
     * Test of getRadio method, of class Circulo.
     */
    @Test
public void testGetRadio() {
    Circulo c = new Circulo(5);
    double esperado = 5;
    double real = c.getRadio();
    assertEquals(esperado, real, 0.0);
}

    /**
     * Test of setRadio method, of class Circulo.
     */
    @Test
public void testSetRadio() {
    Circulo c = new Circulo(3);
    c.setRadio(7);
    assertEquals(7.0, c.getRadio(), 0.0);
}

    /**
     * Test of mostrarNombre method, of class Circulo.
     */

@Test
public void testMayorCirculo() {
    Circulo c1 = new Circulo(3);
    Circulo c2 = new Circulo(7);
    Circulo resultado = Circulo.mayorCirculo(c1, c2);
    assertEquals(c2, resultado);
}
    

    /**
     * Test of mostrarRadio method, of class Circulo.
     */
    @Test
public void testMostrarRadio() {
    Circulo c = new Circulo(4.0);
    double esperado = 4.0;
    double real = Circulo.mostrarRadio(c);
    assertEquals(esperado, real);
}

    /**
     * Test of mostrarNombre method, of class Circulo.
     */
    
    
}
