package br.com.luizdavi.tickethub.service;
import br.com.luizdavi.tickethub.model.Evento;
import org.springframework.stereotype.Service;
import br.com.luizdavi.tickethub.repository.EventoRepository;

@Service
public class EventoService {
    private EventoRepository eventoRepository;

    public EventoService(EventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }
    public Evento salvar(Evento evento){
        return eventoRepository.save(evento);
    }
}
