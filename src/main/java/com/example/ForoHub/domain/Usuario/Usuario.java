package com.example.ForoHub.domain.Usuario;

import com.example.ForoHub.domain.Estatus.Estatus;
import com.example.ForoHub.domain.Topico.TopicoRepository;
import com.example.ForoHub.domain.ValidacionException;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.Optional;

@Table(name = "usuario")
@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String nombre;
    @Column(name = "correoElectronico")
    @NotBlank
    private String correoElectronico;
    @NotBlank
    private String contrasena;

}
