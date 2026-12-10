package com.insper.Sub.Evento;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    public List<Evento> listarTodas() {
        return eventoRepository.findAll();
    }

    @Transactional
    public Evento criar(Evento evento) {
        evento.setId(null);
        return eventoRepository.save(evento);
    }

    public Evento buscarPorId(Integer id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new EventoNaoEncontradoException(id));
    }

    @Transactional
    public void excluir(Integer id) {
        Evento evento = buscarPorId(id);
        eventoRepository.delete(evento);
    }
}
