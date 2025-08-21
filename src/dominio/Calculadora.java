package dominio;

public class Calculadora {

	public int sumar(int a, int b) {
		return a + b;
	}

	public int restar(int i, int j) {
		return i - j;
	}

	public int multiplicar(int j, int m) {
		return j * m;
	}

	public int dividir(int a, int b) {
		if (b == 0) {
			return 0;
		}
		return a / b;
	}
}
