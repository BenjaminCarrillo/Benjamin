package com.Carrillo.Benjamin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Carrillo.Benjamin.model.Evento;
import com.Carrillo.Benjamin.repository.EventoRepository;

@Service
public class EventoService {
    @Autowired
    private EventoRepository eventoRepository;

    public List<Evento> getEvento(){
        return eventoRepository.obtenEventos();
    }

    public Evento postEvento(Evento evento){
        return eventoRepository.guardarEvento(evento);
    }

    public Evento buscarEvento(String nombre){
        return eventoRepository.;
    }
}
