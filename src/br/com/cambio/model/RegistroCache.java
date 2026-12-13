package br.com.cambio.model;

import java.time.LocalDateTime;

public record RegistroCache(
    Cotacao cotacao,
        LocalDateTime horaConsulta
) 
{}
