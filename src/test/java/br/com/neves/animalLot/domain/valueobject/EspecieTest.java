package br.com.neves.animalLot.domain.valueobject;

import br.com.neves.animalLot.domain.exception.DomainValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EspecieTest {

    @Test
    void deveCriarEspecieValida() {
        Especie especie = Especie.of("BOVINO");
        assertEquals("BOVINO", especie.getValor());
    }

    @Test
    void deveNormalizarEspecieParaMaiuscula() {
        Especie especie = Especie.of("bovino");
        assertEquals("BOVINO", especie.getValor());
    }

    @Test
    void deveRejeitarEspecieNula() {
        assertThrows(DomainValidationException.class, () -> Especie.of(null));
    }

    @Test
    void deveRejeitarEspecieVazia() {
        assertThrows(DomainValidationException.class, () -> Especie.of(""));
    }

    @Test
    void deveRejeitarEspecieNaoPermitida() {
        assertThrows(DomainValidationException.class, () -> Especie.of("DINOSSAURO"));
    }

    @Test
    void deveRejeitarEspecieComEspacosEmBranco() {
        assertThrows(DomainValidationException.class, () -> Especie.of("   "));
    }

    @Test
    void deveAceitarEspeciesPermitidas() {
        assertDoesNotThrow(() -> Especie.of("BOVINO"));
        assertDoesNotThrow(() -> Especie.of("SUINO"));
        assertDoesNotThrow(() -> Especie.of("CAPRINO"));
        assertDoesNotThrow(() -> Especie.of("OVINO"));
        assertDoesNotThrow(() -> Especie.of("EQUINO"));
        assertDoesNotThrow(() -> Especie.of("BUBALINO"));
    }
}
