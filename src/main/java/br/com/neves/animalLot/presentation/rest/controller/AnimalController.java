package br.com.neves.animalLot.presentation.rest.controller;

import br.com.neves.animalLot.application.service.AnimalApplicationService;
import br.com.neves.animalLot.presentation.dto.request.CreateAnimalRequest;
import br.com.neves.animalLot.presentation.dto.response.AnimalResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/animal")
public class AnimalController {

    private final AnimalApplicationService animalApplicationService;

    public AnimalController(AnimalApplicationService animalApplicationService) {
        this.animalApplicationService = animalApplicationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<AnimalResponse> create(@Valid @RequestBody CreateAnimalRequest request) {
        return animalApplicationService
            .criarAnimal(request.toCommand())
            .map(AnimalResponse::fromDto);
    }
}
