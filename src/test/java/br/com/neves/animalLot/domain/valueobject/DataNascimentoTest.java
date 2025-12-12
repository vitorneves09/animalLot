package br.com.neves.animalLot.domain.valueobject;

import br.com.neves.animalLot.domain.exception.DomainValidationException;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DataNascimentoTest {

    @Test
    void deveCriarDataNascimentoValida() {
        LocalDate dataPesada = LocalDate.now().minusMonths(6);
        DataNascimento data = DataNascimento.of(dataPesada);

        assertEquals(dataPesada, data.getValor());
    }

    @Test
    void deveRejeitarDataNula() {
        assertThrows(DomainValidationException.class, () -> DataNascimento.of(null));
    }

    @Test
    void deveRejeitarDataFutura() {
        LocalDate dataFutura = LocalDate.now().plusDays(1);
        assertThrows(DomainValidationException.class, () -> DataNascimento.of(dataFutura));
    }

    @Test
    void deveCalcularIdadeEmMeses() {
        LocalDate dataHá12Meses = LocalDate.now().minusYears(1);
        DataNascimento data = DataNascimento.of(dataHá12Meses);

        int idadeEmMeses = data.calcularIdadeEmMeses();
        assertTrue(idadeEmMeses >= 12);
    }

    @Test
    void deveCalcularIdadeEmAnos() {
        LocalDate dataHá2Anos = LocalDate.now().minusYears(2);
        DataNascimento data = DataNascimento.of(dataHá2Anos);

        int idadeEmAnos = data.calcularIdadeEmAnos();
        assertTrue(idadeEmAnos >= 2);
    }

    @Test
    void devePermitirOfNullableComNulo() {
        DataNascimento data = DataNascimento.ofNullable(null);
        assertNull(data);
    }

    @Test
    void deveConverterOfNullableComValorValido() {
        LocalDate dataPesada = LocalDate.now().minusMonths(6);
        DataNascimento data = DataNascimento.ofNullable(dataPesada);

        assertNotNull(data);
        assertEquals(dataPesada, data.getValor());
    }
}
