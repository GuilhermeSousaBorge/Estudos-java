package estudos.fundamentos;

/**
 * EXEMPLO RESOLVIDO.
 *
 * Use esta classe como modelo para os exercícios: métodos estáticos,
 * validação de argumentos com exceção e testes em TemperaturaTest.
 */
public final class Temperatura {

    public static final double ZERO_ABSOLUTO_CELSIUS = -273.15;

    // Construtor privado: a classe só tem métodos estáticos, não faz sentido criar objetos dela.
    private Temperatura() {
    }

    public static double celsiusParaFahrenheit(double celsius) {
        validarCelsius(celsius);
        return celsius * 9 / 5 + 32;
    }

    public static double fahrenheitParaCelsius(double fahrenheit) {
        double celsius = (fahrenheit - 32) * 5 / 9;
        validarCelsius(celsius);
        return celsius;
    }

    private static void validarCelsius(double celsius) {
        if (celsius < ZERO_ABSOLUTO_CELSIUS) {
            throw new IllegalArgumentException(
                    "Temperatura abaixo do zero absoluto: " + celsius + " °C");
        }
    }
}
