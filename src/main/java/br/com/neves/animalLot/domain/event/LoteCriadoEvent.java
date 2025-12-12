package br.com.neves.animalLot.domain.event;

import br.com.neves.animalLot.domain.valueobject.LoteId;
import br.com.neves.animalLot.domain.valueobject.NomeLote;

import java.time.Instant;

public record LoteCriadoEvent(
    LoteId loteId,
    NomeLote nome,
    Instant occurredOn
) implements DomainEvent {

    public LoteCriadoEvent(LoteId loteId, NomeLote nome) {
        this(loteId, nome, Instant.now());
    }

    @Override
    public String eventType() {
        return "LoteCriado";
    }
}
