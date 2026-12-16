package estudos.poo;

import java.util.Objects;

/**
 * EXEMPLO RESOLVIDO.
 *
 * Um "objeto de valor" (value object): representa uma duração em minutos.
 * Mostra encapsulamento, imutabilidade, factory methods e equals/hashCode/toString.
 * Use como modelo para o exercício Isbn. Testes em DuracaoTest.
 */
public final class Duracao {

    // private: ninguém de fora mexe no valor. final: depois de criado, não muda.
    private final int minutos;

    // Construtor privado: quem está fora usa os factory methods abaixo, que têm nomes claros.
    private Duracao(int minutos) {
        if (minutos < 0) {
            throw new IllegalArgumentException("Duração não pode ser negativa: " + minutos);
        }
        this.minutos = minutos;
    }

    public static Duracao deMinutos(int minutos) {
        return new Duracao(minutos);
    }

    public static Duracao deHoras(int horas) {
        return new Duracao(horas * 60);
    }

    public int emMinutos() {
        return minutos;
    }

    // Imutável: em vez de alterar este objeto, devolve um novo.
    public Duracao somar(Duracao outra) {
        Objects.requireNonNull(outra, "outra duração não pode ser nula");
        return new Duracao(this.minutos + outra.minutos);
    }

    // Duas durações com os mesmos minutos são "iguais", mesmo sendo objetos diferentes.
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Duracao outra)) {
            return false;
        }
        return minutos == outra.minutos;
    }

    // Regra: se equals diz que são iguais, hashCode TEM que ser igual.
    @Override
    public int hashCode() {
        return Integer.hashCode(minutos);
    }

    // Ex.: 90 vira "1h30min", 45 vira "45min", 120 vira "2h".
    @Override
    public String toString() {
        int horas = minutos / 60;
        int resto = minutos % 60;
        if (horas == 0) {
            return resto + "min";
        }
        if (resto == 0) {
            return horas + "h";
        }
        return horas + "h" + resto + "min";
    }
}
