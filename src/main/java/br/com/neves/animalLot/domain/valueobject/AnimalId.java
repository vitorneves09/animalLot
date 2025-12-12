package br.com.neves.animalLot.domain.valueobject;

import java.util.Objects;

public final class AnimalId {
    private final Long valor;

    private AnimalId(Long valor) {
        this.valor = valor;
    }

    public static AnimalId of(Long valor) {
        if (valor == null || valor <= 0) {
            throw new IllegalArgumentException("AnimalId deve ser um número positivo");
        }
        return new AnimalId(valor);
    }

    public static AnimalId ofNullable(Long valor) {
        if (valor == null) {
            return null;
        }
        return of(valor);
    }

    public Long getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AnimalId animalId = (AnimalId) o;
        return Objects.equals(valor, animalId.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }

    @Override
    public String toString() {
        return String.valueOf(valor);
    }
}
