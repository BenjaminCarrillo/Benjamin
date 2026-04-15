package com.Carrillo.Benjamin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.Carrillo.Benjamin.model.Evento;
import com.Carrillo.Benjamin.service.EventoService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/api/v1/evento")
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

    @GetMapping("id/{id}")
    public Evento getById(@PathVariable int id) {
        return eventoService.buscarID(id);
    }

    @PutMapping("{id}")
    public Evento modEvento(@PathVariable int id, @RequestBody Evento evento) {
        return eventoService.modEvento(id, evento);
    }

    @DeleteMapping("kill/{id}")
    public String deleteEvento(@PathVariable int id){
        return eventoService.killEvento(id);
    }
}
