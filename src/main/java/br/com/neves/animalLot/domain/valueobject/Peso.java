package br.com.neves.animalLot.domain.valueobject;

import br.com.neves.animalLot.domain.exception.DomainValidationException;

import java.math.BigDecimal;
import java.util.Objects;

public final class Peso {
    private static final BigDecimal PESO_MINIMO = BigDecimal.ZERO;
    private static final BigDecimal PESO_MAXIMO = new BigDecimal("9999.99");

    private final BigDecimal valor;

    private Peso(BigDecimal valor) {
        this.valor = valor;
    }

    public static Peso of(BigDecimal valor) {
        validar(valor);
        return new Peso(valor);
    }

    private static void validar(BigDecimal valor) {
        if (valor == null) {
            throw new DomainValidationException("Peso não pode ser nulo");
        }
        if (valor.compareTo(PESO_MINIMO) <= 0) {
            throw new DomainValidationException("Peso deve ser maior que zero");
        }
        if (valor.compareTo(PESO_MAXIMO) > 0) {
            throw new DomainValidationException("Peso não pode exceder 9999.99 kg");
        }
    }

    public BigDecimal getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Peso peso = (Peso) o;
        return Objects.equals(valor, peso.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }

    @Override
    public String toString() {
        return valor.toString();
    }
}
