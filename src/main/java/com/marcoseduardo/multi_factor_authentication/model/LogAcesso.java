package com.marcoseduardo.multi_factor_authentication.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "log_acesso")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LogAcesso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    private String ip;

    private LocalDateTime dataHora;

    private boolean sucesso;

    private String motivoFalha;

    @PrePersist
    public void prePersist(){
        dataHora = LocalDateTime.now();
    }
}
