package br.com.neves.animalLot.infrastructure.persistence.repository;

import br.com.neves.animalLot.infrastructure.persistence.entity.LoteEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface SpringDataLoteRepository extends ReactiveCrudRepository<LoteEntity, Long> {
}
