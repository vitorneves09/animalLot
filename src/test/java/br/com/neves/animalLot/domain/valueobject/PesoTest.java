package br.com.neves.animalLot.domain.valueobject;

import br.com.neves.animalLot.domain.exception.DomainValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PesoTest {

    @Test
    void deveCriarPesoValido() {
        Peso peso = Peso.of(new BigDecimal("150.50"));
        assertEquals(new BigDecimal("150.50"), peso.getValor());
    }

    @Test
    void deveRejeitarPesoNulo() {
        assertThrows(DomainValidationException.class, () -> Peso.of(null));
    }

    @Test
    void deveRejeitarPesoZero() {
        assertThrows(DomainValidationException.class,
            () -> Peso.of(BigDecimal.ZERO));
    }

    @Test
    void deveRejeitarPesoNegativo() {
        assertThrows(DomainValidationException.class,
            () -> Peso.of(new BigDecimal("-10")));
    }

    @Test
    void deveRejeitarPesoAcimaDoMaximo() {
        assertThrows(DomainValidationException.class,
            () -> Peso.of(new BigDecimal("10000")));
    }

    @Test
    void deveCompararPesosPorValor() {
        Peso peso1 = Peso.of(new BigDecimal("150.50"));
        Peso peso2 = Peso.of(new BigDecimal("150.50"));

        assertEquals(peso1, peso2);
    }
}
