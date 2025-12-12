package br.com.neves.animalLot.infrastructure.messaging.kafka.consumer;

import br.com.neves.animalLot.application.service.LoteApplicationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
public class AnimalEventConsumer {

    private final LoteApplicationService loteApplicationService;

    public AnimalEventConsumer(LoteApplicationService loteApplicationService) {
        this.loteApplicationService = loteApplicationService;
    }

    @KafkaListener(
        topics = "animals-create",
        groupId = "${spring.kafka.consumer.group-id}",
        containerFactory = "kafkaListenerContainerFactory"
    )
    public void consumeAnimalCriado(
        @Payload Map<String, Object> message,
        @Header(KafkaHeaders.RECEIVED_PARTITION) int partition,
        @Header(KafkaHeaders.OFFSET) long offset
    ) {
        log.info("Received AnimalCriado event - Partition: {}, Offset: {}", partition, offset);
        log.info("Animal ID: {}, Lote ID: {}, Especie: {}",
            message.get("id"), message.get("loteId"), message.get("especie"));


    }
}
