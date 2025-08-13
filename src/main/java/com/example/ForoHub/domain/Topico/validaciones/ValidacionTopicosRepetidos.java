package com.example.ForoHub.domain.Topico.validaciones;

import com.example.ForoHub.domain.Estatus.Estatus;
import com.example.ForoHub.domain.Topico.DatosRegistroTopico;
import com.example.ForoHub.domain.Topico.TopicoRepository;
import com.example.ForoHub.domain.ValidacionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidacionTopicosRepetidos implements ValidacionRegistro{

    @Autowired
    private final TopicoRepository topicoRepository;

    public ValidacionTopicosRepetidos(TopicoRepository topicoRepository) {
        this.topicoRepository = topicoRepository;
    }

    public void validar(DatosRegistroTopico datos){
        var titulo = datos.titulo();
        var mensaje = datos.mensaje();

        if (topicoRepository.existsByTituloAndMensajeAndStatus(titulo, mensaje, Estatus.activo)) {
            throw new ValidacionException("Ya existe un tópico con el mismo título y mensaje.");
        }
    }
}