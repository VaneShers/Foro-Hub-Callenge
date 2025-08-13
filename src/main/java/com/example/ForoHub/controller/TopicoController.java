package com.example.ForoHub.controller;

import com.example.ForoHub.domain.Estatus.Estatus;
import com.example.ForoHub.domain.Topico.*;
import com.example.ForoHub.domain.ValidacionException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/tópicos")
public class TopicoController {

    @Autowired
    private RegistroDeTopicos registro;

    @Autowired
    private ActualizarTopico actualizar;

    @Autowired
    private TopicoRepository repository;

    @Autowired
    private DetalladoDeTopicos detallado;

    @Transactional
    @PostMapping
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroTopico datos, UriComponentsBuilder UCB){
        var detalleDeTopico = registro.registrarTopico(datos);

        return ResponseEntity.ok(detalleDeTopico);
    }

    @GetMapping
    public ResponseEntity<Page<DatosDetalleDeTopico>> listar(@PageableDefault(page = 0, size = 10, sort = {"fechaCreacion"}) Pageable paginacion ){
        var page = repository.findByStatus(Estatus.activo, paginacion).map(DatosDetalleDeTopico::new);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosCompletosTopico> obtenerDetalle(@PathVariable Long id){
        return ResponseEntity.ok(detallado.obtenerPorId(id));
    }

    @Transactional
    @PutMapping("/{id}")
    public ResponseEntity<DatosDetalleDeTopico> actualizarTopico(@PathVariable Long id, @RequestBody @Valid DatosRegistroTopico datos){
        var detalleDeTopico = actualizar.actualizarTopico(id, datos);

        return ResponseEntity.ok(detalleDeTopico);
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity eliminarTopico(@PathVariable Long id){
        Topico topico = repository.findById(id)
                .orElseThrow(() -> new ValidacionException("No se encontró el tópico"));

        topico.setStatus(Estatus.inactivo);
        repository.save(topico);

        return ResponseEntity.noContent().build();
    }
}
