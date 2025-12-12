package br.com.neves.animalLot.domain.valueobject;

import br.com.neves.animalLot.domain.exception.DomainValidationException;

import java.util.Objects;

public final class NomeLote {
    private static final int TAMANHO_MINIMO = 3;
    private static final int TAMANHO_MAXIMO = 100;

    private final String valor;

    private NomeLote(String valor) {
        this.valor = valor.trim();
    }

    public static NomeLote of(String valor) {
        validar(valor);
        return new NomeLote(valor);
    }

    private static void validar(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DomainValidationException("Nome do lote não pode ser vazio");
        }

        String valorTrimmed = valor.trim();
        if (valorTrimmed.length() < TAMANHO_MINIMO) {
            throw new DomainValidationException(
                "Nome do lote deve ter no mínimo " + TAMANHO_MINIMO + " caracteres"
            );
        }
        if (valorTrimmed.length() > TAMANHO_MAXIMO) {
            throw new DomainValidationException(
                "Nome do lote deve ter no máximo " + TAMANHO_MAXIMO + " caracteres"
            );
        }
    }

    public String getValor() {
        return valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NomeLote nomeLote = (NomeLote) o;
        return Objects.equals(valor, nomeLote.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }

    @Override
    public String toString() {
        return valor;
    }
}
