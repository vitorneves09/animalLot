package br.com.neves.animalLot.domain.valueobject;

import br.com.neves.animalLot.domain.exception.DomainValidationException;

import java.util.Objects;
import java.util.Set;

public final class Especie {
    private static final Set<String> ESPECIES_PERMITIDAS = Set.of(
        "BOVINO", "SUINO", "CAPRINO", "OVINO", "EQUINO", "BUBALINO"
    );

    private final String valor;

    private Especie(String valor) {
        this.valor = valor.toUpperCase();
    }

    public static Especie of(String valor) {
        validar(valor);
        return new Especie(valor);
    }

    private static void validar(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DomainValidationException("Espécie não pode ser vazia");
        }

        String especieNormalizada = valor.trim().toUpperCase();
        if (!ESPECIES_PERMITIDAS.contains(especieNormalizada)) {
            throw new DomainValidationException(
                "Espécie inválida. Permitidas: " + String.join(", ", ESPECIES_PERMITIDAS)
            );
        }
    }

    public String getValor() {
        return valor;
    }

    public static Set<String> getEspeciesPermitidas() {
        return ESPECIES_PERMITIDAS;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Especie especie = (Especie) o;
        return Objects.equals(valor, especie.valor);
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
