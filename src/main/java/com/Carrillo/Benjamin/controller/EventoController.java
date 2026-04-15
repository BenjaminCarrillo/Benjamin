package com.Carrillo.Benjamin.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import com.Carrillo.Benjamin.model.Evento;
import com.Carrillo.Benjamin.service.EventoService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/api/v1/evento")
public class EventoController {
    @Autowired
    private EventoService eventoService;

    @GetMapping
    public ResponseEntity<?> getEvento(){
        List<Evento> lista = eventoService.getEvento();
        if (lista.isEmpty()) {
            return ResponseEntity
            .status(404)
            .body("La lista esta vacia");
        }
        return ResponseEntity.ok(lista);
    }

    @PostMapping
    public ResponseEntity<String> postEvento(@Valid @RequestBody Evento evento){
    eventoService.postEvento(evento);
    return ResponseEntity.ok("Persona agregada correctamente");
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
