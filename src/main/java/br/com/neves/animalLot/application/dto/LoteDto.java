package br.com.neves.animalLot.application.dto;

import br.com.neves.animalLot.domain.aggregate.Lote;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public record LoteDto(
    Long id,
    String nome,
    Long quantidade,
    BigDecimal pesoMedio,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    List<AnimalDto> animais
) {
    public static LoteDto fromDomain(Lote lote) {
        return new LoteDto(
            lote.getId() != null ? lote.getId().getValor() : null,
            lote.getNome().getValor(),
            lote.getQuantidade(),
            lote.getPesoMedio(),
            lote.getCreatedAt(),
            lote.getUpdatedAt(),
            lote.getAnimais().stream()
                .map(AnimalDto::fromDomain)
                .collect(Collectors.toList())
        );
    }

    public static LoteDto fromDomainSemAnimais(Lote lote) {
        return new LoteDto(
            lote.getId() != null ? lote.getId().getValor() : null,
            lote.getNome().getValor(),
            lote.getQuantidade(),
            lote.getPesoMedio(),
            lote.getCreatedAt(),
            lote.getUpdatedAt(),
            List.of()
        );
    }
}
