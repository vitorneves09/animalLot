package br.com.neves.animalLot.domain.exception;

import br.com.neves.animalLot.domain.valueobject.AnimalId;

public class AnimalNotFoundException extends DomainException {
    public AnimalNotFoundException(AnimalId animalId) {
        super("Animal não encontrado: " + animalId);
    }

    public AnimalNotFoundException(String message) {
        super(message);
    }
}
