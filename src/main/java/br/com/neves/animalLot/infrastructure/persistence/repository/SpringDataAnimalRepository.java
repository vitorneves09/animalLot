package br.com.neves.animalLot.infrastructure.persistence.repository;

import br.com.neves.animalLot.infrastructure.persistence.entity.AnimalEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface SpringDataAnimalRepository extends ReactiveCrudRepository<AnimalEntity, Long> {
    Flux<AnimalEntity> findAllByLoteId(Long loteId);
    Mono<Long> countByLoteId(Long loteId);
}
