package com.juliodias.primeiro_spring.dto;

import java.time.LocalDateTime;

public record ErroResponse(
        int status,
        String erro,
        String mensagem,
        LocalDateTime dataHora
)
{

}
