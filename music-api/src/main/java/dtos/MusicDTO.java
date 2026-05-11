package dtos; // Ajuste se necessário

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record MusicDTO(
        @NotBlank(message = "O título é obrigatório")
        String title,

        @NotBlank(message = "O artista é obrigatório")
        String artist,

        String album,

        @NotNull(message = "A duração é obrigatória")
        @Positive(message = "A duração deve ser maior que zero")
        Integer duration
) {}