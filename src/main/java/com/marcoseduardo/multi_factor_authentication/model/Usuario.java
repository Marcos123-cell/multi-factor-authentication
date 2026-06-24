package com.marcoseduardo.multi_factor_authentication.model;

import com.marcoseduardo.multi_factor_authentication.enums.TipoMfa;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String email;

    private String senha;

    @Enumerated(EnumType.STRING)
    private TipoMfa tipoMfa;

    private String totpSecreto;

    private boolean contaHabilitada;

    private LocalDateTime dataContaCadastrada;

    @PrePersist
    public void prePersist(){
        dataContaCadastrada = LocalDateTime.now();
    }
}
