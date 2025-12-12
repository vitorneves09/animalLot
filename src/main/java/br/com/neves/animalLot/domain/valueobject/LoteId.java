package br.com.neves.animalLot.domain.valueobject;

import java.util.Objects;

public final class LoteId {
    private final Long valor;

    private LoteId(Long valor) {
        this.valor = valor;
    }

    public static LoteId of(Long valor) {
        if (valor == null || valor <= 0) {
            throw new IllegalArgumentException("LoteId deve ser um número positivo");
        }
        return new LoteId(valor);
    }

    public static LoteId ofNullable(Long valor) {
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
        LoteId loteId = (LoteId) o;
        return Objects.equals(valor, loteId.valor);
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
