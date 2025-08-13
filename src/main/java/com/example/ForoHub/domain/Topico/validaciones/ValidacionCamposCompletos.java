package com.example.ForoHub.domain.Topico.validaciones;

import com.example.ForoHub.domain.Topico.DatosRegistroTopico;
import com.example.ForoHub.domain.ValidacionException;
import org.springframework.stereotype.Component;

@Component
public class ValidacionCamposCompletos implements ValidacionRegistro{
    public void validar(DatosRegistroTopico datos){
        if(datos.idCurso() == null
                || datos.idUsuario() == null
                || datos.mensaje() == null || datos.mensaje().isBlank()
                || datos.titulo() == null || datos.titulo().isBlank()){
            throw new ValidacionException("Todos los campos deben estar completos");
        }
    }
}
