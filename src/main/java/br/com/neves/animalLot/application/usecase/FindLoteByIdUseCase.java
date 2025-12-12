package br.com.neves.animalLot.application.usecase;

import br.com.neves.animalLot.application.dto.LoteDto;
import br.com.neves.animalLot.domain.aggregate.Lote;
import br.com.neves.animalLot.domain.exception.LoteNotFoundException;
import br.com.neves.animalLot.domain.repository.AnimalRepository;
import br.com.neves.animalLot.domain.repository.LoteRepository;
import br.com.neves.animalLot.domain.valueobject.LoteId;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class FindLoteByIdUseCase {

    private final LoteRepository loteRepository;
    private final AnimalRepository animalRepository;

    public FindLoteByIdUseCase(
        LoteRepository loteRepository,
        AnimalRepository animalRepository
    ) {
        this.loteRepository = loteRepository;
        this.animalRepository = animalRepository;
    }

    public Mono<LoteDto> execute(Long id) {
        LoteId loteId = LoteId.of(id);

        return loteRepository.findById(loteId)
            .switchIfEmpty(Mono.error(new LoteNotFoundException(loteId)))
            .flatMap(lote ->
                animalRepository.findAllByLoteId(loteId)
                    .collectList()
                    .doOnNext(lote::carregarAnimais)
                    .thenReturn(lote)
            )
            .map(LoteDto::fromDomain);
    }
}
