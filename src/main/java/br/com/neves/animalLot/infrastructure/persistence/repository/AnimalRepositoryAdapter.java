package br.com.neves.animalLot.infrastructure.persistence.repository;

import br.com.neves.animalLot.domain.aggregate.Animal;
import br.com.neves.animalLot.domain.repository.AnimalRepository;
import br.com.neves.animalLot.domain.valueobject.AnimalId;
import br.com.neves.animalLot.domain.valueobject.LoteId;
import br.com.neves.animalLot.infrastructure.persistence.entity.AnimalEntity;
import br.com.neves.animalLot.infrastructure.persistence.mapper.AnimalEntityMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class AnimalRepositoryAdapter implements AnimalRepository {

    private final SpringDataAnimalRepository springDataRepository;
    private final AnimalEntityMapper mapper;

    public AnimalRepositoryAdapter(
        SpringDataAnimalRepository springDataRepository,
        AnimalEntityMapper mapper
    ) {
        this.springDataRepository = springDataRepository;
        this.mapper = mapper;
    }

    @Override
    public Mono<Animal> save(Animal animal) {
        AnimalEntity entity = mapper.toEntity(animal);

        return springDataRepository.save(entity)
            .map(savedEntity -> {
                Animal savedAnimal = mapper.toDomain(savedEntity);
                if (animal.getId() == null) {
                    savedAnimal.setId(AnimalId.of(savedEntity.getId()));
                }
                return savedAnimal;
            });
    }

    @Override
    public Mono<Animal> findById(AnimalId animalId) {
        return springDataRepository.findById(animalId.getValor())
            .map(mapper::toDomain);
    }

    @Override
    public Flux<Animal> findAllByLoteId(LoteId loteId) {
        return springDataRepository.findAllByLoteId(loteId.getValor())
            .map(mapper::toDomain);
    }

    @Override
    public Flux<Animal> findAll() {
        return springDataRepository.findAll()
            .map(mapper::toDomain);
    }

    @Override
    public Mono<Void> deleteById(AnimalId animalId) {
        return springDataRepository.deleteById(animalId.getValor());
    }

    @Override
    public Mono<Long> countByLoteId(LoteId loteId) {
        return springDataRepository.countByLoteId(loteId.getValor());
    }
}
