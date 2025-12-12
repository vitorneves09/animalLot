package br.com.neves.animalLot.presentation.dto.request;

import br.com.neves.animalLot.application.dto.CreateLoteCommand;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateLoteRequest(
    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 3, max = 100, message = "Nome deve ter entre 3 e 100 caracteres")
    String nome
) {
    public CreateLoteCommand toCommand() {
        return new CreateLoteCommand(nome);
    }
}
