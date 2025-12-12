package br.com.neves.animalLot.application.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateAnimalCommand(
    Long loteId,
    BigDecimal peso,
    String especie,
    LocalDate dataNascimento
) {}
