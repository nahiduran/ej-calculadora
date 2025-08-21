package dominio;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class TestCalculadora {
	
	@Test
	public void dosMasTresEsCinco() {
		Calculadora calculadora = new Calculadora();
		
		assertEquals(5, calculadora.sumar(2, 3));
	}
	
	@Test
	public void dosMenosUnoEsUno() {
		Calculadora calculadora = new Calculadora();
		assertEquals(1, calculadora.restar(2, 1));
	}
	
	@Test
	public void dosPorTresEsSeis() {
		Calculadora calculadora = new Calculadora();
		assertEquals(6, calculadora.multiplicar(2, 3));
	}
	@Test
	public void siDividoPorCeroDaCero() {
		Calculadora calculadora = new Calculadora();
		assertEquals(0, calculadora.dividir(2, 0));
	}
	
	@Test
	public void cuatroDivididoDosEsDos() {
		Calculadora calculadora = new Calculadora();
		assertEquals(2, calculadora.dividir(4, 2));
	}

}
