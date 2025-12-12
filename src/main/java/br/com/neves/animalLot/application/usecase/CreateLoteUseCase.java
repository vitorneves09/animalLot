package br.com.neves.animalLot.application.usecase;

import br.com.neves.animalLot.application.dto.CreateLoteCommand;
import br.com.neves.animalLot.application.dto.LoteDto;
import br.com.neves.animalLot.domain.aggregate.Lote;
import br.com.neves.animalLot.domain.event.LoteCriadoEvent;
import br.com.neves.animalLot.domain.repository.LoteRepository;
import br.com.neves.animalLot.domain.valueobject.NomeLote;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class CreateLoteUseCase {

    private final LoteRepository loteRepository;
    private final ApplicationEventPublisher eventPublisher;

    public CreateLoteUseCase(
        LoteRepository loteRepository,
        ApplicationEventPublisher eventPublisher
    ) {
        this.loteRepository = loteRepository;
        this.eventPublisher = eventPublisher;
    }

    public Mono<LoteDto> execute(CreateLoteCommand command) {
        NomeLote nome = NomeLote.of(command.nome());

        Lote lote = Lote.criar(nome);

        return loteRepository.save(lote)
            .doOnNext(loteSalvo -> {
                LoteCriadoEvent event = loteSalvo.criarEventoCriacao();
                eventPublisher.publishEvent(event);
            })
            .map(LoteDto::fromDomainSemAnimais);
    }
}
