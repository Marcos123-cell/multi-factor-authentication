package com.marcoseduardo.multi_factor_authentication.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Audited;

import java.time.LocalDateTime;

@Entity
@Table(name = "codigo_mfa")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CodigoMfa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    private String codigo;

    private LocalDateTime dataExpiracao;

    private boolean usado;

    @PrePersist
    public void prePersist(){
        usado = false;
    }
}
