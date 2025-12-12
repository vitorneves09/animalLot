package br.com.neves.animalLot.domain.repository;

import br.com.neves.animalLot.domain.aggregate.Lote;
import br.com.neves.animalLot.domain.valueobject.LoteId;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface LoteRepository {
    Mono<Lote> save(Lote lote);
    Mono<Lote> findById(LoteId loteId);
    Flux<Lote> findAll();
    Mono<Boolean> existsById(LoteId loteId);
    Mono<Void> deleteById(LoteId loteId);
}
