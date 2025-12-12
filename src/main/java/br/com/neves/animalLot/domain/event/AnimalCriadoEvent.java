package br.com.neves.animalLot.domain.event;

import br.com.neves.animalLot.domain.valueobject.*;

import java.time.Instant;

public record AnimalCriadoEvent(
    AnimalId animalId,
    LoteId loteId,
    Peso peso,
    Especie especie,
    DataNascimento dataNascimento,
    Instant occurredOn
) implements DomainEvent {


    public AnimalCriadoEvent(
        AnimalId animalId,
        LoteId loteId,
        Peso peso,
        Especie especie,
        DataNascimento dataNascimento
    ) {
        this(animalId, loteId, peso, especie, dataNascimento, Instant.now());
    }

    @Override
    public String eventType() {

        return "AnimalCriado";
    }
}
