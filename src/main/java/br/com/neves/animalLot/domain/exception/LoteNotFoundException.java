package br.com.neves.animalLot.domain.exception;

import br.com.neves.animalLot.domain.valueobject.LoteId;

public class LoteNotFoundException extends DomainException {
    public LoteNotFoundException(LoteId loteId) {
        super("Lote não encontrado: " + loteId);
    }

    public LoteNotFoundException(String message) {
        super(message);
    }
}
