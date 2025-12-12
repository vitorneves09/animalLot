package br.com.neves.animalLot.domain.repository;

import br.com.neves.animalLot.domain.aggregate.Animal;
import br.com.neves.animalLot.domain.valueobject.AnimalId;
import br.com.neves.animalLot.domain.valueobject.LoteId;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AnimalRepository {
    Mono<Animal> save(Animal animal);
    Mono<Animal> findById(AnimalId animalId);
    Flux<Animal> findAllByLoteId(LoteId loteId);
    Flux<Animal> findAll();
    Mono<Void> deleteById(AnimalId animalId);
    Mono<Long> countByLoteId(LoteId loteId);
}
