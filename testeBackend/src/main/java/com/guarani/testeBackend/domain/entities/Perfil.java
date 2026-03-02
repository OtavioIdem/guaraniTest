package com.guarani.testeBackend.domain.entities;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Perfil {
    private Long id;
    private String descricao;
    private boolean status;
}
