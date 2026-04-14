package com.Carrillo.Benjamin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.Carrillo.Benjamin.model.Evento;
import com.Carrillo.Benjamin.service.EventoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
@RequestMapping("/api/v1/Evento")
public class EventoController {
    @Autowired
    private EventoService eventoService;

    @GetMapping
    public List<Evento> getEvento(){
        return eventoService.getEvento();
    }

    @PostMapping
    public Evento postEvento(@RequestBody Evento evento) {
        return eventoService.postEvento(evento);
    }
    
}
