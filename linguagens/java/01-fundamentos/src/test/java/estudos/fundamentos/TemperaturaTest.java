package estudos.fundamentos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TemperaturaTest {

    // Comparar doubles precisa de uma tolerância, por causa de arredondamentos.
    private static final double TOLERANCIA = 0.0001;

    @Test
    void zeroCelsiusEh32Fahrenheit() {
        assertEquals(32.0, Temperatura.celsiusParaFahrenheit(0), TOLERANCIA);
    }

    @Test
    void cemCelsiusEh212Fahrenheit() {
        assertEquals(212.0, Temperatura.celsiusParaFahrenheit(100), TOLERANCIA);
    }

    @Test
    void conversaoDeIdaEVoltaDevolveOValorOriginal() {
        double original = 36.5;
        double ida = Temperatura.celsiusParaFahrenheit(original);
        assertEquals(original, Temperatura.fahrenheitParaCelsius(ida), TOLERANCIA);
    }

    @Test
    void abaixoDoZeroAbsolutoLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> Temperatura.celsiusParaFahrenheit(-300));
    }
}
