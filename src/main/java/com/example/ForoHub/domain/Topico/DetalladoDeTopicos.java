package com.example.ForoHub.domain.Topico;

import com.example.ForoHub.domain.ValidacionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DetalladoDeTopicos {

    @Autowired
    private final TopicoRepository repository;

    public DetalladoDeTopicos(TopicoRepository topicoRepository) {
        this.repository = topicoRepository;
    }

    public DatosCompletosTopico obtenerPorId(Long id){
        Topico topico = repository.findById(id)
                .orElseThrow(() -> new ValidacionException("Tópico no encontrado con el Id proporcionado"));

        return new DatosCompletosTopico(
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getStatus(),
                topico.getUsuario().getNombre(),
                topico.getCurso().getNombre()
        );
    }

}
