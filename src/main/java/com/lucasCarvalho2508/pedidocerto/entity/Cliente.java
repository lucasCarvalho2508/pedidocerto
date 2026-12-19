package com.lucasCarvalho2508.pedidocerto.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

/*
* CREATE TABLE cliente(
id UUID PRIMARY KEY,
nome VARCHAR(100) NOT NULL,
cpf VARCHAR(11) UNIQUE NOT NULL,
email VARCHAR(80) UNIQUE NOT NULL,
senha VARCHAR(60) NOT NULL,
criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL
);
*/

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(length = 100, nullable = false)
    private String nome;
    @Column(length = 11, nullable = false, unique = true)
    private String cpf;
    @Email
    @Column(length = 80, nullable = false, unique = true)
    private String email;
    @Column(length = 60, nullable = false)
    private String senha;

    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm;
    @PrePersist
    void preencherCriadoEm() {
        if (this.criadoEm == null) {
            this.criadoEm = LocalDateTime.now();
        }
        //hash  da senha quando add o security
    }
}
