package com.example.ForoHub.domain.Topico;

import com.example.ForoHub.domain.Estatus.Estatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository <Topico, Long> {

    boolean existsByTituloAndMensaje(String titulo, String mensaje);
    Page<Topico> findByStatus(Estatus status, Pageable pageable);
    boolean existsByTituloAndMensajeAndStatus(String titulo, String mensaje, Estatus status);


}
