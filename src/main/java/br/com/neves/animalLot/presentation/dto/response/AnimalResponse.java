package br.com.neves.animalLot.presentation.dto.response;

import br.com.neves.animalLot.application.dto.AnimalDto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record AnimalResponse(
    Long id,
    Long loteId,
    BigDecimal peso,
    String especie,
    LocalDate dataNascimento,
    LocalDateTime createdAt
) {
    public static AnimalResponse fromDto(AnimalDto dto) {
        return new AnimalResponse(
            dto.id(),
            dto.loteId(),
            dto.peso(),
            dto.especie(),
            dto.dataNascimento(),
            dto.createdAt()
        );
    }
}
