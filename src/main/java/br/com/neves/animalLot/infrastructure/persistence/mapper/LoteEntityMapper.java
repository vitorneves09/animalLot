package br.com.neves.animalLot.infrastructure.persistence.mapper;

import br.com.neves.animalLot.domain.aggregate.Lote;
import br.com.neves.animalLot.domain.valueobject.LoteId;
import br.com.neves.animalLot.domain.valueobject.NomeLote;
import br.com.neves.animalLot.infrastructure.persistence.entity.LoteEntity;
import org.springframework.stereotype.Component;

@Component
public class LoteEntityMapper {

    public LoteEntity toEntity(Lote lote) {
        LoteEntity entity = new LoteEntity();

        if (lote.getId() != null) {
            entity.setId(lote.getId().getValor());
        }
        entity.setNome(lote.getNome().getValor());
        entity.setQuantidade(lote.getQuantidade());
        entity.setPesoMedio(lote.getPesoMedio());
        entity.setCreatedAt(lote.getCreatedAt());
        entity.setUpdatedAt(lote.getUpdatedAt());

        return entity;
    }

    public Lote toDomain(LoteEntity entity) {
        LoteId id = LoteId.ofNullable(entity.getId());
        NomeLote nome = NomeLote.of(entity.getNome());

        return Lote.reconstruir(
            id,
            nome,
            entity.getQuantidade(),
            entity.getPesoMedio(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }
}
