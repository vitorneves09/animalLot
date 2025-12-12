package br.com.neves.animalLot.application.dto;

import br.com.neves.animalLot.domain.aggregate.Animal;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record AnimalDto(
    Long id,
    Long loteId,
    BigDecimal peso,
    String especie,
    LocalDate dataNascimento,
    LocalDateTime createdAt
) {
    public static AnimalDto fromDomain(Animal animal) {
        return new AnimalDto(
            animal.getId() != null ? animal.getId().getValor() : null,
            animal.getLoteId().getValor(),
            animal.getPeso().getValor(),
            animal.getEspecie().getValor(),
            animal.getDataNascimento() != null ? animal.getDataNascimento().getValor() : null,
            animal.getCreatedAt()
        );
    }
}
