package br.com.luizdavi.tickethub.controller;

import org.springframework.web.bind.annotation.GetMapping;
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

}
