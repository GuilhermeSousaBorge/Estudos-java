package estudos.poo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

class IsbnTest {

    @Test
    void guardaSoOsDigitos() {
        assertEquals("9780134685991", Isbn.de("978-0-13-468599-1").valor());
    }

    @Test
    void ignoraEspacos() {
        assertEquals("9780134685991", Isbn.de(" 978 0134685991 ").valor());
    }

    @Test
    void toStringDevolveOsDigitos() {
        assertEquals("9780134685991", Isbn.de("978-0-13-468599-1").toString());
    }

    @Test
    void mesmoIsbnEscritoDeJeitosDiferentesEhIgual() {
        Isbn comHifens = Isbn.de("978-0-13-468599-1");
        Isbn semHifens = Isbn.de("9780134685991");

        assertEquals(comHifens, semHifens);
        assertEquals(comHifens.hashCode(), semHifens.hashCode());
    }

    @Test
    void isbnsDiferentesNaoSaoIguais() {
        assertNotEquals(Isbn.de("9780134685991"), Isbn.de("9788575227244"));
    }

    @Test
    void naoEhIgualANuloNemAOutroTipo() {
        Isbn isbn = Isbn.de("9780134685991");
        assertNotEquals(null, isbn);
        assertNotEquals("9780134685991", isbn);
    }

    @Test
    void hashSetNaoGuardaIsbnRepetido() {
        Set<Isbn> conjunto = new HashSet<>();
        conjunto.add(Isbn.de("978-0-13-468599-1"));
        conjunto.add(Isbn.de("9780134685991"));
        assertEquals(1, conjunto.size());
    }

    @Test
    void textoInvalidoLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> Isbn.de(null));
        assertThrows(IllegalArgumentException.class, () -> Isbn.de("123"));
        assertThrows(IllegalArgumentException.class, () -> Isbn.de("97801346859912"));
        assertThrows(IllegalArgumentException.class, () -> Isbn.de("978013468599X"));
    }
}
