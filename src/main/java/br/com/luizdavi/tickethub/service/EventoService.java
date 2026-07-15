package br.com.luizdavi.tickethub.service;

import org.springframework.stereotype.Service;
import br.com.luizdavi.tickethub.repository.EventoRepository;

@Service
public class EventoService {
    private EventoRepository eventoRepository;

    public EventoService(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }}
