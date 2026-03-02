package com.guarani.testeBackend.domain.entities;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {
    private Integer id;
    private String nome;
    private String email;
    private String senha;
    private boolean status;
    private Integer tentativasLogin;
    private LocalDateTime ultimoLogin;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
    private Long perfilId;

}
