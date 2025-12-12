package br.com.neves.animalLot.presentation.rest.controller;

import br.com.neves.animalLot.application.service.LoteApplicationService;
import br.com.neves.animalLot.presentation.dto.request.CreateLoteRequest;
import br.com.neves.animalLot.presentation.dto.response.LoteResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/lote")
public class LoteController {

    private final LoteApplicationService loteApplicationService;

    public LoteController(LoteApplicationService loteApplicationService) {
        this.loteApplicationService = loteApplicationService;
    }

    @GetMapping("/{id}")
    public Mono<LoteResponse> getById(@PathVariable Long id) {
        return loteApplicationService
            .buscarPorId(id)
            .map(LoteResponse::fromDto);
    }

    @GetMapping
    public Flux<LoteResponse> getAll() {
        return loteApplicationService
            .listarTodos()
            .map(LoteResponse::fromDto);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<LoteResponse> create(@Valid @RequestBody CreateLoteRequest request) {
        return loteApplicationService
            .criarLote(request.toCommand())
            .map(LoteResponse::fromDto);
    }
}
