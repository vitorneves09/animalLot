package br.com.neves.animalLot.infrastructure.persistence.repository;

import br.com.neves.animalLot.domain.aggregate.Lote;
import br.com.neves.animalLot.domain.repository.LoteRepository;
import br.com.neves.animalLot.domain.valueobject.LoteId;
import br.com.neves.animalLot.infrastructure.persistence.entity.LoteEntity;
import br.com.neves.animalLot.infrastructure.persistence.mapper.LoteEntityMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class LoteRepositoryAdapter implements LoteRepository {

    private final SpringDataLoteRepository springDataRepository;
    private final LoteEntityMapper mapper;

    public LoteRepositoryAdapter(
        SpringDataLoteRepository springDataRepository,
        LoteEntityMapper mapper
    ) {
        this.springDataRepository = springDataRepository;
        this.mapper = mapper;
    }

    @Override
    public Mono<Lote> save(Lote lote) {
        LoteEntity entity = mapper.toEntity(lote);

        return springDataRepository.save(entity)
            .map(savedEntity -> {
                Lote savedLote = mapper.toDomain(savedEntity);
                if (lote.getId() == null) {
                    savedLote.setId(LoteId.of(savedEntity.getId()));
                }
                return savedLote;
            });
    }

    @Override
    public Mono<Lote> findById(LoteId loteId) {
        return springDataRepository.findById(loteId.getValor())
            .map(mapper::toDomain);
    }

    @Override
    public Flux<Lote> findAll() {
        return springDataRepository.findAll()
            .map(mapper::toDomain);
    }

    @Override
    public Mono<Boolean> existsById(LoteId loteId) {
        return springDataRepository.existsById(loteId.getValor());
    }

    @Override
    public Mono<Void> deleteById(LoteId loteId) {
        return springDataRepository.deleteById(loteId.getValor());
    }
}
