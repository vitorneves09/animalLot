package br.com.neves.animalLot.domain.aggregate;

import br.com.neves.animalLot.domain.event.AnimalCriadoEvent;
import br.com.neves.animalLot.domain.valueobject.*;

import java.time.LocalDateTime;
import java.util.Objects;

public class Animal {
    private AnimalId id;
    private final LoteId loteId;
    private Peso peso;
    private final Especie especie;
    private final DataNascimento dataNascimento;
    private final LocalDateTime createdAt;

    private Animal(
        LoteId loteId,
        Peso peso,
        Especie especie,
        DataNascimento dataNascimento
    ) {
        this.loteId = Objects.requireNonNull(loteId, "LoteId não pode ser nulo");
        this.peso = Objects.requireNonNull(peso, "Peso não pode ser nulo");
        this.especie = Objects.requireNonNull(especie, "Especie não pode ser nula");
        this.dataNascimento = dataNascimento;
        this.createdAt = LocalDateTime.now();
    }

    private Animal(
        AnimalId id,
        LoteId loteId,
        Peso peso,
        Especie especie,
        DataNascimento dataNascimento,
        LocalDateTime createdAt
    ) {
        this.id = id;
        this.loteId = loteId;
        this.peso = peso;
        this.especie = especie;
        this.dataNascimento = dataNascimento;
        this.createdAt = createdAt;
    }

    public static Animal criar(
        LoteId loteId,
        Peso peso,
        Especie especie,
        DataNascimento dataNascimento
    ) {
        return new Animal(loteId, peso, especie, dataNascimento);
    }

    public static Animal reconstruir(
        AnimalId id,
        LoteId loteId,
        Peso peso,
        Especie especie,
        DataNascimento dataNascimento,
        LocalDateTime createdAt
    ) {
        return new Animal(id, loteId, peso, especie, dataNascimento, createdAt);
    }

    public void atualizarPeso(Peso novoPeso) {
        this.peso = Objects.requireNonNull(novoPeso, "Novo peso não pode ser nulo");
    }

    public boolean isFilhote() {
        if (dataNascimento == null) {
            return false;
        }
        return dataNascimento.calcularIdadeEmMeses() < 12;
    }

    public AnimalCriadoEvent criarEventoCriacao() {
        if (id == null) {
            throw new IllegalStateException("Animal deve ter ID para criar evento");
        }
        return new AnimalCriadoEvent(id, loteId, peso, especie, dataNascimento);
    }

    public void setId(AnimalId id) {

        this.id = Objects.requireNonNull(id, "AnimalId não pode ser nulo");
    }

    public AnimalId getId() {
        return id;
    }

    public LoteId getLoteId() {
        return loteId;
    }

    public Peso getPeso() {
        return peso;
    }

    public Especie getEspecie() {
        return especie;
    }

    public DataNascimento getDataNascimento() {
        return dataNascimento;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Animal animal = (Animal) o;
        return Objects.equals(id, animal.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
