package br.com.neves.animalLot.application.service;

import br.com.neves.animalLot.application.dto.CreateLoteCommand;
import br.com.neves.animalLot.application.dto.LoteDto;
import br.com.neves.animalLot.application.usecase.CreateLoteUseCase;
import br.com.neves.animalLot.application.usecase.FindLoteByIdUseCase;
import br.com.neves.animalLot.application.usecase.ListLotesUseCase;
import br.com.neves.animalLot.domain.aggregate.Lote;
import br.com.neves.animalLot.domain.repository.LoteRepository;
import br.com.neves.animalLot.domain.valueobject.LoteId;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class LoteApplicationService {

    private final CreateLoteUseCase createLoteUseCase;
    private final FindLoteByIdUseCase findLoteByIdUseCase;
    private final ListLotesUseCase listLotesUseCase;
    private final LoteRepository loteRepository;

    public LoteApplicationService(
        CreateLoteUseCase createLoteUseCase,
        FindLoteByIdUseCase findLoteByIdUseCase,
        ListLotesUseCase listLotesUseCase,
        LoteRepository loteRepository
    ) {
        this.createLoteUseCase = createLoteUseCase;
        this.findLoteByIdUseCase = findLoteByIdUseCase;
        this.listLotesUseCase = listLotesUseCase;
        this.loteRepository = loteRepository;
    }

    public Mono<LoteDto> criarLote(CreateLoteCommand command) {
        return createLoteUseCase.execute(command);
    }

    public Mono<LoteDto> buscarPorId(Long id) {
        return findLoteByIdUseCase.execute(id);
    }

    public Flux<LoteDto> listarTodos() {
        return listLotesUseCase.execute();
    }


}
