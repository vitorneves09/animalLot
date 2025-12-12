package br.com.neves.animalLot.presentation.dto.response;

import br.com.neves.animalLot.application.dto.LoteDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public record LoteResponse(
    Long id,
    String nome,
    Long quantidade,
    BigDecimal pesoMedio,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    List<AnimalResponse> animais
) {
    public static LoteResponse fromDto(LoteDto dto) {
        return new LoteResponse(
            dto.id(),
            dto.nome(),
            dto.quantidade(),
            dto.pesoMedio(),
            dto.createdAt(),
            dto.updatedAt(),
            dto.animais().stream()
                .map(AnimalResponse::fromDto)
                .collect(Collectors.toList())
        );
    }
}
