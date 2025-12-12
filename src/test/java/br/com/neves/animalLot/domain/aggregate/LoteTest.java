package br.com.neves.animalLot.domain.aggregate;

import br.com.neves.animalLot.domain.exception.DomainValidationException;
import br.com.neves.animalLot.domain.valueobject.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class LoteTest {

    private Lote lote;
    private LoteId loteId;

    @BeforeEach
    void setUp() {
        NomeLote nome = NomeLote.of("Lote Teste");
        lote = Lote.criar(nome);
        lote.setId(LoteId.of(1L));
        loteId = LoteId.of(1L);
    }

    @Test
    void deveCriarLoteVazio() {
        NomeLote nome = NomeLote.of("Lote Vazio");
        Lote novoLote = Lote.criar(nome);

        assertNull(novoLote.getId());
        assertEquals(nome, novoLote.getNome());
        assertEquals(0L, novoLote.getQuantidade());
        assertNull(novoLote.getPesoMedio());
    }

    @Test
    void deveAdicionarAnimalAoLote() {
        Peso peso = Peso.of(new BigDecimal("150.50"));
        Especie especie = Especie.of("BOVINO");
        DataNascimento dataNascimento = DataNascimento.of(LocalDate.now().minusMonths(6));

        Animal animal = Animal.criar(loteId, peso, especie, dataNascimento);
        animal.setId(AnimalId.of(1L));

        lote.adicionarAnimal(animal);

        assertEquals(1, lote.getAnimais().size());
    }

    @Test
    void deveRejeitarAnimalComLoteDiferente() {
        Peso peso = Peso.of(new BigDecimal("150.50"));
        Especie especie = Especie.of("BOVINO");
        DataNascimento dataNascimento = DataNascimento.of(LocalDate.now().minusMonths(6));

        LoteId loteIdDiferente = LoteId.of(999L);
        Animal animal = Animal.criar(loteIdDiferente, peso, especie, dataNascimento);

        assertThrows(DomainValidationException.class, () -> lote.adicionarAnimal(animal));
    }

    @Test
    void deveRemoverAnimalDoLote() {
        Peso peso = Peso.of(new BigDecimal("150.50"));
        Especie especie = Especie.of("BOVINO");
        DataNascimento dataNascimento = DataNascimento.of(LocalDate.now().minusMonths(6));

        Animal animal = Animal.criar(loteId, peso, especie, dataNascimento);
        animal.setId(AnimalId.of(1L));

        lote.adicionarAnimal(animal);
        assertEquals(1, lote.getAnimais().size());

        lote.removerAnimal(animal.getId());
        assertEquals(0, lote.getAnimais().size());
    }

    @Test
    void deveCalcularQuantidadeCorreta() {
        Peso peso = Peso.of(new BigDecimal("150.50"));
        Especie especie = Especie.of("BOVINO");
        DataNascimento dataNascimento = DataNascimento.of(LocalDate.now().minusMonths(6));

        for (int i = 1; i <= 5; i++) {
            Animal animal = Animal.criar(loteId, peso, especie, dataNascimento);
            animal.setId(AnimalId.of((long) i));
            lote.adicionarAnimal(animal);
        }

        lote.calcularEstatisticas();
        assertEquals(5L, lote.getQuantidade());
    }

    @Test
    void deveCalcularPesoMedioCorretamente() {
        Peso peso1 = Peso.of(new BigDecimal("100.00"));
        Peso peso2 = Peso.of(new BigDecimal("200.00"));
        Especie especie = Especie.of("BOVINO");
        DataNascimento dataNascimento = DataNascimento.of(LocalDate.now().minusMonths(6));

        Animal animal1 = Animal.criar(loteId, peso1, especie, dataNascimento);
        animal1.setId(AnimalId.of(1L));
        lote.adicionarAnimal(animal1);

        Animal animal2 = Animal.criar(loteId, peso2, especie, dataNascimento);
        animal2.setId(AnimalId.of(2L));
        lote.adicionarAnimal(animal2);

        lote.calcularEstatisticas();

        assertEquals(new BigDecimal("150.00"), lote.getPesoMedio());
    }

    @Test
    void devePesoMedioSerNuloEmLoteVazio() {
        lote.calcularEstatisticas();

        assertEquals(0L, lote.getQuantidade());
        assertNull(lote.getPesoMedio());
    }
}
