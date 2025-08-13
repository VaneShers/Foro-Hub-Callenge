package com.example.ForoHub.domain.Topico;

import com.example.ForoHub.domain.Curso.CursoRepository;
import com.example.ForoHub.domain.Estatus.Estatus;
import com.example.ForoHub.domain.Topico.validaciones.ValidacionRegistro;
import com.example.ForoHub.domain.Usuario.UsuarioRepository;
import com.example.ForoHub.domain.ValidacionException;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RegistroDeTopicos {

    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private List<ValidacionRegistro> validador;

    public DatosDetalleDeTopico registrarTopico(DatosRegistroTopico datos) {
        if (!usuarioRepository.existsById(datos.idUsuario())) {
            throw new ValidacionException("No existe un usuario con el id informado");
        }
        if (!cursoRepository.existsById(datos.idCurso())) {
            throw new ValidacionException("No existe un curso con el id informado");
        }

        validador.forEach(v -> v.validar(datos));

        var usuario = usuarioRepository.findById(datos.idUsuario()).get();
        var curso = cursoRepository.findById(datos.idCurso()).get();

        var topico = new Topico(null, datos.titulo(), datos.mensaje(), LocalDateTime.now(), Estatus.activo, usuario, curso);
        topicoRepository.save(topico);
        return new DatosDetalleDeTopico(topico);
    }
}

