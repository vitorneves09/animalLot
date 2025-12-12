package br.com.neves.animalLot.application.usecase;

import br.com.neves.animalLot.application.dto.LoteDto;
import br.com.neves.animalLot.domain.repository.LoteRepository;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

@Component
public class ListLotesUseCase {

    private final LoteRepository loteRepository;

    public ListLotesUseCase(LoteRepository loteRepository) {
        this.loteRepository = loteRepository;
    }

    public Flux<LoteDto> execute() {
        return loteRepository.findAll()
            .map(LoteDto::fromDomainSemAnimais);
    }
}
