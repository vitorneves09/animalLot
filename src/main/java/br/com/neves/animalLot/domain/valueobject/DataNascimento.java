package br.com.neves.animalLot.domain.valueobject;

import br.com.neves.animalLot.domain.exception.DomainValidationException;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

public final class DataNascimento {
    private final LocalDate valor;

    private DataNascimento(LocalDate valor) {
        this.valor = valor;
    }

    public static DataNascimento of(LocalDate valor) {
        validar(valor);
        return new DataNascimento(valor);
    }

    public static DataNascimento ofNullable(LocalDate valor) {
        if (valor == null) {
            return null;
        }
        return of(valor);
    }

    private static void validar(LocalDate valor) {
        if (valor == null) {
            throw new DomainValidationException("Data de nascimento não pode ser nula");
        }
        if (valor.isAfter(LocalDate.now())) {
            throw new DomainValidationException("Data de nascimento não pode ser futura");
        }
    }

    public LocalDate getValor() {
        return valor;
    }

    public int calcularIdadeEmMeses() {
        return Period.between(valor, LocalDate.now()).getMonths()
             + (Period.between(valor, LocalDate.now()).getYears() * 12);
    }

    public int calcularIdadeEmAnos() {
        return Period.between(valor, LocalDate.now()).getYears();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DataNascimento that = (DataNascimento) o;
        return Objects.equals(valor, that.valor);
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
