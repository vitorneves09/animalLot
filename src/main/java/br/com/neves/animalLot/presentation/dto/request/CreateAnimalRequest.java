package br.com.neves.animalLot.presentation.dto.request;

import br.com.neves.animalLot.application.dto.CreateAnimalCommand;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateAnimalRequest(
    @NotNull(message = "Lote ID é obrigatório")
    Long loteId,

    @NotNull(message = "Peso é obrigatório")
    @Positive(message = "Peso deve ser maior que zero")
    BigDecimal peso,

    @NotNull(message = "Espécie é obrigatória")
    String especie,

    LocalDate dataNascimento
) {
    public CreateAnimalCommand toCommand() {
        return new CreateAnimalCommand(loteId, peso, especie, dataNascimento);
    }
}
