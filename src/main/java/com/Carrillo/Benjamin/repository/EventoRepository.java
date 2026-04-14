package com.Carrillo.Benjamin.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.Carrillo.Benjamin.model.Evento;

@Repository
public class EventoRepository {
    private List<Evento> listaEventos = new ArrayList<>();

    public List<Evento> obtenEventos(){
        return listaEventos;
    }

    public Evento guardarEvento(Evento evento){
        listaEventos.add(evento);
        return evento;

    public Evento buscarByNombre(String nombre){
            for(Evento evento: listaEventos){
                if(evento.getNombreEvento().equals(nombre))
                    return evento;
            }
        }
        return null;
    }
}
