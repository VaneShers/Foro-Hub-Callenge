package com.example.ForoHub.domain.Topico;

import com.example.ForoHub.domain.Curso.Curso;
import com.example.ForoHub.domain.Curso.CursoRepository;
import com.example.ForoHub.domain.Topico.validaciones.ValidacionRegistro;
import com.example.ForoHub.domain.Usuario.Usuario;
import com.example.ForoHub.domain.Usuario.UsuarioRepository;
import com.example.ForoHub.domain.ValidacionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActualizarTopico {
    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;

    public ActualizarTopico(TopicoRepository topicoRepository, UsuarioRepository usuarioRepository, CursoRepository cursoRepository) {
        this.topicoRepository = topicoRepository;
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
    }

    @Autowired
    private List<ValidacionRegistro> validador;

    public DatosDetalleDeTopico actualizarTopico(Long id, DatosRegistroTopico datos) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ValidacionException("No se encontró el tópico"));

        Usuario usuario = usuarioRepository.findById(datos.idUsuario())
                .orElseThrow(() -> new ValidacionException("No se encontró el usuario"));

        Curso curso = cursoRepository.findById(datos.idCurso())
                .orElseThrow(() -> new ValidacionException("No se encontró el curso"));

        validador.forEach(v -> v.validar(datos));

        topico.actualizarInformacion(datos.titulo(), datos.mensaje(), usuario, curso);

        topicoRepository.save(topico);
        DatosDetalleDeTopico datosDetalle = new DatosDetalleDeTopico(topico);
        return datosDetalle;
    }

}
