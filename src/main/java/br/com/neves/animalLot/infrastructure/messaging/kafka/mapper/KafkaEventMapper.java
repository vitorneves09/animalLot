package br.com.neves.animalLot.infrastructure.messaging.kafka.mapper;

import br.com.neves.animalLot.domain.event.AnimalCriadoEvent;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class KafkaEventMapper {

    public Map<String, Object> toKafkaAnimalMessage(AnimalCriadoEvent event) {
        Map<String, Object> message = new HashMap<>();
        message.put("id", event.animalId().getValor());
        message.put("loteId", event.loteId().getValor());
        message.put("peso", event.peso().getValor());
        message.put("especie", event.especie().getValor());
        message.put("dataNascimento",
            event.dataNascimento() != null ? event.dataNascimento().getValor() : null
        );
        message.put("occurredOn", event.occurredOn().toString());

        return message;
    }
}
