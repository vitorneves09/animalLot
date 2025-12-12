package br.com.neves.animalLot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class AnimalLotApplication {

	public static void main(String[] args) {
		SpringApplication.run(AnimalLotApplication.class, args);
	}

}
