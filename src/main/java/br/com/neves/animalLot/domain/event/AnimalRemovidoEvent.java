package br.com.neves.animalLot.domain.event;

import br.com.neves.animalLot.domain.valueobject.AnimalId;
import br.com.neves.animalLot.domain.valueobject.LoteId;

import java.time.Instant;

public record AnimalRemovidoEvent(
    AnimalId animalId,
    LoteId loteId,
    Instant occurredOn
) implements DomainEvent {

    public AnimalRemovidoEvent(AnimalId animalId, LoteId loteId) {
        this(animalId, loteId, Instant.now());
    }

    @Override
    public String eventType() {
        return "AnimalRemovido";
    }
}
