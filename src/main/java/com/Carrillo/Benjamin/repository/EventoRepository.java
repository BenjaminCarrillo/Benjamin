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
    }
    public Evento buscarById(int id){
            for(Evento evento: listaEventos){
                if(evento.getId()==(id)){
                    return evento;
            }
        }
        return null;
    }

    public Evento modEvento(int id, Evento evento){
        Evento buscado = buscarById(id);
        if (buscado != null) {
            buscado.setId(evento.getId());
            buscado.setNombreEvento(evento.getNombreEvento());
            buscado.setTipoEvento(evento.getTipoEvento());
            buscado.setFechaEvento(evento.getFechaEvento());
            buscado.setUbicacionEvento(evento.getUbicacionEvento());
            buscado.setCantidadParticipantes(evento.getCantidadParticipantes());
            return buscado;
        }
        return null;
    }

    public boolean eliminar(int id){
        Evento kill = buscarById(id);
        if (kill != null) {
            listaEventos.remove(kill);
            return true;
        }
        return false;
    }
}
