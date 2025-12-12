package br.com.neves.animalLot.infrastructure.persistence.mapper;

import br.com.neves.animalLot.domain.aggregate.Animal;
import br.com.neves.animalLot.domain.valueobject.*;
import br.com.neves.animalLot.infrastructure.persistence.entity.AnimalEntity;
import org.springframework.stereotype.Component;

@Component
public class AnimalEntityMapper {

    public AnimalEntity toEntity(Animal animal) {
        AnimalEntity entity = new AnimalEntity();

        if (animal.getId() != null) {
            entity.setId(animal.getId().getValor());
        }
        entity.setLoteId(animal.getLoteId().getValor());
        entity.setPeso(animal.getPeso().getValor());
        entity.setEspecie(animal.getEspecie().getValor());
        entity.setDataNascimento(
            animal.getDataNascimento() != null
                ? animal.getDataNascimento().getValor()
                : null
        );
        entity.setCreatedAt(animal.getCreatedAt());

        return entity;
    }

    public Animal toDomain(AnimalEntity entity) {
        AnimalId id = AnimalId.ofNullable(entity.getId());
        LoteId loteId = LoteId.of(entity.getLoteId());
        Peso peso = Peso.of(entity.getPeso());
        Especie especie = Especie.of(entity.getEspecie());
        DataNascimento dataNascimento = DataNascimento.ofNullable(entity.getDataNascimento());

        return Animal.reconstruir(
            id,
            loteId,
            peso,
            especie,
            dataNascimento,
            entity.getCreatedAt()
        );
    }
}
