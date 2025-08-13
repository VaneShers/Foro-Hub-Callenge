package com.example.ForoHub.domain.Topico;

import java.time.LocalDateTime;

public record DatosDetalleDeTopico(
    Long id,
    String titulo,
    String mensaje,
    LocalDateTime fechaCreacion
) {
    public DatosDetalleDeTopico(Topico topico) {
        this(topico.getId(), topico.getTitulo(),topico.getMensaje(), topico.getFechaCreacion());
    }
}
