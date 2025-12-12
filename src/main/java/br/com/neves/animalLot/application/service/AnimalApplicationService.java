package br.com.neves.animalLot.application.service;

import br.com.neves.animalLot.application.dto.AnimalDto;
import br.com.neves.animalLot.application.dto.CreateAnimalCommand;
import br.com.neves.animalLot.application.usecase.CreateAnimalUseCase;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class AnimalApplicationService {

    private final CreateAnimalUseCase createAnimalUseCase;

    public AnimalApplicationService(CreateAnimalUseCase createAnimalUseCase) {
        this.createAnimalUseCase = createAnimalUseCase;
    }

    public Mono<AnimalDto> criarAnimal(CreateAnimalCommand command) {
        return createAnimalUseCase.execute(command);
    }
}
