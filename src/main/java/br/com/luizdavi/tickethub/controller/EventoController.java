package br.com.luizdavi.tickethub.controller;

import br.com.luizdavi.tickethub.model.Evento;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import br.com.luizdavi.tickethub.service.EventoService;

@RestController
public class EventoController {
    private EventoService eventoService;
    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping("/eventos")
    public String teste() {
        return "Controller esta funcionado!";
    }

    @PostMapping("/eventos")
    public Evento criarEvento(@RequestBody Evento evento){
        return eventoService.salvar(evento);
    }


}
