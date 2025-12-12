package br.com.neves.animalLot.domain.event;

import java.time.Instant;

public interface DomainEvent {
    Instant occurredOn();
    String eventType();
}
