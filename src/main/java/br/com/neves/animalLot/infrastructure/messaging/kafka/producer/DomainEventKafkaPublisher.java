package br.com.neves.animalLot.infrastructure.messaging.kafka.producer;

import br.com.neves.animalLot.domain.event.AnimalCriadoEvent;
import br.com.neves.animalLot.domain.event.LoteCriadoEvent;
import br.com.neves.animalLot.infrastructure.messaging.kafka.mapper.KafkaEventMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class DomainEventKafkaPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final KafkaEventMapper eventMapper;

    public DomainEventKafkaPublisher(
        KafkaTemplate<String, Object> kafkaTemplate,
        KafkaEventMapper eventMapper
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.eventMapper = eventMapper;
    }

    @EventListener
    public void handleAnimalCriado(AnimalCriadoEvent event) {
        log.info("Publishing AnimalCriado event - AnimalId: {}, LoteId: {}",
            event.animalId().getValor(), event.loteId().getValor());

        var kafkaMessage = eventMapper.toKafkaAnimalMessage(event);
        kafkaTemplate.send("animals-create", kafkaMessage);
    }

    @EventListener
    public void handleLoteCriado(LoteCriadoEvent event) {
        log.info("Publishing LoteCriado event - LoteId: {}, Nome: {}",
            event.loteId().getValor(), event.nome().getValor());
    }
}
