package br.com.neves.animalLot.application.usecase;

import br.com.neves.animalLot.application.dto.AnimalDto;
import br.com.neves.animalLot.application.dto.CreateAnimalCommand;
import br.com.neves.animalLot.domain.aggregate.Animal;
import br.com.neves.animalLot.domain.event.AnimalCriadoEvent;
import br.com.neves.animalLot.domain.exception.LoteNotFoundException;
import br.com.neves.animalLot.domain.repository.AnimalRepository;
import br.com.neves.animalLot.domain.repository.LoteRepository;
import br.com.neves.animalLot.domain.valueobject.*;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class CreateAnimalUseCase {

    private final AnimalRepository animalRepository;
    private final LoteRepository loteRepository;
    private final ApplicationEventPublisher eventPublisher;

    public CreateAnimalUseCase(
        AnimalRepository animalRepository,
        LoteRepository loteRepository,
        ApplicationEventPublisher eventPublisher
    ) {
        this.animalRepository = animalRepository;
        this.loteRepository = loteRepository;
        this.eventPublisher = eventPublisher;
    }

    public Mono<AnimalDto> execute(CreateAnimalCommand command) {
        LoteId loteId = LoteId.of(command.loteId());

        // Segui esse logica mais encapsulado devido a utilizavao do padroa webflux, onde vemos respeitar a pipeline de execucao
        return loteRepository.findById(loteId)
            .flatMap(lote -> {
                Peso peso = Peso.of(command.peso());
                Especie especie = Especie.of(command.especie());
                DataNascimento dataNascimento = DataNascimento.ofNullable(command.dataNascimento());

                Animal animal = Animal.criar(loteId, peso, especie, dataNascimento);

                lote.adicionarAnimal(animal);

                return animalRepository.save(animal)
                        .flatMap( newAnimal -> loteRepository.save(lote).thenReturn(newAnimal));
            })
            .doOnNext(animal -> {
                AnimalCriadoEvent event = animal.criarEventoCriacao();
                eventPublisher.publishEvent(event);
            })
            .map(AnimalDto::fromDomain);
    }
}
