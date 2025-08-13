package com.example.ForoHub.domain.Topico;

import com.example.ForoHub.domain.Estatus.Estatus;

import java.time.LocalDateTime;

public record DatosCompletosTopico(
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        Estatus estado,
        String autor,
        String curso
) {
}
