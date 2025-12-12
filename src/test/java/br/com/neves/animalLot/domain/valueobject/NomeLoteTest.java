package br.com.neves.animalLot.domain.valueobject;

import br.com.neves.animalLot.domain.exception.DomainValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NomeLoteTest {

    @Test
    void deveCriarNomeValido() {
        NomeLote nome = NomeLote.of("Lote A");
        assertEquals("Lote A", nome.getValor());
    }

    @Test
    void deveRemoverEspacosEmBranco() {
        NomeLote nome = NomeLote.of("  Lote A  ");
        assertEquals("Lote A", nome.getValor());
    }

    @Test
    void deveRejeitarNomeNulo() {
        assertThrows(DomainValidationException.class, () -> NomeLote.of(null));
    }

    @Test
    void deveRejeitarNomeVazio() {
        assertThrows(DomainValidationException.class, () -> NomeLote.of(""));
    }

    @Test
    void deveRejeitarNomeMuitoPequeno() {
        assertThrows(DomainValidationException.class, () -> NomeLote.of("AB"));
    }

    @Test
    void deveRejeitarNomeMuitoGrande() {
        String nomeGrande = "A".repeat(101);
        assertThrows(DomainValidationException.class, () -> NomeLote.of(nomeGrande));
    }

    @Test
    void deveAceitarNomeComExatamente3Caracteres() {
        assertDoesNotThrow(() -> NomeLote.of("ABC"));
    }

    @Test
    void deveAceitarNomeComExatamente100Caracteres() {
        String nome = "A".repeat(100);
        assertDoesNotThrow(() -> NomeLote.of(nome));
    }
}
