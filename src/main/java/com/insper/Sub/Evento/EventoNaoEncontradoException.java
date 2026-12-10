package com.insper.Sub.Evento;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class EventoNaoEncontradoException extends RuntimeException {
    public EventoNaoEncontradoException(Integer id) {
        super("Evento não encontrado: " + id);
    }
}
