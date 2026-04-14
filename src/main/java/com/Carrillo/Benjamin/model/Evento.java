package com.Carrillo.Benjamin.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Evento {
    private int id;
    private String nombreEvento; 
    private String tipoEvento;
    private String fechaEvento;
    private String ubicacionEvento;
    private int cantidadParticipantes;
}
