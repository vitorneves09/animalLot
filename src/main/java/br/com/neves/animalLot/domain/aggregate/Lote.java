package br.com.neves.animalLot.domain.aggregate;

import br.com.neves.animalLot.domain.event.LoteCriadoEvent;
import br.com.neves.animalLot.domain.exception.DomainValidationException;
import br.com.neves.animalLot.domain.valueobject.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Lote {
    private LoteId id;
    private final NomeLote nome;
    private final List<Animal> animais;
    private Long quantidade;
    private BigDecimal pesoMedio;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Lote(NomeLote nome) {
        this.nome = Objects.requireNonNull(nome, "Nome do lote não pode ser nulo");
        this.animais = new ArrayList<>();
        this.quantidade = 0L;
        this.pesoMedio = null;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    private Lote(
        LoteId id,
        NomeLote nome,
        Long quantidade,
        BigDecimal pesoMedio,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
    ) {
        this.id = id;
        this.nome = nome;
        this.animais = new ArrayList<>();
        this.quantidade = quantidade.equals(0L) ? 0L : quantidade;
        this.pesoMedio = pesoMedio;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Lote criar(NomeLote nome) {
        return new Lote(nome);
    }

    public static Lote reconstruir(
        LoteId id,
        NomeLote nome,
        Long quantidade,
        BigDecimal pesoMedio,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
    ) {
        return new Lote(id, nome, quantidade, pesoMedio, createdAt, updatedAt);
    }

    public void adicionarAnimal(Animal animal) {
        if (animal == null) {
            throw new DomainValidationException("Animal não pode ser nulo");
        }
        if (!animal.getLoteId().equals(this.id)) {
            throw new DomainValidationException(
                "Animal pertence a outro lote. LoteId esperado: " + this.id +
                ", LoteId do animal: " + animal.getLoteId()
            );
        }

        this.animais.add(animal);
        this.updatedAt = LocalDateTime.now();
        this.somarAnimais(1L);
    }

    public void removerAnimal(AnimalId animalId) {
        boolean removido = this.animais.removeIf(a -> a.getId().equals(animalId));
        if (removido) {
            this.updatedAt = LocalDateTime.now();
        }
    }

    public void calcularEstatisticas() {
        if (animais.isEmpty()) {
            this.quantidade = 0L;
            this.pesoMedio = null;
            return;
        }

        this.quantidade = (long) animais.size();

        BigDecimal somaPesos = animais.stream()
            .map(Animal::getPeso)
            .map(Peso::getValor)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        this.pesoMedio = somaPesos.divide(
            BigDecimal.valueOf(quantidade),
            2,
            RoundingMode.HALF_UP
        );

        this.updatedAt = LocalDateTime.now();
    }

    protected void somarAnimais(Long quantidadeAnimais){
        if (quantidadeAnimais <= 0) return;

        this.quantidade = this.quantidade + quantidadeAnimais;
    }


    public void carregarAnimais(List<Animal> animaisCarregados) {
        this.animais.clear();
        if (animaisCarregados != null) {
            this.animais.addAll(animaisCarregados);
        }
        calcularEstatisticas();
    }

    public LoteCriadoEvent criarEventoCriacao() {
        return new LoteCriadoEvent(id, nome);
    }

    public void setId(LoteId id) {
        this.id = Objects.requireNonNull(id, "LoteId não pode ser nulo");
    }

    public LoteId getId() {
        return id;
    }

    public NomeLote getNome() {
        return nome;
    }

    public List<Animal> getAnimais() {
        return Collections.unmodifiableList(animais);
    }

    public Long getQuantidade() {
        return quantidade;
    }

    public BigDecimal getPesoMedio() {
        return pesoMedio;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Lote lote = (Lote) o;
        return Objects.equals(id, lote.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

 }
