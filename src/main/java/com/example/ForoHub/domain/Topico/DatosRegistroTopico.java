package com.example.ForoHub.domain.Topico;

import jakarta.validation.constraints.NotNull;

public record DatosRegistroTopico(
        @NotNull Long idUsuario,
        String mensaje,
        Long idCurso,
        String titulo
) {
}
